package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.audio.RetroSound
import com.example.audio.RetroSoundEngine
import com.example.data.DigiPetDatabase
import com.example.data.DigiPetRepository
import com.example.data.PetStateEntity
import com.example.engine.CareEvolutionEngine
import com.example.model.DigimonSpecies
import com.example.model.LcdIcon
import com.example.model.RivalDigimon
import com.example.model.ShellTheme
import com.example.sprites.SpritePose
import com.example.widget.DigiPetWidgetUpdater
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.random.Random

class DigiPetViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: DigiPetRepository = DigiPetRepository(
        DigiPetDatabase.getInstance(application).digiPetDao()
    )
    private val soundEngine = RetroSoundEngine()

    private val _uiState = MutableStateFlow(DigiPetUiState())
    val uiState: StateFlow<DigiPetUiState> = _uiState.asStateFlow()

    private var minigameJob: Job? = null
    private var actionAnimJob: Job? = null
    private var toastJob: Job? = null

    init {
        viewModelScope.launch {
            val initial = repository.ensureInitialized()
            soundEngine.enabled = initial.soundEnabled
            runSimulationTick(initial)
        }

        // Observe Room flows reactively
        viewModelScope.launch {
            repository.petState.collect { entity ->
                if (entity != null) {
                    soundEngine.enabled = entity.soundEnabled
                    val now = System.currentTimeMillis()
                    val species = CareEvolutionEngine.speciesOf(entity)
                    _uiState.update { cur ->
                        cur.copy(
                            isLoading = false,
                            pet = entity,
                            species = species,
                            shellTheme = ShellTheme.fromId(entity.shellThemeId),
                            ageDays = CareEvolutionEngine.ageDays(entity.bornAtEpochMs, now),
                            winRate = CareEvolutionEngine.winRatePercent(entity.battlesTotal, entity.battlesWon),
                            effectivePower = CareEvolutionEngine.effectivePower(entity),
                            evolutionProgress = CareEvolutionEngine.evolutionProgress(entity, now),
                            needsAttention = CareEvolutionEngine.needsAttention(entity)
                        )
                    }
                    DigiPetWidgetUpdater.updateAllWidgets(getApplication(), petOverride = entity)
                }
            }
        }

        viewModelScope.launch {
            repository.digiDex.collect { entries ->
                _uiState.update { it.copy(digiDex = entries) }
            }
        }

        viewModelScope.launch {
            repository.recentCareLogs.collect { logs ->
                _uiState.update { it.copy(careLogs = logs) }
            }
        }

        // Visual animation & wandering loop (~440ms)
        viewModelScope.launch {
            while (true) {
                delay(440L)
                tickVisualAnimation()
            }
        }

        // Care & evolution simulation loop (every 6 seconds)
        viewModelScope.launch {
            while (true) {
                delay(6_000L)
                val currentPet = _uiState.value.pet
                if (currentPet != null && _uiState.value.screenMode == LcdScreenMode.HOME) {
                    runSimulationTick(currentPet)
                }
            }
        }
    }

    private suspend fun runSimulationTick(pet: PetStateEntity) {
        val now = System.currentTimeMillis()
        val result = CareEvolutionEngine.simulateElapsedTime(pet, now)
        if (result.updatedState != pet) {
            repository.savePetState(result.updatedState)
        }
        if (result.newCareMistakeOccurred && result.mistakeReason != null) {
            soundEngine.play(RetroSound.CARE_CALL)
            repository.logEvent(
                category = "MISTAKE",
                title = "Fallo de cuidado",
                detail = result.mistakeReason,
                timestampMs = now
            )
            showToast("¡Atención! ${result.mistakeReason}")
        }
        if (result.evolutionJustBecameReady) {
            soundEngine.play(RetroSound.CARE_CALL)
            val species = CareEvolutionEngine.speciesOf(result.updatedState)
            val msg = if (species == DigimonSpecies.DIGITAMA) {
                "¡El Digitama está listo para eclosionar!"
            } else {
                "¡${species.displayName} está listo para evolucionar!"
            }
            showToast(msg)
        }
    }

    private fun tickVisualAnimation() {
        _uiState.update { state ->
            val nextTick = state.animTick + 1
            val pet = state.pet
            if (state.screenMode != LcdScreenMode.HOME || pet == null || pet.isSleeping || state.species == DigimonSpecies.DIGITAMA) {
                return@update state.copy(animTick = nextTick)
            }
            // Gentle authentic V-Pet horizontal patrol
            val moveRoll = nextTick % 3 == 0
            if (!moveRoll) {
                state.copy(animTick = nextTick)
            } else {
                var newX = state.petXNormalized
                var facingRight = state.facingRight
                val step = 0.06f
                if (facingRight) {
                    newX += step
                    if (newX >= 0.74f) {
                        newX = 0.74f
                        facingRight = false
                    }
                } else {
                    newX -= step
                    if (newX <= 0.26f) {
                        newX = 0.26f
                        facingRight = true
                    }
                }
                state.copy(
                    animTick = nextTick,
                    petXNormalized = newX,
                    facingRight = facingRight
                )
            }
        }
    }

    // ─────────────────── HARDWARE BUTTONS A / B / C ─────────────────────

    fun onButtonA() {
        val state = _uiState.value
        when (state.screenMode) {
            LcdScreenMode.HOME -> {
                soundEngine.play(RetroSound.NAVIGATE)
                val nextIndex = (state.selectedIcon.index + 1) % LcdIcon.entries.size
                _uiState.update { it.copy(selectedIcon = LcdIcon.entries[nextIndex]) }
            }
            LcdScreenMode.STATS -> {
                soundEngine.play(RetroSound.NAVIGATE)
                _uiState.update { it.copy(statsPage = (it.statsPage + 1) % 3) }
            }
            LcdScreenMode.FEED_MENU -> {
                soundEngine.play(RetroSound.NAVIGATE)
                val next = if (state.selectedFeedOption == FeedOption.MEAT) FeedOption.PROTEIN else FeedOption.MEAT
                _uiState.update { it.copy(selectedFeedOption = next) }
            }
            LcdScreenMode.BATTLE_SELECT -> {
                soundEngine.play(RetroSound.NAVIGATE)
                val next = (state.selectedRivalIndex + 1) % RivalDigimon.entries.size
                _uiState.update { it.copy(selectedRivalIndex = next) }
            }
            LcdScreenMode.TRAINING_GAME -> onTrainingAction()
            LcdScreenMode.BATTLE_GAME -> onBattleChargeTap()
            else -> Unit
        }
    }

    fun onButtonB() {
        val state = _uiState.value
        val pet = state.pet ?: return

        when (state.screenMode) {
            LcdScreenMode.HOME -> {
                // If egg is ready to hatch or pet has pending evolution and user presses B on Evolution icon (or directly on egg)
                if (state.species == DigimonSpecies.DIGITAMA) {
                    if (pet.pendingEvolution) {
                        triggerEvolutionSequence()
                    } else {
                        warmDigitama()
                    }
                    return
                }
                executeIconAction(state.selectedIcon)
            }
            LcdScreenMode.STATS -> {
                soundEngine.play(RetroSound.NAVIGATE)
                _uiState.update { it.copy(statsPage = (it.statsPage + 1) % 3) }
            }
            LcdScreenMode.FEED_MENU -> {
                feedPet(state.selectedFeedOption)
            }
            LcdScreenMode.BATTLE_SELECT -> {
                startBattleMinigame(RivalDigimon.entries[state.selectedRivalIndex])
            }
            LcdScreenMode.TRAINING_GAME -> onTrainingAction()
            LcdScreenMode.BATTLE_GAME -> onBattleChargeTap()
            LcdScreenMode.EVOLUTION_ANIM -> {
                if (state.evolutionAnim?.finished == true) {
                    soundEngine.play(RetroSound.CONFIRM)
                    _uiState.update { it.copy(screenMode = LcdScreenMode.HOME, evolutionAnim = null) }
                }
            }
            else -> Unit
        }
    }

    fun onButtonC() {
        val state = _uiState.value
        when (state.screenMode) {
            LcdScreenMode.HOME -> {
                if (state.species == DigimonSpecies.DIGITAMA) {
                    if (state.pet?.pendingEvolution == true) {
                        triggerEvolutionSequence()
                    } else {
                        warmDigitama()
                    }
                } else {
                    petAndGreet()
                }
            }
            LcdScreenMode.STATS,
            LcdScreenMode.FEED_MENU,
            LcdScreenMode.BATTLE_SELECT -> {
                soundEngine.play(RetroSound.CANCEL)
                _uiState.update { it.copy(screenMode = LcdScreenMode.HOME) }
            }
            LcdScreenMode.TRAINING_GAME,
            LcdScreenMode.BATTLE_GAME -> {
                minigameJob?.cancel()
                soundEngine.play(RetroSound.CANCEL)
                _uiState.update { it.copy(screenMode = LcdScreenMode.HOME) }
            }
            LcdScreenMode.EVOLUTION_ANIM -> {
                if (state.evolutionAnim?.finished == true) {
                    soundEngine.play(RetroSound.CONFIRM)
                    _uiState.update { it.copy(screenMode = LcdScreenMode.HOME, evolutionAnim = null) }
                }
            }
            else -> Unit
        }
    }

    fun selectFeedOption(option: FeedOption) {
        if (_uiState.value.screenMode != LcdScreenMode.FEED_MENU) return
        _uiState.update { it.copy(selectedFeedOption = option) }
        feedPet(option)
    }

    fun selectRivalIndex(index: Int) {
        if (_uiState.value.screenMode != LcdScreenMode.BATTLE_SELECT) return
        if (index !in RivalDigimon.entries.indices) return
        soundEngine.play(RetroSound.NAVIGATE)
        _uiState.update { it.copy(selectedRivalIndex = index) }
    }

    /**
     * Direct touch on any of the 8 LCD icons for modern mobile convenience alongside A/B/C buttons.
     */
    fun onIconTapped(icon: LcdIcon) {
        val state = _uiState.value
        if (state.screenMode == LcdScreenMode.EATING_ANIM ||
            state.screenMode == LcdScreenMode.CLEANING_ANIM ||
            state.screenMode == LcdScreenMode.HEALING_ANIM ||
            state.screenMode == LcdScreenMode.EVOLUTION_ANIM
        ) return

        minigameJob?.cancel()
        _uiState.update { it.copy(selectedIcon = icon, screenMode = LcdScreenMode.HOME) }
        executeIconAction(icon)
    }

    private fun executeIconAction(icon: LcdIcon) {
        val state = _uiState.value
        val pet = state.pet ?: return

        if (state.species == DigimonSpecies.DIGITAMA && icon != LcdIcon.STATUS && icon != LcdIcon.EVOLUTION) {
            if (pet.pendingEvolution) {
                triggerEvolutionSequence()
            } else {
                warmDigitama()
            }
            return
        }

        if (pet.isSleeping && icon != LcdIcon.LIGHTS && icon != LcdIcon.STATUS && icon != LcdIcon.EVOLUTION) {
            soundEngine.play(RetroSound.CANCEL)
            showToast("${state.species.displayName} está durmiendo. Enciende la luz primero.")
            return
        }

        when (icon) {
            LcdIcon.STATUS -> {
                soundEngine.play(RetroSound.CONFIRM)
                _uiState.update { it.copy(screenMode = LcdScreenMode.STATS, statsPage = 0) }
            }
            LcdIcon.FEED -> {
                soundEngine.play(RetroSound.CONFIRM)
                _uiState.update {
                    it.copy(
                        screenMode = LcdScreenMode.FEED_MENU,
                        selectedFeedOption = FeedOption.MEAT
                    )
                }
            }
            LcdIcon.TRAIN -> {
                if (!state.species.stage.canTrain) {
                    soundEngine.play(RetroSound.CANCEL)
                    showToast("Espera a que el Digitama eclosione para entrenar.")
                    return
                }
                if (pet.isSick) {
                    soundEngine.play(RetroSound.CANCEL)
                    showToast("${state.species.displayName} está enfermo. Cúralo primero.")
                    return
                }
                startTrainingMinigame()
            }
            LcdIcon.BATTLE -> {
                if (!state.species.stage.canBattle) {
                    soundEngine.play(RetroSound.CANCEL)
                    showToast("¡Evoluciona hasta Agumon (Novato) para entrar al Coliseo!")
                    return
                }
                if (pet.isSick) {
                    soundEngine.play(RetroSound.CANCEL)
                    showToast("${state.species.displayName} está enfermo. Cúralo antes de luchar.")
                    return
                }
                soundEngine.play(RetroSound.CONFIRM)
                _uiState.update { it.copy(screenMode = LcdScreenMode.BATTLE_SELECT) }
            }
            LcdIcon.CLEAN -> cleanPoop()
            LcdIcon.LIGHTS -> toggleLights()
            LcdIcon.MEDICINE -> healPet()
            LcdIcon.EVOLUTION -> {
                if (pet.pendingEvolution && state.species.canEvolveFurther()) {
                    triggerEvolutionSequence()
                } else {
                    soundEngine.play(RetroSound.CONFIRM)
                    _uiState.update { it.copy(showDigiDexSheet = true) }
                }
            }
        }
    }

    // ─────────────────────── CARE INTERACTIONS ──────────────────────────

    private fun warmDigitama() {
        val pet = _uiState.value.pet ?: return
        soundEngine.play(RetroSound.CONFIRM)
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val updated = pet.copy(
                carePointsStage = pet.carePointsStage + 1,
                lastTickEpochMs = now
            )
            val ready = CareEvolutionEngine.evolutionProgress(updated, now) >= 1f
            repository.savePetState(updated.copy(pendingEvolution = ready))
            _uiState.update { it.copy(overridePose = SpritePose.HAPPY) }
            delay(450L)
            _uiState.update { it.copy(overridePose = null) }
            if (ready) {
                triggerEvolutionSequence()
            } else {
                showToast("¡El Digitama se mueve con calor!")
            }
        }
    }

    private fun petAndGreet() {
        val state = _uiState.value
        val pet = state.pet ?: return
        if (pet.isSleeping) {
            soundEngine.play(RetroSound.NAVIGATE)
            showToast("Zzz... ${state.species.displayName} duerme tranquilo.")
            return
        }
        soundEngine.play(RetroSound.CONFIRM)
        actionAnimJob?.cancel()
        actionAnimJob = viewModelScope.launch {
            _uiState.update { it.copy(overridePose = SpritePose.HAPPY) }
            delay(700L)
            _uiState.update { it.copy(overridePose = null) }
        }
    }

    private fun feedPet(option: FeedOption) {
        val state = _uiState.value
        val pet = state.pet ?: return

        if (option == FeedOption.MEAT && pet.hunger >= 4) {
            soundEngine.play(RetroSound.CANCEL)
            showToast("${state.species.displayName} ya está lleno.")
            _uiState.update { it.copy(screenMode = LcdScreenMode.HOME) }
            return
        }
        if (option == FeedOption.PROTEIN && pet.strength >= 4) {
            soundEngine.play(RetroSound.CANCEL)
            showToast("¡Fuerza al máximo! Entrena o combate ahora.")
            _uiState.update { it.copy(screenMode = LcdScreenMode.HOME) }
            return
        }

        soundEngine.play(RetroSound.EAT)
        actionAnimJob?.cancel()
        actionAnimJob = viewModelScope.launch {
            val isProtein = option == FeedOption.PROTEIN
            _uiState.update {
                it.copy(
                    screenMode = LcdScreenMode.EATING_ANIM,
                    eatStage = 0,
                    eatIsProtein = isProtein,
                    overridePose = SpritePose.EAT
                )
            }
            delay(420L)
            _uiState.update { it.copy(eatStage = 1, overridePose = SpritePose.IDLE_1) }
            delay(420L)
            _uiState.update { it.copy(eatStage = 2, overridePose = SpritePose.EAT) }
            delay(420L)
            _uiState.update { it.copy(overridePose = SpritePose.HAPPY) }
            delay(450L)

            val now = System.currentTimeMillis()
            val updated = if (isProtein) {
                pet.copy(
                    strength = (pet.strength + 1).coerceAtMost(4),
                    weight = (pet.weight + 2).coerceAtMost(99),
                    carePointsStage = pet.carePointsStage + 1,
                    lastTickEpochMs = now
                )
            } else {
                pet.copy(
                    hunger = (pet.hunger + 1).coerceAtMost(4),
                    weight = (pet.weight + 1).coerceAtMost(99),
                    carePointsStage = pet.carePointsStage + 1,
                    emptyStatMinutes = 0,
                    lastTickEpochMs = now
                )
            }
            val ready = !updated.pendingEvolution &&
                state.species.canEvolveFurther() &&
                CareEvolutionEngine.evolutionProgress(updated, now) >= 1f
            repository.savePetState(updated.copy(pendingEvolution = updated.pendingEvolution || ready))
            repository.logEvent(
                category = "FEED",
                title = if (isProtein) "Vitamina digital" else "Carne fresca",
                detail = if (isProtein) {
                    "${state.species.displayName} ganó +1 Fuerza y +2G."
                } else {
                    "${state.species.displayName} comió carne (+1 Hambre)."
                },
                timestampMs = now
            )

            _uiState.update {
                it.copy(
                    screenMode = LcdScreenMode.HOME,
                    overridePose = null
                )
            }
            if (ready) {
                soundEngine.play(RetroSound.CARE_CALL)
                showToast("¡${state.species.displayName} está listo para evolucionar!")
            }
        }
    }

    private fun cleanPoop() {
        val state = _uiState.value
        val pet = state.pet ?: return
        soundEngine.play(RetroSound.CLEAN)
        actionAnimJob?.cancel()
        actionAnimJob = viewModelScope.launch {
            _uiState.update {
                it.copy(
                    screenMode = LcdScreenMode.CLEANING_ANIM,
                    cleanWaveProgress = 0f
                )
            }
            for (step in 1..14) {
                delay(55L)
                _uiState.update { it.copy(cleanWaveProgress = step / 14f) }
            }
            val now = System.currentTimeMillis()
            val hadPoop = pet.poopCount > 0
            val updated = pet.copy(
                poopCount = 0,
                emptyStatMinutes = 0,
                carePointsStage = if (hadPoop) pet.carePointsStage + 1 else pet.carePointsStage,
                lastTickEpochMs = now
            )
            repository.savePetState(updated)
            if (hadPoop) {
                repository.logEvent(
                    category = "CLEAN",
                    title = "Limpieza completada",
                    detail = "El visor quedó reluciente para ${state.species.displayName}.",
                    timestampMs = now
                )
            }
            _uiState.update {
                it.copy(
                    screenMode = LcdScreenMode.HOME,
                    overridePose = SpritePose.HAPPY
                )
            }
            delay(500L)
            _uiState.update { it.copy(overridePose = null) }
        }
    }

    private fun toggleLights() {
        val state = _uiState.value
        val pet = state.pet ?: return
        soundEngine.play(RetroSound.LIGHTS)
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val newLightsOn = !pet.lightsOn
            val updated = pet.copy(
                lightsOn = newLightsOn,
                isSleeping = !newLightsOn,
                sleepDebtMinutes = 0,
                lastTickEpochMs = now
            )
            repository.savePetState(updated)
            repository.logEvent(
                category = "SLEEP",
                title = if (newLightsOn) "Luz encendida" else "Hora de dormir",
                detail = if (newLightsOn) {
                    "${state.species.displayName} despertó con energía."
                } else {
                    "${state.species.displayName} descansa en la oscuridad."
                },
                timestampMs = now
            )
            showToast(if (newLightsOn) "¡Buenos días!" else "Buenas noches, Zzz...")
        }
    }

    private fun healPet() {
        val state = _uiState.value
        val pet = state.pet ?: return
        if (!pet.isSick) {
            soundEngine.play(RetroSound.CANCEL)
            showToast("${state.species.displayName} está completamente sano.")
            return
        }
        soundEngine.play(RetroSound.HEAL)
        actionAnimJob?.cancel()
        actionAnimJob = viewModelScope.launch {
            _uiState.update { it.copy(screenMode = LcdScreenMode.HEALING_ANIM) }
            delay(1100L)
            val now = System.currentTimeMillis()
            repository.savePetState(
                pet.copy(
                    isSick = false,
                    carePointsStage = pet.carePointsStage + 1,
                    lastTickEpochMs = now
                )
            )
            repository.logEvent(
                category = "HEAL",
                title = "Medicina aplicada",
                detail = "${state.species.displayName} se recuperó por completo.",
                timestampMs = now
            )
            _uiState.update {
                it.copy(
                    screenMode = LcdScreenMode.HOME,
                    overridePose = SpritePose.HAPPY
                )
            }
            delay(600L)
            _uiState.update { it.copy(overridePose = null) }
            showToast("¡${state.species.displayName} está curado!")
        }
    }

    // ────────────── MINIJUEGO 1: ENTRENAMIENTO DE PODER ─────────────────

    private fun startTrainingMinigame() {
        soundEngine.play(RetroSound.CONFIRM)
        minigameJob?.cancel()
        _uiState.update {
            it.copy(
                screenMode = LcdScreenMode.TRAINING_GAME,
                training = TrainingMinigameState(
                    round = 1,
                    totalRounds = 5,
                    hits = 0,
                    crits = 0,
                    gaugeValue = 0.05f,
                    gaugeIncreasing = true,
                    phase = TrainingPhase.AIMING,
                    wallBlocksLeft = 5,
                    bannerText = "RONDA 1/5 • ¡PULSA B!"
                )
            )
        }
        runTrainingOscillator()
    }

    private fun runTrainingOscillator() {
        minigameJob?.cancel()
        minigameJob = viewModelScope.launch {
            while (true) {
                delay(28L)
                val current = _uiState.value
                if (current.screenMode != LcdScreenMode.TRAINING_GAME) break
                val t = current.training
                if (t.phase != TrainingPhase.AIMING) continue

                val speed = 0.042f + (t.round - 1) * 0.008f
                var nextVal = if (t.gaugeIncreasing) t.gaugeValue + speed else t.gaugeValue - speed
                var inc = t.gaugeIncreasing
                if (nextVal >= 1f) {
                    nextVal = 1f
                    inc = false
                } else if (nextVal <= 0f) {
                    nextVal = 0f
                    inc = true
                }
                _uiState.update {
                    it.copy(training = t.copy(gaugeValue = nextVal, gaugeIncreasing = inc))
                }
            }
        }
    }

    fun onTrainingAction() {
        val state = _uiState.value
        if (state.screenMode != LcdScreenMode.TRAINING_GAME) return
        val t = state.training

        if (t.phase == TrainingPhase.RESULT) {
            soundEngine.play(RetroSound.CONFIRM)
            _uiState.update { it.copy(screenMode = LcdScreenMode.HOME) }
            return
        }
        if (t.phase != TrainingPhase.AIMING) return

        val power = t.gaugeValue
        val isCrit = power >= 0.80f
        val isHit = power >= 0.48f

        if (isCrit) {
            soundEngine.play(RetroSound.TRAIN_CRIT)
        } else if (isHit) {
            soundEngine.play(RetroSound.TRAIN_HIT)
        } else {
            soundEngine.play(RetroSound.DAMAGE)
        }

        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    training = t.copy(
                        phase = TrainingPhase.FIRING,
                        projectileProgress = 0f,
                        lastShotWasCrit = isCrit,
                        lastShotWasHit = isHit,
                        bannerText = when {
                            isCrit -> "¡GOLPE CRÍTICO!"
                            isHit -> "¡BUEN IMPACTO!"
                            else -> "POTENCIA BAJA..."
                        }
                    )
                )
            }
            for (step in 1..10) {
                delay(42L)
                _uiState.update { cur ->
                    cur.copy(training = cur.training.copy(projectileProgress = step / 10f))
                }
            }

            val newHits = if (isHit) t.hits + 1 else t.hits
            val newCrits = if (isCrit) t.crits + 1 else t.crits
            val wallLeft = (t.wallBlocksLeft - if (isCrit) 2 else if (isHit) 1 else 0).coerceAtLeast(0)

            delay(360L)

            if (t.round >= t.totalRounds) {
                finishTraining(newHits, newCrits, wallLeft)
            } else {
                val nextRound = t.round + 1
                _uiState.update { cur ->
                    cur.copy(
                        training = cur.training.copy(
                            round = nextRound,
                            hits = newHits,
                            crits = newCrits,
                            wallBlocksLeft = wallLeft,
                            gaugeValue = 0.05f,
                            gaugeIncreasing = true,
                            phase = TrainingPhase.AIMING,
                            projectileProgress = 0f,
                            bannerText = "RONDA $nextRound/${t.totalRounds} • ¡PULSA B!"
                        )
                    )
                }
            }
        }
    }

    private suspend fun finishTraining(hits: Int, crits: Int, wallLeft: Int) {
        minigameJob?.cancel()
        val state = _uiState.value
        val pet = state.pet ?: return
        val success = hits >= 3
        soundEngine.play(if (success) RetroSound.VICTORY else RetroSound.DEFEAT)

        val strengthGain = if (hits >= 4) 2 else if (hits >= 2) 1 else 0
        val effortGain = if (success) 1 else 0
        val now = System.currentTimeMillis()
        val updated = pet.copy(
            strength = (pet.strength + strengthGain).coerceAtMost(4),
            effort = (pet.effort + effortGain).coerceAtMost(4),
            weight = (pet.weight - 2).coerceAtLeast(state.species.minWeight),
            trainingsStage = pet.trainingsStage + 1,
            trainingsTotal = pet.trainingsTotal + 1,
            carePointsStage = pet.carePointsStage + if (success) 2 else 1,
            lastTickEpochMs = now
        )
        val ready = !updated.pendingEvolution &&
            state.species.canEvolveFurther() &&
            CareEvolutionEngine.evolutionProgress(updated, now) >= 1f
        repository.savePetState(updated.copy(pendingEvolution = updated.pendingEvolution || ready))
        repository.logEvent(
            category = "TRAIN",
            title = if (success) "Entrenamiento superado" else "Práctica de fuerza",
            detail = "$hits/5 aciertos ($crits críticos). +$strengthGain Fuerza, -2G.",
            timestampMs = now
        )

        _uiState.update { cur ->
            cur.copy(
                training = cur.training.copy(
                    hits = hits,
                    crits = crits,
                    wallBlocksLeft = wallLeft,
                    phase = TrainingPhase.RESULT,
                    bannerText = if (success) "¡ÉXITO! $hits/5 ACIERTOS" else "PRÁCTICA: $hits/5"
                )
            )
        }
        if (ready) {
            showToast("¡${state.species.displayName} está listo para evolucionar!")
        }
    }

    // ─────────────── MINIJUEGO 2: BATALLA CONTRA RIVALES ────────────────

    private fun startBattleMinigame(rival: RivalDigimon) {
        soundEngine.play(RetroSound.CONFIRM)
        minigameJob?.cancel()
        _uiState.update {
            it.copy(
                screenMode = LcdScreenMode.BATTLE_GAME,
                battle = BattleMinigameState(
                    rival = rival,
                    round = 1,
                    playerHp = 3,
                    rivalHp = 3,
                    chargeLevel = 0.1f,
                    chargeTimeLeftMs = 2200,
                    phase = BattlePhase.INTRO,
                    bannerText = "VS ${rival.displayName.uppercase()}"
                )
            )
        }
        runBattleFlow()
    }

    fun onBattleChargeTap() {
        val state = _uiState.value
        if (state.screenMode != LcdScreenMode.BATTLE_GAME) return
        val b = state.battle
        when (b.phase) {
            BattlePhase.CHARGING -> {
                soundEngine.play(RetroSound.NAVIGATE)
                _uiState.update { cur ->
                    cur.copy(
                        battle = cur.battle.copy(
                            chargeLevel = (cur.battle.chargeLevel + 0.13f).coerceAtMost(1f)
                        )
                    )
                }
            }
            BattlePhase.FINISHED -> {
                soundEngine.play(RetroSound.CONFIRM)
                _uiState.update { it.copy(screenMode = LcdScreenMode.HOME) }
            }
            else -> Unit
        }
    }

    private fun runBattleFlow() {
        minigameJob?.cancel()
        minigameJob = viewModelScope.launch {
            delay(900L)

            while (true) {
                val curState = _uiState.value
                if (curState.screenMode != LcdScreenMode.BATTLE_GAME) return@launch
                val b = curState.battle
                if (b.playerHp <= 0 || b.rivalHp <= 0) break

                // Phase 1: Player rapidly taps B to charge attack
                _uiState.update {
                    it.copy(
                        battle = b.copy(
                            phase = BattlePhase.CHARGING,
                            chargeLevel = 0.12f,
                            chargeTimeLeftMs = 2000,
                            bannerText = "¡PULSA B RÁPIDO! ASALTO ${b.round}"
                        )
                    )
                }

                var timeLeft = 2000
                while (timeLeft > 0) {
                    delay(50L)
                    if (_uiState.value.screenMode != LcdScreenMode.BATTLE_GAME) return@launch
                    timeLeft -= 50
                    _uiState.update { st ->
                        val decayed = (st.battle.chargeLevel - 0.008f).coerceAtLeast(0.08f)
                        st.copy(
                            battle = st.battle.copy(
                                chargeLevel = decayed,
                                chargeTimeLeftMs = timeLeft
                            )
                        )
                    }
                }

                // Phase 2: Clash projectiles!
                val snapshot = _uiState.value
                val playerPower = snapshot.effectivePower + (snapshot.battle.chargeLevel * 38f).toInt() + Random.nextInt(-8, 12)
                val rivalPower = snapshot.battle.rival.power + Random.nextInt(-10, 14)
                val playerWinsRound = playerPower >= rivalPower

                soundEngine.play(RetroSound.ATTACK)
                _uiState.update { st ->
                    st.copy(
                        battle = st.battle.copy(
                            phase = BattlePhase.CLASH,
                            clashProgress = 0f,
                            playerWonRound = playerWinsRound,
                            bannerText = snapshot.species.signatureAttack.uppercase()
                        )
                    )
                }

                for (step in 1..12) {
                    delay(50L)
                    if (_uiState.value.screenMode != LcdScreenMode.BATTLE_GAME) return@launch
                    _uiState.update { st ->
                        st.copy(battle = st.battle.copy(clashProgress = step / 12f))
                    }
                }

                // Phase 3: Apply round damage
                soundEngine.play(if (playerWinsRound) RetroSound.TRAIN_CRIT else RetroSound.DAMAGE)
                val afterBattle = _uiState.value.battle
                val nextPlayerHp = if (playerWinsRound) afterBattle.playerHp else (afterBattle.playerHp - 1).coerceAtLeast(0)
                val nextRivalHp = if (playerWinsRound) (afterBattle.rivalHp - 1).coerceAtLeast(0) else afterBattle.rivalHp

                _uiState.update { st ->
                    st.copy(
                        battle = st.battle.copy(
                            phase = BattlePhase.ROUND_RESULT,
                            playerHp = nextPlayerHp,
                            rivalHp = nextRivalHp,
                            bannerText = if (playerWinsRound) "¡IMPACTO DIRECTO!" else "¡GOLPE RECIBIDO!"
                        )
                    )
                }
                delay(850L)

                if (nextPlayerHp <= 0 || nextRivalHp <= 0) {
                    finishBattle(playerWon = nextRivalHp <= 0)
                    return@launch
                } else {
                    _uiState.update { st ->
                        st.copy(battle = st.battle.copy(round = st.battle.round + 1))
                    }
                }
            }
        }
    }

    private suspend fun finishBattle(playerWon: Boolean) {
        val state = _uiState.value
        val pet = state.pet ?: return
        val rival = state.battle.rival
        soundEngine.play(if (playerWon) RetroSound.VICTORY else RetroSound.DEFEAT)

        val now = System.currentTimeMillis()
        val newTotal = pet.battlesTotal + 1
        val newWon = if (playerWon) pet.battlesWon + 1 else pet.battlesWon
        val injured = !playerWon && Random.nextFloat() < 0.30f

        val updated = pet.copy(
            battlesTotal = newTotal,
            battlesWon = newWon,
            battlesStage = pet.battlesStage + 1,
            battlesWonStage = if (playerWon) pet.battlesWonStage + 1 else pet.battlesWonStage,
            effort = (pet.effort + if (playerWon) 1 else 0).coerceAtMost(4),
            weight = (pet.weight - 1).coerceAtLeast(state.species.minWeight),
            isSick = pet.isSick || injured,
            carePointsStage = pet.carePointsStage + if (playerWon) 2 else 1,
            lastTickEpochMs = now
        )
        val ready = !updated.pendingEvolution &&
            state.species.canEvolveFurther() &&
            CareEvolutionEngine.evolutionProgress(updated, now) >= 1f

        repository.savePetState(updated.copy(pendingEvolution = updated.pendingEvolution || ready))
        val winRate = CareEvolutionEngine.winRatePercent(newTotal, newWon)
        repository.unlockSpecies(state.species, winRate = winRate, nowMs = now)
        repository.logEvent(
            category = "BATTLE",
            title = if (playerWon) "Victoria vs ${rival.displayName}" else "Derrota vs ${rival.displayName}",
            detail = if (playerWon) {
                "${state.species.displayName} venció con ${state.species.signatureAttack} ($winRate% victorias)."
            } else if (injured) {
                "${state.species.displayName} resultó herido. Usa Medicina para curarlo."
            } else {
                "Buen combate. Entrena más fuerza para la revancha."
            },
            timestampMs = now
        )

        _uiState.update { st ->
            st.copy(
                battle = st.battle.copy(
                    phase = BattlePhase.FINISHED,
                    playerWonBattle = playerWon,
                    bannerText = if (playerWon) "¡VICTORIA!" else "DERROTA..."
                )
            )
        }
        if (ready) {
            showToast("¡${state.species.displayName} está listo para evolucionar!")
        }
    }

    // ──────────────────── EVOLUTION SEQUENCE ────────────────────────────

    fun triggerEvolutionSequence() {
        val state = _uiState.value
        val pet = state.pet ?: return
        if (!state.species.canEvolveFurther()) return

        val nextSpecies = CareEvolutionEngine.determineNextSpecies(pet)
        val isHatching = state.species == DigimonSpecies.DIGITAMA

        minigameJob?.cancel()
        actionAnimJob?.cancel()
        soundEngine.play(if (isHatching) RetroSound.HATCH else RetroSound.EVOLVE)

        actionAnimJob = viewModelScope.launch {
            _uiState.update {
                it.copy(
                    screenMode = LcdScreenMode.EVOLUTION_ANIM,
                    showDigiDexSheet = false,
                    evolutionAnim = EvolutionAnimState(
                        fromSpecies = state.species,
                        toSpecies = nextSpecies,
                        step = 0,
                        finished = false
                    )
                )
            }

            for (step in 1..12) {
                delay(180L)
                _uiState.update { cur ->
                    cur.copy(evolutionAnim = cur.evolutionAnim?.copy(step = step))
                }
            }

            val now = System.currentTimeMillis()
            val winRate = CareEvolutionEngine.winRatePercent(pet.battlesTotal, pet.battlesWon)
            val evolvedState = pet.copy(
                speciesName = nextSpecies.name,
                stageEnteredAtEpochMs = now,
                lastTickEpochMs = now,
                hunger = maxOf(pet.hunger, 3),
                strength = maxOf(pet.strength, 2),
                weight = maxOf(pet.weight, nextSpecies.minWeight),
                isSick = false,
                careMistakesStage = 0,
                trainingsStage = 0,
                battlesStage = 0,
                battlesWonStage = 0,
                carePointsStage = 0,
                pendingEvolution = false
            )
            repository.savePetState(evolvedState)
            repository.unlockSpecies(nextSpecies, winRate = winRate, nowMs = now)
            repository.logEvent(
                category = "EVOLVE",
                title = if (isHatching) "¡Nació ${nextSpecies.displayName}!" else "¡Digievolución a ${nextSpecies.displayName}!",
                detail = nextSpecies.description,
                timestampMs = now
            )

            _uiState.update { cur ->
                cur.copy(
                    evolutionAnim = cur.evolutionAnim?.copy(step = 13, finished = true)
                )
            }
            delay(2200L)
            if (_uiState.value.screenMode == LcdScreenMode.EVOLUTION_ANIM) {
                _uiState.update { it.copy(screenMode = LcdScreenMode.HOME, evolutionAnim = null) }
            }
        }
    }

    // ────────────────── SETTINGS, SHELL & DIGIDEX ───────────────────────

    fun toggleSound() {
        val pet = _uiState.value.pet ?: return
        val next = !pet.soundEnabled
        soundEngine.enabled = next
        if (next) soundEngine.play(RetroSound.CONFIRM)
        viewModelScope.launch {
            repository.savePetState(pet.copy(soundEnabled = next))
        }
    }

    fun cycleShellTheme() {
        val pet = _uiState.value.pet ?: return
        soundEngine.play(RetroSound.NAVIGATE)
        val themes = ShellTheme.entries
        val currentIdx = themes.indexOfFirst { it.id == pet.shellThemeId }.coerceAtLeast(0)
        val nextTheme = themes[(currentIdx + 1) % themes.size]
        viewModelScope.launch {
            repository.savePetState(pet.copy(shellThemeId = nextTheme.id))
        }
        showToast("Carcasa: ${nextTheme.label}")
    }

    fun setDigiDexSheetVisible(visible: Boolean) {
        soundEngine.play(if (visible) RetroSound.CONFIRM else RetroSound.CANCEL)
        _uiState.update { it.copy(showDigiDexSheet = visible) }
    }

    fun requestNewEggDialog(show: Boolean) {
        _uiState.update { it.copy(showResetConfirmDialog = show) }
    }

    fun confirmNewEgg() {
        val pet = _uiState.value.pet ?: return
        minigameJob?.cancel()
        actionAnimJob?.cancel()
        soundEngine.play(RetroSound.HATCH)
        viewModelScope.launch {
            repository.resetToNewEgg(
                keepThemeId = pet.shellThemeId,
                keepSoundEnabled = pet.soundEnabled
            )
            _uiState.update {
                it.copy(
                    screenMode = LcdScreenMode.HOME,
                    showResetConfirmDialog = false,
                    showDigiDexSheet = false,
                    selectedIcon = LcdIcon.STATUS
                )
            }
            showToast("¡Nuevo Digitama listo!")
        }
    }

    fun requestPinHomeWidget() {
        soundEngine.play(RetroSound.CONFIRM)
        val launched = DigiPetWidgetUpdater.requestPinWidget(getApplication())
        if (!launched) {
            showToast("Mantén pulsada tu pantalla de inicio → Widgets → DigiPet Color")
        }
    }

    private fun showToast(message: String) {
        toastJob?.cancel()
        _uiState.update { it.copy(toastMessage = message) }
        toastJob = viewModelScope.launch {
            delay(3000L)
            _uiState.update { it.copy(toastMessage = null) }
        }
    }
}

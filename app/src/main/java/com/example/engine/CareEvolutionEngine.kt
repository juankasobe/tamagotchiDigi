package com.example.engine

import com.example.data.PetStateEntity
import com.example.model.DigimonSpecies
import com.example.model.EvolutionStage
import java.util.Calendar
import kotlin.math.min

data class SimulationResult(
    val updatedState: PetStateEntity,
    val newCareMistakeOccurred: Boolean = false,
    val evolutionJustBecameReady: Boolean = false,
    val mistakeReason: String? = null
)

object CareEvolutionEngine {

    private const val MAX_OFFLINE_CATCHUP_MS = 12L * 60L * 60L * 1000L // Cap at 12h so pet isn't unfairly ruined

    fun speciesOf(state: PetStateEntity): DigimonSpecies {
        return DigimonSpecies.entries.find { it.name == state.speciesName } ?: DigimonSpecies.DIGITAMA
    }

    fun ageDays(bornAtMs: Long, nowMs: Long): Int {
        val elapsedMs = (nowMs - bornAtMs).coerceAtLeast(0L)
        return (elapsedMs / (24L * 60L * 60L * 1000L)).toInt()
    }

    fun winRatePercent(total: Int, won: Int): Int {
        if (total <= 0) return 0
        return ((won * 100f) / total).toInt().coerceIn(0, 100)
    }

    fun effectivePower(state: PetStateEntity): Int {
        val species = speciesOf(state)
        val sickPenalty = if (state.isSick) 14 else 0
        val weightPenalty = if (state.weight > species.minWeight + 25) 6 else 0
        return (species.basePower + state.strength * 4 + state.effort * 6 + min(state.trainingsTotal, 20) * 2 - sickPenalty - weightPenalty)
            .coerceAtLeast(10)
    }

    /**
     * Combines real elapsed time in the current stage with active daily care points
     * so both natural real-time care and active play progress the evolution gauge.
     */
    fun evolutionProgress(state: PetStateEntity, nowMs: Long): Float {
        val species = speciesOf(state)
        if (!species.canEvolveFurther()) return 1f
        if (state.pendingEvolution) return 1f

        val elapsedMs = (nowMs - state.stageEnteredAtEpochMs).coerceAtLeast(0L)
        val careBonusMs = when (species.stage) {
            EvolutionStage.EGG -> state.carePointsStage * 12_000L
            EvolutionStage.BABY_I -> state.carePointsStage * 22_000L
            EvolutionStage.BABY_II -> state.carePointsStage * 30_000L
            EvolutionStage.ROOKIE -> state.carePointsStage * 20L * 60L * 1000L // 12 active cares = ready
            EvolutionStage.CHAMPION -> state.carePointsStage * 34L * 60L * 1000L
            EvolutionStage.ULTIMATE -> 0L
        }
        val effectiveElapsed = elapsedMs + careBonusMs
        return (effectiveElapsed.toFloat() / species.stageDurationMs.toFloat()).coerceIn(0f, 1f)
    }

    /**
     * Determines the next evolution strictly from daily care quality, trainings, hygiene, and battles.
     */
    fun determineNextSpecies(state: PetStateEntity): DigimonSpecies {
        val current = speciesOf(state)
        val stageWinRate = winRatePercent(state.battlesStage, state.battlesWonStage)
        val overallWinRate = winRatePercent(state.battlesTotal, state.battlesWon)

        return when (current) {
            DigimonSpecies.DIGITAMA -> DigimonSpecies.BOTAMON
            DigimonSpecies.BOTAMON -> DigimonSpecies.KOROMON
            DigimonSpecies.KOROMON -> DigimonSpecies.AGUMON
            DigimonSpecies.AGUMON -> {
                when {
                    // Best care: Greymon
                    state.careMistakesStage <= 1 &&
                        state.trainingsStage >= 3 &&
                        (state.battlesStage < 2 || stageWinRate >= 60) -> DigimonSpecies.GREYMON

                    // High battle / rough care: Devimon
                    state.careMistakesStage >= 3 &&
                        state.battlesStage >= 2 -> DigimonSpecies.DEVIMON

                    // Heavy training + slight neglect: Meramon
                    state.trainingsStage >= 4 &&
                        state.careMistakesStage in 2..3 -> DigimonSpecies.MERAMON

                    // Frequent neglect or dirty environment: Numemon
                    state.careMistakesStage >= 4 ||
                        (state.poopCount >= 3 && state.trainingsStage < 2) -> DigimonSpecies.NUMEMON

                    // Balanced reliable care: Tyranomon
                    else -> DigimonSpecies.TYRANOMON
                }
            }
            DigimonSpecies.GREYMON, DigimonSpecies.TYRANOMON -> {
                if (state.careMistakesStage <= 2 &&
                    state.trainingsStage >= 4 &&
                    state.battlesTotal >= 4 &&
                    overallWinRate >= 70
                ) {
                    DigimonSpecies.METALGREYMON
                } else {
                    DigimonSpecies.MAMEMON
                }
            }
            DigimonSpecies.NUMEMON -> {
                // Classic Numemon redemption arc into Monzaemon
                if (state.careMistakesStage <= 1 &&
                    state.poopCount == 0 &&
                    (state.battlesStage == 0 || stageWinRate >= 60)
                ) {
                    DigimonSpecies.MONZAEMON
                } else {
                    DigimonSpecies.MAMEMON
                }
            }
            DigimonSpecies.MERAMON, DigimonSpecies.DEVIMON -> DigimonSpecies.MAMEMON
            DigimonSpecies.METALGREYMON, DigimonSpecies.MAMEMON, DigimonSpecies.MONZAEMON -> current
        }
    }

    fun isNightTime(nowMs: Long): Boolean {
        val cal = Calendar.getInstance().apply { timeInMillis = nowMs }
        val hour = cal.get(Calendar.HOUR_OF_DAY)
        return hour >= 22 || hour < 7
    }

    fun isSad(state: PetStateEntity): Boolean {
        val species = speciesOf(state)
        if (species == DigimonSpecies.DIGITAMA || state.isSleeping || state.isSick) return false
        return state.hunger <= 1 || state.strength == 0 || state.poopCount >= 3
    }

    fun resolveHomePose(
        state: PetStateEntity,
        animTick: Int,
        overridePose: com.example.sprites.SpritePose? = null
    ): com.example.sprites.SpritePose {
        if (overridePose != null) return overridePose
        val species = speciesOf(state)
        return when {
            state.isSleeping -> com.example.sprites.SpritePose.SLEEP
            state.isSick -> com.example.sprites.SpritePose.SICK
            isSad(state) -> com.example.sprites.SpritePose.SAD
            species == DigimonSpecies.DIGITAMA && state.pendingEvolution -> {
                if (animTick % 2 == 0) com.example.sprites.SpritePose.HAPPY else com.example.sprites.SpritePose.IDLE_2
            }
            animTick % 2 == 0 -> com.example.sprites.SpritePose.IDLE_1
            else -> com.example.sprites.SpritePose.IDLE_2
        }
    }

    fun needsAttention(state: PetStateEntity): Boolean {
        val species = speciesOf(state)
        if (species == DigimonSpecies.DIGITAMA) return state.pendingEvolution
        return state.hunger <= 1 ||
            state.strength == 0 ||
            state.poopCount >= 3 ||
            state.isSick ||
            state.pendingEvolution
    }

    fun simulateElapsedTime(state: PetStateEntity, nowMs: Long): SimulationResult {
        val species = speciesOf(state)
        val rawElapsed = (nowMs - state.lastTickEpochMs).coerceAtLeast(0L)
        val elapsedMs = rawElapsed.coerceAtMost(MAX_OFFLINE_CATCHUP_MS)

        if (elapsedMs < 5_000L) {
            val ready = !state.pendingEvolution && species.canEvolveFurther() && evolutionProgress(state, nowMs) >= 1f
            return SimulationResult(
                updatedState = if (ready) state.copy(pendingEvolution = true) else state,
                evolutionJustBecameReady = ready
            )
        }

        // Egg only advances hatch progress
        if (species == DigimonSpecies.DIGITAMA) {
            val ready = evolutionProgress(state, nowMs) >= 1f
            val updated = state.copy(
                lastTickEpochMs = nowMs,
                pendingEvolution = state.pendingEvolution || ready
            )
            return SimulationResult(
                updatedState = updated,
                evolutionJustBecameReady = !state.pendingEvolution && ready
            )
        }

        val elapsedMinutes = (elapsedMs / 60_000L).toInt()
        var hunger = state.hunger
        var strength = state.strength
        var poopCount = state.poopCount
        var isSick = state.isSick
        var isSleeping = state.isSleeping
        var lightsOn = state.lightsOn
        var careMistakesStage = state.careMistakesStage
        var careMistakesTotal = state.careMistakesTotal
        var emptyStatMinutes = state.emptyStatMinutes
        var sleepDebtMinutes = state.sleepDebtMinutes
        var newMistake = false
        var mistakeReason: String? = null

        val night = isNightTime(nowMs)
        if (!lightsOn) {
            isSleeping = true
        } else if (!night && isSleeping) {
            isSleeping = false
        }

        if (elapsedMinutes > 0) {
            if (!isSleeping) {
                val hungerDrops = elapsedMinutes / 40
                val strengthDrops = elapsedMinutes / 55
                val newPoops = elapsedMinutes / 45

                if (hungerDrops > 0) hunger = (hunger - hungerDrops).coerceAtLeast(0)
                if (strengthDrops > 0) strength = (strength - strengthDrops).coerceAtLeast(0)
                if (newPoops > 0) poopCount = (poopCount + newPoops).coerceAtMost(4)

                if (hunger == 0 || poopCount >= 4) {
                    emptyStatMinutes += elapsedMinutes
                    if (emptyStatMinutes >= 35) {
                        careMistakesStage += 1
                        careMistakesTotal += 1
                        emptyStatMinutes = 0
                        newMistake = true
                        mistakeReason = if (poopCount >= 4) {
                            "Desechos acumulados sin limpiar"
                        } else {
                            "Hambre sin atender demasiado tiempo"
                        }
                    }
                } else {
                    emptyStatMinutes = 0
                }

                if (poopCount >= 4 && !isSick) {
                    isSick = true
                }

                if (night && lightsOn) {
                    sleepDebtMinutes += elapsedMinutes
                    if (sleepDebtMinutes >= 45) {
                        careMistakesStage += 1
                        careMistakesTotal += 1
                        sleepDebtMinutes = 0
                        newMistake = true
                        mistakeReason = "Luz encendida en horario de sueño"
                    }
                } else {
                    sleepDebtMinutes = 0
                }
            } else {
                // Sleeping gently rests the Digimon and clears minor fatigue
                sleepDebtMinutes = 0
                emptyStatMinutes = 0
            }
        }

        val provisional = state.copy(
            lastTickEpochMs = nowMs,
            hunger = hunger,
            strength = strength,
            poopCount = poopCount,
            isSick = isSick,
            isSleeping = isSleeping,
            lightsOn = lightsOn,
            careMistakesStage = careMistakesStage,
            careMistakesTotal = careMistakesTotal,
            emptyStatMinutes = emptyStatMinutes,
            sleepDebtMinutes = sleepDebtMinutes
        )

        val ready = !state.pendingEvolution && species.canEvolveFurther() && evolutionProgress(provisional, nowMs) >= 1f
        val finalState = provisional.copy(pendingEvolution = state.pendingEvolution || ready)

        return SimulationResult(
            updatedState = finalState,
            newCareMistakeOccurred = newMistake,
            evolutionJustBecameReady = !state.pendingEvolution && ready,
            mistakeReason = mistakeReason
        )
    }
}

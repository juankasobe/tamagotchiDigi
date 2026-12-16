package com.example.viewmodel

import com.example.data.CareLogEntity
import com.example.data.DigiDexEntity
import com.example.data.PetStateEntity
import com.example.model.DigimonSpecies
import com.example.model.LcdIcon
import com.example.model.RivalDigimon
import com.example.model.ShellTheme
import com.example.sprites.SpritePose

enum class LcdScreenMode {
    HOME,
    STATS,
    FEED_MENU,
    EATING_ANIM,
    TRAINING_GAME,
    BATTLE_SELECT,
    BATTLE_GAME,
    CLEANING_ANIM,
    HEALING_ANIM,
    EVOLUTION_ANIM
}

enum class FeedOption(val label: String) {
    MEAT("CARNE"),
    PROTEIN("VITAMINA")
}

enum class TrainingPhase {
    AIMING,
    FIRING,
    RESULT
}

data class TrainingMinigameState(
    val round: Int = 1,
    val totalRounds: Int = 5,
    val hits: Int = 0,
    val crits: Int = 0,
    val gaugeValue: Float = 0f,       // 0f..1f oscillating bar
    val gaugeIncreasing: Boolean = true,
    val phase: TrainingPhase = TrainingPhase.AIMING,
    val projectileProgress: Float = 0f,
    val lastShotWasCrit: Boolean = false,
    val lastShotWasHit: Boolean = false,
    val wallBlocksLeft: Int = 5,
    val bannerText: String = "¡PULSA B EN ZONA DORADA!"
)

enum class BattlePhase {
    INTRO,
    CHARGING,
    CLASH,
    ROUND_RESULT,
    FINISHED
}

data class BattleMinigameState(
    val rival: RivalDigimon = RivalDigimon.BETAMON,
    val round: Int = 1,
    val playerHp: Int = 3,
    val rivalHp: Int = 3,
    val chargeLevel: Float = 0f,       // 0f..1f tapped by player
    val chargeTimeLeftMs: Int = 2200,
    val phase: BattlePhase = BattlePhase.INTRO,
    val clashProgress: Float = 0f,
    val playerWonRound: Boolean = false,
    val playerWonBattle: Boolean = false,
    val bannerText: String = "¡PREPÁRATE!"
)

data class EvolutionAnimState(
    val fromSpecies: DigimonSpecies,
    val toSpecies: DigimonSpecies,
    val step: Int = 0, // 0..10 flashing steps, 11+ reveal
    val finished: Boolean = false
)

data class DigiPetUiState(
    val isLoading: Boolean = true,
    val pet: PetStateEntity? = null,
    val species: DigimonSpecies = DigimonSpecies.DIGITAMA,
    val shellTheme: ShellTheme = ShellTheme.CRIMSON_BRICK,
    val selectedIcon: LcdIcon = LcdIcon.STATUS,
    val screenMode: LcdScreenMode = LcdScreenMode.HOME,
    val statsPage: Int = 0, // 0 = Vitals, 1 = Battle/Care, 2 = Evolution Progress
    val selectedFeedOption: FeedOption = FeedOption.MEAT,
    val selectedRivalIndex: Int = 0,
    val animTick: Int = 0,
    val petXNormalized: Float = 0.5f, // 0.22..0.78 horizontal wandering
    val facingRight: Boolean = false,
    val overridePose: SpritePose? = null,
    val eatStage: Int = 0, // 0=full, 1=half, 2=bone
    val eatIsProtein: Boolean = false,
    val cleanWaveProgress: Float = 0f,
    val toastMessage: String? = null,
    val training: TrainingMinigameState = TrainingMinigameState(),
    val battle: BattleMinigameState = BattleMinigameState(),
    val evolutionAnim: EvolutionAnimState? = null,
    val digiDex: List<DigiDexEntity> = emptyList(),
    val careLogs: List<CareLogEntity> = emptyList(),
    val ageDays: Int = 0,
    val winRate: Int = 0,
    val effectivePower: Int = 0,
    val evolutionProgress: Float = 0f,
    val needsAttention: Boolean = false,
    val showDigiDexSheet: Boolean = false,
    val showResetConfirmDialog: Boolean = false
)

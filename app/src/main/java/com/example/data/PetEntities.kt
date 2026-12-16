package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pet_state")
data class PetStateEntity(
    @PrimaryKey val id: Int = 1,
    val speciesName: String,
    val bornAtEpochMs: Long,
    val stageEnteredAtEpochMs: Long,
    val lastTickEpochMs: Long,
    val hunger: Int = 3,          // 0..4 hearts
    val strength: Int = 2,        // 0..4 hearts
    val effort: Int = 0,          // 0..4 hearts (earned via training)
    val weight: Int = 1,          // grams
    val poopCount: Int = 0,       // 0..4
    val isSick: Boolean = false,
    val lightsOn: Boolean = true,
    val isSleeping: Boolean = false,
    val careMistakesStage: Int = 0,
    val careMistakesTotal: Int = 0,
    val trainingsStage: Int = 0,
    val trainingsTotal: Int = 0,
    val battlesTotal: Int = 0,
    val battlesWon: Int = 0,
    val battlesStage: Int = 0,
    val battlesWonStage: Int = 0,
    val carePointsStage: Int = 0, // active care points accelerating evolution gauge
    val sleepDebtMinutes: Int = 0,
    val emptyStatMinutes: Int = 0,
    val shellThemeId: String = "crimson",
    val soundEnabled: Boolean = true,
    val pendingEvolution: Boolean = false
)

@Entity(tableName = "digidex")
data class DigiDexEntity(
    @PrimaryKey val speciesName: String,
    val unlocked: Boolean = false,
    val timesReached: Int = 0,
    val firstUnlockedAtEpochMs: Long = 0L,
    val bestWinRate: Int = 0
)

@Entity(tableName = "care_logs")
data class CareLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val timestampEpochMs: Long,
    val category: String, // FEED, TRAIN, BATTLE, CLEAN, HEAL, SLEEP, EVOLVE, MISTAKE
    val title: String,
    val detail: String
)

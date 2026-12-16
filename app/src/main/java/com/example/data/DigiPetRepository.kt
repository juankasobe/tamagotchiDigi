package com.example.data

import com.example.model.DigimonSpecies
import kotlinx.coroutines.flow.Flow

class DigiPetRepository(private val dao: DigiPetDao) {

    val petState: Flow<PetStateEntity?> = dao.observePetState()
    val digiDex: Flow<List<DigiDexEntity>> = dao.observeDigiDex()
    val recentCareLogs: Flow<List<CareLogEntity>> = dao.observeRecentCareLogs()

    suspend fun ensureInitialized(nowMs: Long = System.currentTimeMillis()): PetStateEntity {
        val seedEntries = DigimonSpecies.entries.map { species ->
            DigiDexEntity(
                speciesName = species.name,
                unlocked = species == DigimonSpecies.DIGITAMA,
                timesReached = if (species == DigimonSpecies.DIGITAMA) 1 else 0,
                firstUnlockedAtEpochMs = if (species == DigimonSpecies.DIGITAMA) nowMs else 0L
            )
        }
        dao.seedDigiDex(seedEntries)

        val existing = dao.getPetStateOnce()
        if (existing != null) {
            return existing
        }

        val initial = createFreshEggState(nowMs = nowMs)
        dao.upsertPetState(initial)
        logEvent(
            category = "EVOLVE",
            title = "Digitama recibido",
            detail = "Tu aventura comienza. Dale calor o espera unos segundos para que eclosione.",
            timestampMs = nowMs
        )
        return initial
    }

    suspend fun savePetState(state: PetStateEntity) {
        dao.upsertPetState(state)
    }

    suspend fun unlockSpecies(species: DigimonSpecies, winRate: Int, nowMs: Long = System.currentTimeMillis()) {
        val current = dao.getDigiDexEntry(species.name)
        val updated = if (current == null) {
            DigiDexEntity(
                speciesName = species.name,
                unlocked = true,
                timesReached = 1,
                firstUnlockedAtEpochMs = nowMs,
                bestWinRate = winRate
            )
        } else {
            current.copy(
                unlocked = true,
                timesReached = current.timesReached + 1,
                firstUnlockedAtEpochMs = if (current.firstUnlockedAtEpochMs == 0L) nowMs else current.firstUnlockedAtEpochMs,
                bestWinRate = maxOf(current.bestWinRate, winRate)
            )
        }
        dao.upsertDigiDex(updated)
    }

    suspend fun logEvent(
        category: String,
        title: String,
        detail: String,
        timestampMs: Long = System.currentTimeMillis()
    ) {
        dao.insertCareLog(
            CareLogEntity(
                timestampEpochMs = timestampMs,
                category = category,
                title = title,
                detail = detail
            )
        )
        dao.pruneOldLogs()
    }

    suspend fun resetToNewEgg(
        keepThemeId: String,
        keepSoundEnabled: Boolean,
        nowMs: Long = System.currentTimeMillis()
    ): PetStateEntity {
        val fresh = createFreshEggState(
            nowMs = nowMs,
            shellThemeId = keepThemeId,
            soundEnabled = keepSoundEnabled
        )
        dao.upsertPetState(fresh)
        unlockSpecies(DigimonSpecies.DIGITAMA, winRate = 0, nowMs = nowMs)
        logEvent(
            category = "EVOLVE",
            title = "Nuevo Digitama",
            detail = "Comenzaste una nueva crianza conservando tu DigiDex.",
            timestampMs = nowMs
        )
        return fresh
    }

    private fun createFreshEggState(
        nowMs: Long,
        shellThemeId: String = "crimson",
        soundEnabled: Boolean = true
    ): PetStateEntity = PetStateEntity(
        id = 1,
        speciesName = DigimonSpecies.DIGITAMA.name,
        bornAtEpochMs = nowMs,
        stageEnteredAtEpochMs = nowMs,
        lastTickEpochMs = nowMs,
        hunger = 4,
        strength = 2,
        effort = 0,
        weight = 1,
        poopCount = 0,
        isSick = false,
        lightsOn = true,
        isSleeping = false,
        shellThemeId = shellThemeId,
        soundEnabled = soundEnabled
    )
}

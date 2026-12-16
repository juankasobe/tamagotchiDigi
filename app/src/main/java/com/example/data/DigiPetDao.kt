package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface DigiPetDao {

    @Query("SELECT * FROM pet_state WHERE id = 1")
    fun observePetState(): Flow<PetStateEntity?>

    @Query("SELECT * FROM pet_state WHERE id = 1")
    suspend fun getPetStateOnce(): PetStateEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertPetState(state: PetStateEntity)

    @Query("SELECT * FROM digidex")
    fun observeDigiDex(): Flow<List<DigiDexEntity>>

    @Query("SELECT * FROM digidex WHERE speciesName = :speciesName")
    suspend fun getDigiDexEntry(speciesName: String): DigiDexEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDigiDex(entry: DigiDexEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun seedDigiDex(entries: List<DigiDexEntity>)

    @Query("SELECT * FROM care_logs ORDER BY timestampEpochMs DESC LIMIT 40")
    fun observeRecentCareLogs(): Flow<List<CareLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCareLog(log: CareLogEntity)

    @Query("DELETE FROM care_logs WHERE id NOT IN (SELECT id FROM care_logs ORDER BY timestampEpochMs DESC LIMIT 60)")
    suspend fun pruneOldLogs()
}

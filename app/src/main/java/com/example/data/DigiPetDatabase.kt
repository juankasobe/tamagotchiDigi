package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        PetStateEntity::class,
        DigiDexEntity::class,
        CareLogEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class DigiPetDatabase : RoomDatabase() {
    abstract fun digiPetDao(): DigiPetDao

    companion object {
        @Volatile
        private var INSTANCE: DigiPetDatabase? = null

        fun getInstance(context: Context): DigiPetDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    DigiPetDatabase::class.java,
                    "digipet_color.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}

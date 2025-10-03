package com.ginaf.rekomendasibubur.data.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Alternative::class], version = 1, exportSchema = false)
abstract class AlternativeDatabase: RoomDatabase() {

    abstract fun alternativeDao(): AlternativeDao

    companion object {
        @Volatile
        private var INSTANCE: AlternativeDatabase? = null
        fun getDatabase(context: Context): AlternativeDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AlternativeDatabase::class.java,
                    "alternative_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
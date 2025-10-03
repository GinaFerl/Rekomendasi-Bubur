package com.ginaf.rekomendasibubur.data.room

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface AlternativeDao {
    @Query("SELECT * FROM alternatives")
    fun getAllAlternatives(): LiveData<List<Alternative>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(alternatives: Alternative)

    @Delete
    suspend fun delete(alternative: Alternative)

}
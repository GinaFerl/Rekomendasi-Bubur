package com.ginaf.rekomendasibubur.data.room

import androidx.lifecycle.LiveData

class AlternativeRepository(private val alternativeDao: AlternativeDao) {
    val allAlternatives: LiveData<List<Alternative>> = alternativeDao.getAllAlternatives()

    suspend fun insert(alternative: Alternative) {
        alternativeDao.insertAll(alternative)
    }

    suspend fun delete(alternative: Alternative) {
        alternativeDao.delete(alternative)
    }

}
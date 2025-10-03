package com.ginaf.rekomendasibubur.ui.alternative

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.ginaf.rekomendasibubur.data.room.AlternativeRepository

class AlternativeViewModelFactory(private val alternativeRepository: AlternativeRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AlternativeViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AlternativeViewModel(alternativeRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }

}
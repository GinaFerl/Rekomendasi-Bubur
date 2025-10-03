package com.ginaf.rekomendasibubur.ui.alternative

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ginaf.rekomendasibubur.data.room.Alternative
import com.ginaf.rekomendasibubur.data.room.AlternativeRepository
import kotlinx.coroutines.launch

class AlternativeViewModel(private val alternativeRepository: AlternativeRepository) : ViewModel() {
    val allAlternatives: LiveData<List<Alternative>> = alternativeRepository.allAlternatives

    fun insert(alternative: Alternative) {
        viewModelScope.launch {
            alternativeRepository.insert(alternative)
        }
    }

    fun delete(alternative: Alternative) {
        viewModelScope.launch {
            alternativeRepository.delete(alternative)
        }
    }
}

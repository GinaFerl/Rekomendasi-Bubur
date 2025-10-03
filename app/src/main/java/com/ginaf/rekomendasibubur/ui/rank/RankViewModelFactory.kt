package com.ginaf.rekomendasibubur.ui.rank

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.ginaf.rekomendasibubur.data.room.AlternativeRepository
import com.ginaf.rekomendasibubur.ui.criteria.CriteriaViewModel

@Suppress("UNCHECKED_CAST")
class RankViewModelFactory(repo: AlternativeRepository, criteriaViewModel: CriteriaViewModel) : ViewModelProvider.Factory {
    private val viewModel = RankViewModel(repo, criteriaViewModel)
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(RankViewModel::class.java)) {
            return viewModel as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
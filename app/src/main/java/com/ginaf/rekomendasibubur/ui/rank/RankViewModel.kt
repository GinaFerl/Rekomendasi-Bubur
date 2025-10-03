package com.ginaf.rekomendasibubur.ui.rank

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.map
import com.ginaf.rekomendasibubur.data.room.Alternative
import com.ginaf.rekomendasibubur.data.room.AlternativeRepository
import com.ginaf.rekomendasibubur.ui.criteria.CriteriaViewModel

class RankViewModel(
    alternativeRepository: AlternativeRepository,
    private val criteriaViewModel: CriteriaViewModel
) : ViewModel() {

    fun calculateFinalScore(alternative: Alternative): Double {
        val criteriaList = criteriaViewModel.getCriteriaList()

        return criteriaList.sumOf { criteria ->
            when (criteria.id) {
                "C1" -> alternative.scoreTotalSales * criteria.normalize
                "C2" -> alternative.scorePrice * criteria.normalize
                "C3" -> alternative.scoreFlavor * criteria.normalize
                "C4" -> alternative.scoreSize * criteria.normalize
                else -> 0.0
            }
        }
    }

    val rankedAlternatives: LiveData<List<Pair<String, Double>>> =
        alternativeRepository.allAlternatives.map { alternatives ->
            alternatives.map { alternative ->
                alternative.name to calculateFinalScore(alternative)
            }.sortedByDescending { it.second }
        }
}

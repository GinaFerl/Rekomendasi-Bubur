package com.ginaf.rekomendasibubur.ui.criteria

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.ginaf.rekomendasibubur.data.Criteria

class CriteriaViewModel : ViewModel() {

    private val _criteriaList = MutableLiveData<List<Criteria>>()
    val criteriaList: LiveData<List<Criteria>> get() = _criteriaList

    init {
        // bobot awal (belum normalisasi)
        val rawCriteria = listOf(
            Criteria("C1", "Total Sales", 7, 0.0),
            Criteria("C2", "Price", 6, 0.0),
            Criteria("C3", "Flavor", 8, 0.0),
            Criteria("C4", "Size", 4, 0.0)
        )

        // jumlah total bobot
        val totalWeight = rawCriteria.sumOf { it.weight }

        // normalisasi bobot
        val normalizedCriteria = rawCriteria.map {
            it.copy(normalize = it.weight.toDouble() / totalWeight)
        }

        // simpan ke LiveData
        _criteriaList.value = normalizedCriteria
    }

    /** Akses data criteria sebagai List biasa (synchronous) */
    fun getCriteriaList(): List<Criteria> {
        return _criteriaList.value ?: emptyList()
    }
}

package com.ginaf.rekomendasibubur.ui.criteria

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ginaf.rekomendasibubur.R
import com.ginaf.rekomendasibubur.databinding.FragmentCriteriaBinding

class CriteriaFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_criteria, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val criteriaViewModel = ViewModelProvider(this)[CriteriaViewModel::class.java]

        val criteriaList = criteriaViewModel.criteriaList.value
        if (criteriaList != null) {
            val criteriaAdapter = CriteriaAdapter(criteriaList)
            val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerViewCriteria)
            recyclerView.adapter = criteriaAdapter
            recyclerView.layoutManager = LinearLayoutManager(requireContext())
        }
    }


}
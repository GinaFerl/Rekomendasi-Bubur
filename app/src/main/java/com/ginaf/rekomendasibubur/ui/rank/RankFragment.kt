package com.ginaf.rekomendasibubur.ui.rank

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ginaf.rekomendasibubur.R
import com.ginaf.rekomendasibubur.data.room.AlternativeDatabase
import com.ginaf.rekomendasibubur.data.room.AlternativeRepository
import com.ginaf.rekomendasibubur.ui.criteria.CriteriaViewModel

class RankFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var rankAdapter: RankAdapter

    private val viewModel: RankViewModel by viewModels {
        val dao = AlternativeDatabase.getDatabase(requireContext()).alternativeDao()
        val repository = AlternativeRepository(dao)
        val criteriaViewModel = CriteriaViewModel()
        RankViewModelFactory(repository, criteriaViewModel)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_rank, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        recyclerView = view.findViewById(R.id.rvRankedAlternatives)
        rankAdapter = RankAdapter()
        recyclerView.layoutManager = LinearLayoutManager(requireContext())
        recyclerView.adapter = rankAdapter

        viewModel.rankedAlternatives.observe(viewLifecycleOwner) { rankedList ->
            rankAdapter.submitList(rankedList)
        }
    }
}

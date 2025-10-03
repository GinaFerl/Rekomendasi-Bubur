package com.ginaf.rekomendasibubur.ui.alternative

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ginaf.rekomendasibubur.R
import com.ginaf.rekomendasibubur.data.room.AlternativeDatabase
import com.ginaf.rekomendasibubur.data.room.AlternativeRepository
import com.google.android.material.floatingactionbutton.FloatingActionButton

class AlternativeFragment : Fragment() {
    private lateinit var adapter: AlternativeAdapter

    private val viewModel: AlternativeViewModel by viewModels {
        val dao = AlternativeDatabase.getDatabase(requireContext()).alternativeDao()
        AlternativeViewModelFactory(AlternativeRepository(dao))
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        return inflater.inflate(R.layout.fragment_alternative, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView: RecyclerView = view.findViewById(R.id.rvAlternatives)
        val btnAddAlternative: FloatingActionButton = view.findViewById(R.id.btnAdd)

        adapter = AlternativeAdapter()
        recyclerView.adapter = adapter
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val tvEmptyMessage: TextView = view.findViewById(R.id.tvEmptyMessage)

        viewModel.allAlternatives.observe(viewLifecycleOwner) {
            adapter.submitList(it)
            tvEmptyMessage.visibility = if (it.isEmpty()) View.VISIBLE else View.GONE
        }

        btnAddAlternative.setOnClickListener {
            val intent = Intent(requireContext(), AddAlternativeActivity::class.java)
            startActivity(intent)
        }

        val itemTouchHelper = ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(
            0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ): Boolean {
                return false
            }

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                val position = viewHolder.adapterPosition
                val alternative = adapter.currentList[position]
                viewModel.delete(alternative)
            }
        })

        itemTouchHelper.attachToRecyclerView(recyclerView)

    }

}
package com.ginaf.rekomendasibubur.ui.rank

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.ginaf.rekomendasibubur.R

class RankAdapter: ListAdapter<Pair<String, Double>, RankAdapter.ViewHolder>(DIFF_CALLBACK) {
    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvRank: TextView = itemView.findViewById(R.id.tvRankValue)
        private val tvAlternative: TextView = itemView.findViewById(R.id.tvAlternativeValue)
        private val tvScore: TextView = itemView.findViewById(R.id.tvScoreValue)
        @SuppressLint("SetTextI18n", "DefaultLocale")
        fun bind(item: Pair<String, Double>) {
            tvRank.text = (currentList.indexOf(item) + 1).toString()
            tvAlternative.text = item.first
            tvScore.text = String.format("%.2f", item.second)
        }


    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RankAdapter.ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_rank, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: RankAdapter.ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Pair<String, Double>>() {
            override fun areItemsTheSame(
                oldItem: Pair<String, Double>,
                newItem: Pair<String, Double>
            ): Boolean = oldItem.first == newItem.first

            override fun areContentsTheSame(
                oldItem: Pair<String, Double>,
                newItem: Pair<String, Double>
            ): Boolean = oldItem == newItem
        }
    }
}
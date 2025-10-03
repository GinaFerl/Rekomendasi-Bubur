package com.ginaf.rekomendasibubur.ui.alternative

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.ginaf.rekomendasibubur.R
import com.ginaf.rekomendasibubur.data.room.Alternative

class AlternativeAdapter :
    ListAdapter<Alternative, AlternativeAdapter.ViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_alternative, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = getItem(position)
        holder.bind(item)
    }

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvName: TextView = itemView.findViewById(R.id.tvName)
        private val tvTotalSales: TextView = itemView.findViewById(R.id.tvTotalSales)
        private val tvPrice: TextView = itemView.findViewById(R.id.tvPrice)
        private val tvFlavor: TextView = itemView.findViewById(R.id.tvFlavor)
        private val tvSize: TextView = itemView.findViewById(R.id.tvSize)

        @SuppressLint("SetTextI18n")
        fun bind(item: Alternative) {
            tvName.text = item.name
            tvTotalSales.text = "Total Sales: ${item.scoreTotalSales}"
            tvPrice.text = "Price: ${item.scorePrice}"
            tvFlavor.text = "Flavor: ${item.scoreFlavor}"
            tvSize.text = "Size: ${item.scoreSize}"

        }
    }

    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Alternative>() {
            override fun areItemsTheSame(oldItem: Alternative, newItem: Alternative): Boolean =
                oldItem.id == newItem.id

            override fun areContentsTheSame(oldItem: Alternative, newItem: Alternative): Boolean =
                oldItem == newItem
        }
    }
}

package com.ginaf.rekomendasibubur.ui.criteria

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.ginaf.rekomendasibubur.R
import com.ginaf.rekomendasibubur.data.Criteria

class CriteriaAdapter(private val criteriaList: List<Criteria>) : RecyclerView.Adapter<CriteriaAdapter.CriteriaViewHolder>() {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): CriteriaViewHolder {
        val itemView = LayoutInflater.from(parent.context).inflate(R.layout.item_criteria, parent, false)
        return CriteriaViewHolder(itemView)
    }

    override fun onBindViewHolder(
        holder: CriteriaViewHolder,
        position: Int
    ) {
        val currentItem = criteriaList[position]
        holder.tvID.text = currentItem.id
        holder.tvCriteria.text = currentItem.criteria
        holder.tvWeight.text = currentItem.weight.toString()
        holder.tvNormalize.text = currentItem.normalize.toString()
    }

    override fun getItemCount(): Int {
        return criteriaList.size
    }

    inner class CriteriaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvID: TextView = itemView.findViewById(R.id.tvIDValue)
        val tvCriteria: TextView = itemView.findViewById(R.id.tvCriteriaValue)
        val tvWeight: TextView = itemView.findViewById(R.id.tvWeightValue)
        val tvNormalize: TextView = itemView.findViewById(R.id.tvNormalizeValue)
    }
}
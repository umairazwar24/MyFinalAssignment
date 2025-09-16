package com.example.myfinalassignment

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myfinalassignment.model.DashboardResponse

class EntityAdapter(
    private val entities: List<DashboardResponse>,
    private val onItemClick: (DashboardResponse) -> Unit
) : RecyclerView.Adapter<EntityAdapter.EntityViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EntityViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_entity, parent, false)
        return EntityViewHolder(view)
    }

    override fun onBindViewHolder(holder: EntityViewHolder, position: Int) {
        val entity = entities[position]
        holder.bind(entity, onItemClick)
    }

    override fun getItemCount(): Int = entities.size

    class EntityViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val txtTitle: TextView = itemView.findViewById(R.id.txtTitle)
        private val txtSubtitle: TextView = itemView.findViewById(R.id.txtSubtitle)

        fun bind(entity: DashboardResponse, onItemClick: (DashboardResponse) -> Unit) {
            txtTitle.text = entity.exerciseName
            txtSubtitle.text = "${entity.muscleGroup} • ${entity.difficulty}"

            itemView.setOnClickListener { onItemClick(entity) }
        }
    }
}

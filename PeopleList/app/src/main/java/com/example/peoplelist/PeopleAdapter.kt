package com.example.peoplelist

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PeopleAdapter(
    private val peopleList: List<Person>,
    private val onItemClick: (Int) -> Unit
) : RecyclerView.Adapter<PeopleAdapter.PersonViewHolder>() {

    var selectedPosition: Int = RecyclerView.NO_POSITION

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PersonViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_person, parent, false)
        return PersonViewHolder(view)
    }

    override fun onBindViewHolder(holder: PersonViewHolder, position: Int) {
        val person = peopleList[position]
        val isSelected = position == selectedPosition
        holder.bind(person, isSelected)

        holder.itemView.setOnClickListener {
            val previousSelected = selectedPosition
            selectedPosition = holder.adapterPosition
            if (previousSelected != RecyclerView.NO_POSITION) {
                notifyItemChanged(previousSelected)
            }
            if (selectedPosition != RecyclerView.NO_POSITION) {
                notifyItemChanged(selectedPosition)
                onItemClick(selectedPosition)
            }
        }
    }

    override fun getItemCount(): Int = peopleList.size

    class PersonViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val tvName: TextView = itemView.findViewById(R.id.tvName)

        fun bind(person: Person, isSelected: Boolean) {
            tvName.text = person.fullName
            if (isSelected) {
                itemView.setBackgroundColor(Color.parseColor("#BBDEFB"))
            } else {
                itemView.setBackgroundColor(Color.TRANSPARENT)
            }
        }
    }
}

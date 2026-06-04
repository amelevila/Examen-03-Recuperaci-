package com.adria.examen03recuperacio

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class ComentarisAdapter() : RecyclerView.Adapter<ComentariViewHolder>() {
    private var comentaris = listOf<Comentari>()
    override fun getItemCount() = comentaris.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ComentariViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_comentari, parent, false)
        return ComentariViewHolder(view)
    }

    override fun onBindViewHolder(holder: ComentariViewHolder, position: Int) {
        holder.bind(comentaris[position])
    }

    fun setComentaris(nous: List<Comentari>) {
        comentaris = nous
        notifyDataSetChanged()
    }
}
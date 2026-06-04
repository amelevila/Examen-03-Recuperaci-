package com.adria.examen03recuperacio

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ComentariViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val tvTextComentari = itemView.findViewById<TextView>(R.id.tvTextComentari)
    val tvDataComentari = itemView.findViewById<TextView>(R.id.tvDataComentari)
    fun bind(comentari: Comentari) {
        tvTextComentari.text = comentari.text
        tvDataComentari.text = comentari.data_creacio.substring(0, 10)
    }
}
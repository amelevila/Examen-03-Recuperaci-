package com.adria.examen03recuperacio

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class IncidenciesAdapter(private val onClickIncidencia: (Incidencia) -> Unit) : RecyclerView.Adapter<IncidenciaViewHolder>() {
    private var incidencies = listOf<Incidencia>()
    override fun getItemCount() = incidencies.size

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IncidenciaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_incidencia, parent, false)
        return IncidenciaViewHolder(view)
    }

    override fun onBindViewHolder(holder: IncidenciaViewHolder, position: Int) {
        holder.bind(incidencies[position])
        holder.itemView.setOnClickListener { onClickIncidencia(incidencies[position]) }
    }

    fun setIncidencies(noves: List<Incidencia>) {
        incidencies = noves
        notifyDataSetChanged()
    }
}
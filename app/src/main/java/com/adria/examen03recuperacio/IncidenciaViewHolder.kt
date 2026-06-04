package com.adria.examen03recuperacio

import android.graphics.Color
import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class IncidenciaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    val tvTitol = itemView.findViewById<TextView>(R.id.tvTitol)
    val tvAula = itemView.findViewById<TextView>(R.id.tvAula)
    val tvEstat = itemView.findViewById<TextView>(R.id.tvEstat)
    val tvData = itemView.findViewById<TextView>(R.id.tvData)
    fun bind(incidencia: Incidencia) {
        tvTitol.text = incidencia.titol
        tvAula.text = incidencia.aula
        tvEstat.text = incidencia.estat
        tvData.text = incidencia.data_creacio.substring(0, 10)

        if (incidencia.estat == "oberta") {
            tvEstat.setBackgroundColor(Color.parseColor("#FF9800"))
        } else {
            tvEstat.setBackgroundColor(Color.parseColor("#4CAF50"))
        }
    }
}
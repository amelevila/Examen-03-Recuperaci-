package com.adria.examen03recuperacio

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class IncidenciaDetailActivity : AppCompatActivity() {
    private lateinit var viewModel: IncidenciaDetailViewModel
    private val adapter = ComentarisAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_incidencia_detail)

        setSupportActionBar(findViewById(R.id.toolbar))
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val incidenciaId = intent.getIntExtra("incidencia_id", -1)

        viewModel = ViewModelProvider(this)[IncidenciaDetailViewModel::class.java]
        carregaIncidencia(incidenciaId)
        carregaComentaris(incidenciaId)
        setupPublicarComentari(incidenciaId)
    }

    private fun carregaIncidencia(incidenciaId: Int) {
        viewModel.getIncidencia(incidenciaId)
        viewModel.incidencia.observe(this) { incidencia ->
            val tvTitol = findViewById<TextView>(R.id.tvTitol)
            val tvDescripcio = findViewById<TextView>(R.id.tvDescripcio)
            val tvAula = findViewById<TextView>(R.id.tvAula)
            val tvEstat = findViewById<TextView>(R.id.tvEstat)
            val tvData = findViewById<TextView>(R.id.tvData)

            tvTitol.text = incidencia.titol
            tvDescripcio.text = incidencia.descripcio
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

    private fun carregaComentaris(incidenciaId: Int) {
        viewModel.getComentaris(incidenciaId)
        viewModel.comentaris.observe(this) { comentaris ->
            adapter.setComentaris(comentaris)
            val recyclerView = findViewById<RecyclerView>(R.id.recyclerViewComentaris)
            recyclerView.layoutManager = LinearLayoutManager(this)
            recyclerView.adapter = adapter
        }
    }

    private fun setupPublicarComentari(incidenciaId: Int) {
        findViewById<Button>(R.id.btnAfegirComentari).setOnClickListener {
            val textComentari = findViewById<EditText>(R.id.etComentari).text.toString()
            viewModel.postComentari(incidenciaId, textComentari)
        }
    }
}
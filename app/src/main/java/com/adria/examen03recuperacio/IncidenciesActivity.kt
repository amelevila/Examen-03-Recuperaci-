package com.adria.examen03recuperacio

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class IncidenciesActivity : AppCompatActivity() {
    private lateinit var viewModel: IncidenciaViewModel
    private lateinit var adapter: IncidenciesAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_incidencies)

        setSupportActionBar(findViewById(R.id.toolbar))


        viewModel = ViewModelProvider(this)[IncidenciaViewModel::class.java]
        viewModel.getIncidencies()
        viewModel.incidencies.observe(this) { incidencies ->
            setupAdapter()
            adapter.setIncidencies(incidencies)
            val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
            recyclerView.layoutManager = LinearLayoutManager(this)
            recyclerView.adapter = adapter
        }

    }

    private fun setupAdapter() {
        adapter = IncidenciesAdapter({ incidencia ->
            val intent = Intent(this, IncidenciaDetailActivity::class.java)
            intent.putExtra("incidencia_id", incidencia.id)
            startActivity(intent)
        })
    }

}
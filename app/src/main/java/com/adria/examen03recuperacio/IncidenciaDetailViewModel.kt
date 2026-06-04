package com.adria.examen03recuperacio

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class IncidenciaDetailViewModel: ViewModel() {
    private val _incidencia = MutableLiveData<Incidencia>()
    val incidencia: LiveData<Incidencia> = _incidencia

    private val _comentaris = MutableLiveData<List<Comentari>>()
    val comentaris: LiveData<List<Comentari>> = _comentaris

    fun getIncidencia(incidenciaId: Int) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.getIncidenciaById(incidenciaId)

                if (response.isSuccessful) {
                    val incidencia = response.body()
                    _incidencia.value = incidencia
                } else {
                    Log.e("API", "Error HTTP: ${response.code()}")
                }
            } catch (e: Exception) {
                Log.e("API", "Error de connexió")
            }
        }
    }

    fun getComentaris(incidenciaId: Int) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.llistaComentaris(incidenciaId)

                if (response.isSuccessful) {
                    val comentaris = response.body() ?: emptyList()
                    _comentaris.value = comentaris
                } else {
                    Log.e("API", "Error HTTP: ${response.code()}")
                }
            } catch (e: Exception) {
                Log.e("API", "Error de connexió")
            }
        }
    }

    fun postComentari(id_incidencia: Int, textComentari: String) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.postComentari(id_incidencia, ComentariRequest(textComentari))

                if (response.isSuccessful) {
                    getComentaris(id_incidencia)
                } else {
                    Log.e("API", "Error HTTP: ${response.code()}")
                }
            } catch (e: Exception) {
                Log.e("API", "Error de connexió")
            }
        }
    }
}
package com.adria.examen03recuperacio

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class IncidenciaViewModel : ViewModel() {
    private val _incidencies = MutableLiveData<List<Incidencia>>()
    val incidencies: LiveData<List<Incidencia>> = _incidencies

    fun getIncidencies() {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.api.llistaIncidencies()

                if (response.isSuccessful) {
                    val incidencies = response.body() ?: emptyList()
                    _incidencies.value = incidencies
                } else {
                    Log.e("API", "Error HTTP: ${response.code()}")
                }
            } catch (e: Exception) {
                Log.e("API", "Error de connexió")
            }
        }
    }
}
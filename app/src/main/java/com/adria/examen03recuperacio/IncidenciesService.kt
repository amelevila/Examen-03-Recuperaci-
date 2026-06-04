package com.adria.examen03recuperacio

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface IncidenciesService {
    @GET("incidencies/")
    suspend fun llistaIncidencies(): Response<List<Incidencia>>

    @GET("incidencies/{id}/comentaris")
    suspend fun llistaComentaris(@Path("id") id: Int): Response<List<Comentari>>
}
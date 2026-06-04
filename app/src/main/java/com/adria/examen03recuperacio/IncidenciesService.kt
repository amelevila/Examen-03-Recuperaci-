package com.adria.examen03recuperacio

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface IncidenciesService {
    @GET("incidencies/")
    suspend fun llistaIncidencies(): Response<List<Incidencia>>

    @GET("incidencies/{id}/comentaris")
    suspend fun llistaComentaris(@Path("id") id: Int): Response<List<Comentari>>

    @GET("incidencies/{id}")
    suspend fun getIncidenciaById(@Path("id") id: Int): Response<Incidencia>

    @POST("incidencies/{id}/comentaris")
    suspend fun postComentari(@Path("id") id: Int, @Body request: ComentariRequest): Response<Comentari>
}
package com.example.api_practica.data.remote

import com.example.api_practica.model.PersonajesRespuesta
import retrofit2.http.GET
import retrofit2.http.Query

interface RickMortyApiService {
    @GET("character")
    suspend fun buscarPersonajes(
        @Query("name") nombre: String?,
        @Query("page") pagina: Int = 1
    ): PersonajesRespuesta
}

package com.example.api_practica.data

import com.example.api_practica.data.remote.RickMortyApiService
import com.example.api_practica.data.remote.RetrofitClient
import com.example.api_practica.model.PersonajesRespuesta
import com.example.api_practica.util.Resultado
import com.example.api_practica.util.llamarApi

interface RickMortyRepository {
    suspend fun buscarPersonajes(nombre: String, pagina: Int): Resultado<PersonajesRespuesta>
}

class RickMortyRepositoryRemoto(
    private val api: RickMortyApiService = RetrofitClient.rickMortyApi
) : RickMortyRepository {
    override suspend fun buscarPersonajes(nombre: String, pagina: Int): Resultado<PersonajesRespuesta> =
        llamarApi { api.buscarPersonajes(nombre.trim().ifBlank { null }, pagina) }
}

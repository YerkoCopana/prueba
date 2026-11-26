/*
package com.example.api_practica.data

import com.example.api_practica.data.remote.RetrofitClient
import com.example.api_practica.data.remote.NuevaApiService
import com.example.api_practica.model.Carta
import com.example.api_practica.util.Resultado
import com.example.api_practica.util.llamarApi

/** Contrato para obtener cartas de tarot. */
interface TarotRepository {
    suspend fun obtenerCartas(cantidad: Int): Resultado<List<Carta>>
}

/** Implementación que consulta tarotapi.dev. */
class TarotRepositoryRemoto(
    private val api: NuevaApiService = RetrofitClient.tarotApi
) : TarotRepository {
    override suspend fun obtenerCartas(cantidad: Int): Resultado<List<Carta>> =
        llamarApi { api.obtenerCartasAlAzar(cantidad).cartas ?: emptyList() }
}
*/

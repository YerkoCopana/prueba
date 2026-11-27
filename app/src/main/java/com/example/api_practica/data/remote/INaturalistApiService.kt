package com.example.api_practica.data.remote

import com.example.api_practica.model.TaxonesRespuesta
import retrofit2.http.GET
import retrofit2.http.Query

interface INaturalistApiService {
    @GET("character")
    suspend fun buscarTaxones(
        @Query("name") consulta: String?
    ): TaxonesRespuesta
}

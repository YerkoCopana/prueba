package com.example.api_practica.model

import com.google.gson.annotations.SerializedName

data class Taxon(
    @SerializedName("id") val id: Int?,
    @SerializedName("name") val nombre: String?,
    @SerializedName("species") val especie: String?,
    @SerializedName("status") val estado: String?,
    @SerializedName("gender") val genero: String?,
    @SerializedName("image") val imagen: String?
) {
    fun nombreTexto(): String = nombre ?: "Sin dato"
    fun especieTexto(): String = especie ?: "Sin dato"
    fun estadoTexto(): String = when (estado) {
        "Alive" -> "Vivo"
        "Dead" -> "Fallecido"
        "unknown" -> "Desconocido"
        else -> estado ?: "Sin dato"
    }
    fun generoTexto(): String = genero ?: "Sin dato"
    val foto: Foto?
        get() = imagen?.let { Foto(it) }
}

data class Foto(val urlMediana: String?)

data class TaxonesRespuesta(
    @SerializedName("results") val taxones: List<Taxon>?
)

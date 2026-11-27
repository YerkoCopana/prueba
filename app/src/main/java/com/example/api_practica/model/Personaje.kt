package com.example.api_practica.model

import com.google.gson.annotations.SerializedName

data class Personaje(
    @SerializedName("id") val id: Int?,
    @SerializedName("name") val nombre: String?,
    @SerializedName("status") val estado: String?,
    @SerializedName("species") val especie: String?,
    @SerializedName("gender") val genero: String?,
    @SerializedName("image") val imagen: String?
) {
    fun nombreTexto(): String = nombre ?: "Sin dato"
    fun estadoTexto(): String = when (estado) {
        "Alive" -> "Vivo"
        "Dead" -> "Fallecido"
        else -> "Desconocido"
    }
}

data class PersonajesRespuesta(
    @SerializedName("results") val personajes: List<Personaje>?,
    @SerializedName("info") val info: InfoPersonajes?
)

data class InfoPersonajes(
    @SerializedName("pages") val paginas: Int?
)

/*
package com.example.api_practica.model

import com.google.gson.annotations.SerializedName

/** Una carta de tarot devuelta por tarotapi.dev. */
data class Carta(
    @SerializedName("name") val nombre: String?,
    @SerializedName("meaning_up") val significado: String?,
    @SerializedName("meaning_rev") val significadoInvertido: String?
) {
    fun nombreTexto(): String = nombre ?: "Sin dato"
    fun significadoTexto(): String = significado ?: "Sin dato"
    fun significadoInvertidoTexto(): String = significadoInvertido ?: "Sin dato"
}

/** La lista de cartas viene dentro de "cards". */
data class CartasRespuesta(
    @SerializedName("cards") val cartas: List<Carta>?
)
*/

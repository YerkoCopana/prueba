/*
package com.example.api_practica.ui.NuevaApi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.api_practica.model.Carta
import com.example.api_practica.ui.components.EncabezadoPantalla
import com.example.api_practica.ui.components.MensajeError
import com.example.api_practica.ui.theme.AcentoTarot

/** Pantalla que saca cartas de tarot al azar. */
@Composable
fun TarotScreen(onVolver: () -> Unit, viewModel: TarotViewModel = viewModel()) {
    val estado by viewModel.estado.collectAsState()

    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        EncabezadoPantalla(
            titulo = "Tarot",
            subtitulo = "tarotapi.dev · cartas al azar",
            etiqueta = "TAROT",
            colorEtiqueta = AcentoTarot,
            onVolver = onVolver
        )
        Button(
            onClick = { viewModel.sacarCartas() },
            modifier = Modifier.padding(16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = AcentoTarot)
        ) { Text("Sacar 3 cartas") }

        when {
            estado.cargando -> CircularProgressIndicator(Modifier.padding(16.dp), color = AcentoTarot)
            estado.error != null -> MensajeError(
                mensaje = estado.error ?: "",
                colorBoton = AcentoTarot,
                onReintentar = { viewModel.sacarCartas() }
            )
            else -> LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(estado.cartas) { carta -> TarjetaCarta(carta) }
            }
        }
    }
}

/** Tarjeta con el nombre y los significados de una carta. */
@Composable
private fun TarjetaCarta(carta: Carta) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(carta.nombreTexto(), fontWeight = FontWeight.Bold)
            Text("Al derecho: ${carta.significadoTexto()}")
            Text("Invertida: ${carta.significadoInvertidoTexto()}")
        }
    }
}
*/

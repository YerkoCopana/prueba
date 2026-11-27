package com.example.api_practica.ui.taxones

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.api_practica.model.Taxon
import com.example.api_practica.ui.components.EncabezadoPantalla
import com.example.api_practica.ui.components.MensajeError
import com.example.api_practica.ui.theme.APIPracticaTheme
import com.example.api_practica.ui.theme.AcentoINaturalist
import com.example.api_practica.ui.theme.FondoINaturalist
import com.example.api_practica.ui.theme.TextoSecundario

@Composable
fun TaxonesScreen(
    onVolver: () -> Unit,
    viewModel: TaxonViewModel = viewModel()
) {
    val estado by viewModel.estado.collectAsState()
    val error = estado.error

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {

        EncabezadoPantalla(
            titulo = "Rick and Morty",
            subtitulo = "Personajes · nombre y fotografía",
            etiqueta = "API",
            colorEtiqueta = AcentoINaturalist,
            onVolver = onVolver
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            OutlinedTextField(
                value = estado.consulta,
                onValueChange = {
                    viewModel.actualizarConsulta(it)
                },
                label = {
                    Text("Nombre del personaje")
                },
                placeholder = {
                    Text("Ejemplo: Rick")
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth()
            )

            Button(
                onClick = {
                    viewModel.buscar()
                },
                enabled = !estado.cargando,
                colors = ButtonDefaults.buttonColors(
                    containerColor = AcentoINaturalist
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
            ) {
                Text("Buscar personajes")
            }
        }

        when {

            estado.cargando -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = AcentoINaturalist
                    )
                }
            }

            error != null -> {
                MensajeError(
                    mensaje = error,
                    colorBoton = AcentoINaturalist,
                    onReintentar = {
                        viewModel.buscar()
                    }
                )
            }

            estado.lista.isNotEmpty() -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement =
                        Arrangement.spacedBy(12.dp)
                ) {

                    items(estado.lista) { taxon ->
                        TarjetaTaxon(taxon)
                    }
                }
            }

            else -> {
                Text(
                    text = "No hay personajes para mostrar. Busca por nombre o deja el campo vacío.",
                    modifier = Modifier.padding(24.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextoSecundario
                )
            }
        }
    }
}

@Composable
private fun TarjetaTaxon(taxon: Taxon) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = FondoINaturalist
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            if (!taxon.foto?.urlMediana.isNullOrBlank()) {

                AsyncImage(
                    model = taxon.foto?.urlMediana,
                    contentDescription =
                        taxon.nombreTexto(),
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp)
                        .clip(RoundedCornerShape(14.dp))
                )


            } else {
                Text(
                    text = "Fotografía no disponible",
                    color = TextoSecundario
                )
            }

            Text(
                text = taxon.nombreTexto(),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = AcentoINaturalist
            )

            Text("Especie: " + taxon.especieTexto())

            HorizontalDivider()

            Text(
                text = "Estado: ${taxon.estadoTexto()}"
            )

            Text(
                text = "Género: ${taxon.generoTexto()}"
            )

            Text(
                text = "ID: ${taxon.id ?: "Sin dato"}",
                color = TextoSecundario
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TaxonesScreenPreview() {
    APIPracticaTheme {
        TaxonesScreen(onVolver = {})
    }
}

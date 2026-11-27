package com.example.api_practica.ui.rickmorty

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.AsyncImage
import com.example.api_practica.model.Personaje
import com.example.api_practica.ui.components.EncabezadoPantalla
import com.example.api_practica.ui.components.MensajeError
import com.example.api_practica.ui.theme.AcentoRickMorty
import com.example.api_practica.ui.theme.TextoSecundario

@Composable
fun RickMortyScreen(onVolver: () -> Unit, viewModel: RickMortyViewModel = viewModel()) {
    val estado by viewModel.estado.collectAsState()
    Column(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).navigationBarsPadding()) {
        EncabezadoPantalla(
            titulo = "Rick and Morty",
            subtitulo = "Personajes · nombre, especie e imagen",
            etiqueta = "API",
            colorEtiqueta = AcentoRickMorty,
            onVolver = onVolver
        )
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedTextField(
                value = estado.consulta,
                onValueChange = viewModel::actualizarConsulta,
                label = { Text("Nombre del personaje") },
                placeholder = { Text("Ejemplo: Rick") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = viewModel::buscar,
                enabled = !estado.cargando,
                colors = ButtonDefaults.buttonColors(containerColor = AcentoRickMorty),
                modifier = Modifier.fillMaxWidth()
            ) { Text("Buscar personajes") }
        }
        when {
            estado.cargando -> Box(Modifier.weight(1f).fillMaxWidth(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(color = AcentoRickMorty)
            }
            estado.error != null -> MensajeError(
                mensaje = estado.error.orEmpty(),
                colorBoton = AcentoRickMorty,
                onReintentar = viewModel::reintentar
            )
            estado.personajes.isEmpty() -> Text("No se encontraron personajes.", Modifier.padding(16.dp))
            else -> {
                LazyColumn(
                    modifier = Modifier.weight(1f).fillMaxWidth(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(estado.personajes) { personaje -> TarjetaPersonaje(personaje) }
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = viewModel::anterior, enabled = estado.pagina > 1) { Text("Anterior") }
                    Text("Página " + estado.pagina + " / " + estado.paginas)
                    TextButton(onClick = viewModel::siguiente, enabled = estado.pagina < estado.paginas) { Text("Siguiente") }
                }
            }
        }
    }
}

@Composable
private fun TarjetaPersonaje(personaje: Personaje) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = personaje.imagen,
                contentDescription = personaje.nombreTexto(),
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(104.dp).clip(RoundedCornerShape(12.dp))
            )
            Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(personaje.nombreTexto(), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = AcentoRickMorty)
                Text("Especie: " + (personaje.especie ?: "Sin dato"))
                Text("Estado: " + personaje.estadoTexto())
                Text("Género: " + (personaje.genero ?: "Sin dato"), color = TextoSecundario)
            }
        }
    }
}

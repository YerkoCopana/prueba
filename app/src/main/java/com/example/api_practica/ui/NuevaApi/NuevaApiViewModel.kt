/*
package com.example.api_practica.ui.NuevaApi

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.api_practica.data.TarotRepository
import com.example.api_practica.data.TarotRepositoryRemoto
import com.example.api_practica.model.Carta
import com.example.api_practica.util.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/** Estado de la pantalla de tarot. */
data class TarotUiState(
    val cartas: List<Carta> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null
)

/** Pide cartas al azar al repositorio y expone el estado a la vista. */
class TarotViewModel(
    private val repositorio: TarotRepository = TarotRepositoryRemoto()
) : ViewModel() {

    private val _estado = MutableStateFlow(TarotUiState())
    val estado: StateFlow<TarotUiState> = _estado.asStateFlow()

    /** Saca 3 cartas al azar. */
    fun sacarCartas() {
        _estado.value = TarotUiState(cargando = true)
        viewModelScope.launch {
            _estado.value = when (val r = repositorio.obtenerCartas(CANTIDAD)) {
                is Resultado.Exito -> TarotUiState(cartas = r.datos)
                is Resultado.Error -> TarotUiState(error = r.mensaje)
            }
        }
    }

    private companion object {
        const val CANTIDAD = 3
    }
}
*/

package com.example.api_practica.ui.rickmorty

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.api_practica.data.RickMortyRepository
import com.example.api_practica.data.RickMortyRepositoryRemoto
import com.example.api_practica.model.Personaje
import com.example.api_practica.util.Resultado
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RickMortyUiState(
    val consulta: String = "",
    val personajes: List<Personaje> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null,
    val pagina: Int = 1,
    val paginas: Int = 1
)

class RickMortyViewModel(
    private val repositorio: RickMortyRepository = RickMortyRepositoryRemoto()
) : ViewModel() {
    private val _estado = MutableStateFlow(RickMortyUiState())
    val estado = _estado.asStateFlow()
    private var consultaActiva = ""
    private var paginaSolicitada = 1

    init { buscar() }

    fun actualizarConsulta(texto: String) {
        _estado.update { it.copy(consulta = texto) }
    }

    fun buscar() {
        if (_estado.value.cargando) return
        consultaActiva = _estado.value.consulta.trim()
        cargar(1)
    }

    fun anterior() {
        if (!_estado.value.cargando && _estado.value.pagina > 1) cargar(_estado.value.pagina - 1)
    }

    fun siguiente() {
        if (!_estado.value.cargando && _estado.value.pagina < _estado.value.paginas) cargar(_estado.value.pagina + 1)
    }

    fun reintentar() = cargar(paginaSolicitada)

    private fun cargar(pagina: Int) {
        if (_estado.value.cargando) return
        paginaSolicitada = pagina
        _estado.update { it.copy(cargando = true, error = null, personajes = emptyList()) }
        viewModelScope.launch {
            when (val resultado = repositorio.buscarPersonajes(consultaActiva, pagina)) {
                is Resultado.Exito -> _estado.update {
                    it.copy(
                        personajes = resultado.datos.personajes.orEmpty(),
                        cargando = false,
                        pagina = pagina,
                        paginas = resultado.datos.info?.paginas?.coerceAtLeast(1) ?: 1
                    )
                }
                is Resultado.Error -> _estado.update {
                    it.copy(cargando = false, error = resultado.mensaje)
                }
            }
        }
    }
}

package com.example.guiapersonal.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.guiapersonal.data.repository.CountryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// Como todos los parámetros tienen valor por defecto, Kotlin genera un constructor
// vacío y `viewModel()` en Compose puede crearlo sin Factory.
class CountryViewModel(
    private val repository: CountryRepository = CountryRepository()
) : ViewModel() {

    // Privado y mutable: solo el ViewModel cambia el estado.
    private val _uiState = MutableStateFlow<CountryUiState>(CountryUiState.Idle)

    // Público y de solo lectura: la View solo lo observa.
    val uiState: StateFlow<CountryUiState> = _uiState.asStateFlow()

    // La View llama a esto (por ejemplo, al tocar "Buscar").
    fun search(name: String) {
        val query = name.trim()
        if (query.isEmpty()) return

        _uiState.value = CountryUiState.Loading

        // viewModelScope cancela la petición si el ViewModel se destruye.
        viewModelScope.launch {
            _uiState.value = repository.getCountryWithWeather(query).fold(
                onSuccess = { CountryUiState.Success(it) },
                onFailure = { CountryUiState.Error(it.message ?: "Error desconocido") }
            )
        }
    }
}

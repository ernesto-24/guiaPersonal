package com.example.guiapersonal.ui

import com.example.guiapersonal.data.model.CountryWithWeather

// Estado de la pantalla: siempre es exactamente uno de estos casos.
sealed interface CountryUiState {
    // Pantalla recién abierta, todavía no se buscó nada.
    data object Idle : CountryUiState

    // Petición en curso.
    data object Loading : CountryUiState

    // Llegaron los datos del país y su clima.
    data class Success(val data: CountryWithWeather) : CountryUiState

    // Algo falló (sin red, país no encontrado, etc.).
    data class Error(val message: String) : CountryUiState
}

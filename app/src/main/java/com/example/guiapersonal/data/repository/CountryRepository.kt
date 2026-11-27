package com.example.guiapersonal.data.repository

import com.example.guiapersonal.data.mapper.toModel
import com.example.guiapersonal.data.model.CountryWithWeather
import com.example.guiapersonal.data.remote.RetrofitClient
import com.example.guiapersonal.data.remote.api.CountriesApi
import com.example.guiapersonal.data.remote.api.WeatherApi

// Único punto de acceso a los datos para el ViewModel.
class CountryRepository(
    private val countriesApi: CountriesApi = RetrofitClient.countriesApi,
    private val weatherApi: WeatherApi = RetrofitClient.weatherApi
) {

    // 1) busca el país  2) con sus coordenadas pide el clima  3) devuelve todo junto.
    // runCatching convierte cualquier excepción (sin red, 404, etc.) en Result.failure.
    suspend fun getCountryWithWeather(name: String): Result<CountryWithWeather> = runCatching {
        val country = countriesApi.searchPlaces(name)
            .results.orEmpty()
            .firstNotNullOfOrNull { it.toModel() }
            ?: throw NoSuchElementException("No se encontró el país \"$name\"")

        val weather = weatherApi.getCurrentWeather(latitude = country.lat, longitude = country.lng)
            .toModel()
            ?: throw IllegalStateException("La respuesta del clima vino incompleta")

        CountryWithWeather(country, weather)
    }
}

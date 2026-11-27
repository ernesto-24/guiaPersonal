package com.example.guiapersonal.data.remote.dto

import com.google.gson.annotations.SerializedName

// Respuesta del buscador de lugares de Open-Meteo: un OBJETO con una lista "results"
// (puede faltar si no hay coincidencias).
data class GeocodingResponseDto(
    @SerializedName("results") val results: List<PlaceDto>?
)

// Cada resultado puede ser un país, una ciudad, una región, etc.
data class PlaceDto(
    @SerializedName("name") val name: String?,
    @SerializedName("latitude") val latitude: Double?,
    @SerializedName("longitude") val longitude: Double?,
    @SerializedName("feature_code") val featureCode: String?,
    @SerializedName("country_code") val countryCode: String?,
    @SerializedName("population") val population: Long?
)

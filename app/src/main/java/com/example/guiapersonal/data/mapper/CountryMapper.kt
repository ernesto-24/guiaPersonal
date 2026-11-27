package com.example.guiapersonal.data.mapper

import com.example.guiapersonal.data.model.Country
import com.example.guiapersonal.data.remote.dto.CountryDto

// Devuelve null si faltan datos esenciales (nombre o coordenadas de la capital),
// porque sin coordenadas no podemos pedir el clima.
fun CountryDto.toModel(): Country? {
    val countryName = name?.common ?: return null
    val lat = capitalInfo?.latlng?.getOrNull(0) ?: return null
    val lng = capitalInfo?.latlng?.getOrNull(1) ?: return null

    return Country(
        name = countryName,
        capital = capital?.firstOrNull() ?: "Sin capital",
        population = population ?: 0L,
        flagUrl = flags?.png ?: "",
        lat = lat,
        lng = lng
    )
}

package com.example.guiapersonal.data.mapper

import com.example.guiapersonal.data.model.Country
import com.example.guiapersonal.data.remote.dto.PlaceDto

// Códigos de GeoNames que significan "país o territorio" (PCLI = país independiente).
private fun String.isCountryCode() = startsWith("PCL") || this == "TERR"

// Devuelve null si el lugar no es un país o le faltan datos esenciales.
fun PlaceDto.toModel(): Country? {
    if (featureCode?.isCountryCode() != true) return null
    val countryName = name ?: return null
    val lat = latitude ?: return null
    val lng = longitude ?: return null

    return Country(
        name = countryName,
        population = population ?: 0L,
        // La bandera sale de flagcdn usando el código ISO del país ("PE" -> pe.png).
        flagUrl = countryCode?.let { "https://flagcdn.com/w320/${it.lowercase()}.png" } ?: "",
        lat = lat,
        lng = lng
    )
}

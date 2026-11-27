package com.example.guiapersonal.data.mapper

import com.example.guiapersonal.data.model.Weather
import com.example.guiapersonal.data.remote.dto.WeatherResponseDto

// Devuelve null si la respuesta no trae los datos actuales.
fun WeatherResponseDto.toModel(): Weather? {
    val temperature = current?.temperature ?: return null
    val windSpeed = current.windSpeed ?: return null

    return Weather(
        temperature = temperature,
        windSpeed = windSpeed
    )
}

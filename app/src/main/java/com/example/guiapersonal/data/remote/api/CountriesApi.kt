package com.example.guiapersonal.data.remote.api

import com.example.guiapersonal.data.remote.dto.GeocodingResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface CountriesApi {

    // Busca lugares por nombre (en español: "Alemania", "Japón"...).
    // Devuelve ciudades y países mezclados; el mapper se queda solo con países.
    @GET("search")
    suspend fun searchPlaces(
        @Query("name") name: String,
        @Query("count") count: Int = 20,
        @Query("language") language: String = "es"
    ): GeocodingResponseDto
}

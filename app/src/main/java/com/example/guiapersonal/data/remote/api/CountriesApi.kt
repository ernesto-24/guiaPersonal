package com.example.guiapersonal.data.remote.api

import com.example.guiapersonal.data.remote.dto.CountryDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface CountriesApi {

    @GET("name/{name}")
    suspend fun getCountryByName(
        @Path("name") name: String,
        @Query("fields") fields: String = "name,capital,population,flags,capitalInfo"
    ): List<CountryDto>
}

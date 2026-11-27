package com.example.guiapersonal.data.remote

import com.example.guiapersonal.data.remote.api.CountriesApi
import com.example.guiapersonal.data.remote.api.WeatherApi
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val COUNTRIES_BASE_URL = "https://geocoding-api.open-meteo.com/v1/"
    private const val WEATHER_BASE_URL = "https://api.open-meteo.com/v1/"

    // Un solo cliente HTTP compartido por los dos Retrofit.
    // Muestra cada peticion en Logcat (filtrar por "OkHttp").
    private val clienteHttp: OkHttpClient by lazy {
        OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BASIC })
            .build()
    }

    private val countriesRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(COUNTRIES_BASE_URL)
            .client(clienteHttp)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private val weatherRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(WEATHER_BASE_URL)
            .client(clienteHttp)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val countriesApi: CountriesApi by lazy {
        countriesRetrofit.create(CountriesApi::class.java)
    }

    val weatherApi: WeatherApi by lazy {
        weatherRetrofit.create(WeatherApi::class.java)
    }
}

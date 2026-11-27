package com.example.guiapersonal.data.remote.dto

import com.google.gson.annotations.SerializedName

data class CountryDto(
    @SerializedName("name") val name: NameDto?,
    @SerializedName("capital") val capital: List<String>?,
    @SerializedName("population") val population: Long?,
    @SerializedName("flags") val flags: FlagsDto?,
    @SerializedName("capitalInfo") val capitalInfo: CapitalInfoDto?
)

data class NameDto(
    @SerializedName("common") val common: String?
)

data class FlagsDto(
    @SerializedName("png") val png: String?
)

data class CapitalInfoDto(
    @SerializedName("latlng") val latlng: List<Double>?
)

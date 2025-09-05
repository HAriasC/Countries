package com.code.countries.framework.data.source.remote.dto

import com.google.gson.annotations.SerializedName

data class CountryDto(
    @SerializedName("name") val name: NameDto?,
    @SerializedName("capital") val capital: List<String>?,
    @SerializedName("flags") val flags: FlagsDto,
    @SerializedName("coatOfArms") val coatOfArms: CoatOfArmsDto?,
    @SerializedName("population") val population: Int?,
    @SerializedName("region") val region: String?,
    @SerializedName("languages") val languages: Map<String, String>?,
    @SerializedName("subregion") val subregion: String?,
    @SerializedName("car") val car: CarDto?,
    @SerializedName("currencies") val currencies: Map<String, CurrencyDto>?,
    @SerializedName("area") val area: Double?,
    @SerializedName("timezones") val timezones: List<String>?
)
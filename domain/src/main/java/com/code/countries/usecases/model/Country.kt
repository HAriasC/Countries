package com.code.countries.usecases.model

data class Country(
    val commonName: String,
    val officialName: String,
    val flagUrlPng: String,
    val coatOfArms: String?,
    val population: Int?,
    val region: String?,
    val languages: List<String>,
    val subregion: String?,
    val car: String?,
    val capital: String?,
    val currencies: List<Currency>,
    val area: Double?,
    val timezones: List<String>,
    val isFavorite: Boolean
)
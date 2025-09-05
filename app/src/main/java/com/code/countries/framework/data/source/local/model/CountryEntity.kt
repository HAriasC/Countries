package com.code.countries.framework.data.source.local.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.code.countries.usecases.model.Currency

@Entity(tableName = "countries")
data class CountryEntity(
    @PrimaryKey
    val officialName: String,
    val commonName: String,
    val flagUrlPng: String,
    val coatOfArms: String?,
    val population: Long?,
    val region: String?,
    val languages: List<String>,
    val subregion: String?,
    val car: String?,
    val capital: String?,
    val currencies: List<Currency>,
    val area: Double?,
    val timezones: List<String>,
    val isFavorite: Boolean = false
)
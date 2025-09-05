package com.code.countries.data.source.local

import com.code.countries.usecases.model.Country
import kotlinx.coroutines.flow.Flow

interface CountryLocalDataSource {
    fun getAllCountries(): Flow<List<Country>>
    suspend fun getCountriesSimple(): List<Country>
    suspend fun insertCountries(countries: List<Country>)
    suspend fun toggleFavorite(officialName: String)
    fun getCountryByName(name: String): Flow<Country?>
    suspend fun updateCountry(country: Country)
    fun getFavoriteCountries(): Flow<List<Country>>
}
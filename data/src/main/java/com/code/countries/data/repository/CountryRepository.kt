package com.code.countries.data.repository

import com.code.countries.usecases.model.Country
import kotlinx.coroutines.flow.Flow

interface CountryRepository {
    fun getAllCountries(): Flow<List<Country>>
    fun getCountryByName(name: String): Flow<Country?>
    suspend fun searchCountries(name: String): Result<List<Country>>
    suspend fun fetchAndCacheCountryDetails(name: String): Result<Unit>
    suspend fun toggleFavoriteStatus(officialName: String)
    suspend fun refreshCountries(): Result<Unit>
    fun getFavoriteCountries(): Flow<List<Country>>
}

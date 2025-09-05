package com.code.countries.data.source.network

import com.code.countries.usecases.model.Country

interface CountryRemoteDataSource {
    suspend fun getAllCountries(): List<Country>
    suspend fun getCountryDetails(name: String): List<Country>
}
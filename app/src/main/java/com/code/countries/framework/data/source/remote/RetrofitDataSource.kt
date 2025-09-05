package com.code.countries.framework.data.source.remote

import com.code.countries.data.source.network.CountryRemoteDataSource
import com.code.countries.usecases.model.Country
import com.code.countries.framework.data.source.remote.service.ApiService
import com.code.countries.framework.utils.Mappers.toDomain
import javax.inject.Inject

class RetrofitDataSource @Inject constructor(
    private val apiService: ApiService
) : CountryRemoteDataSource {

    override suspend fun getAllCountries(): List<Country> {
        return apiService.getAllCountries().map { it.toDomain() }
    }

    override suspend fun getCountryDetails(name: String): List<Country> {
        return apiService.getCountryDetails(name).map { it.toDomain() }
    }
}
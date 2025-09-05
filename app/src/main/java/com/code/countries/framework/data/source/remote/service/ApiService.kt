package com.code.countries.framework.data.source.remote.service

import com.code.countries.framework.data.source.remote.dto.CountryDto
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiService {

    @GET("v3.1/all")
    suspend fun getAllCountries(
        @Query("fields") fields: String = "name,flags,capital",
    ): List<CountryDto>

    @GET("v3.1/name/{name}")
    suspend fun getCountryDetails(
        @Path("name") name: String,
        @Query("fullText") fullText: Boolean = false
    ): List<CountryDto>
}
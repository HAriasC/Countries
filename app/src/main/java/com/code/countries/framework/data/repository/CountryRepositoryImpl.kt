package com.code.countries.framework.data.repository

import com.code.countries.data.source.local.CountryLocalDataSource
import com.code.countries.data.source.network.CountryRemoteDataSource
import com.code.countries.usecases.model.Country
import com.code.countries.data.repository.CountryRepository
import kotlinx.coroutines.flow.Flow
import retrofit2.HttpException
import javax.inject.Inject

class CountryRepositoryImpl @Inject constructor(
    private val countryRemoteDataSource: CountryRemoteDataSource,
    private val countryLocalDataSource: CountryLocalDataSource
) : CountryRepository {

    override fun getAllCountries(): Flow<List<Country>> {
        return countryLocalDataSource.getAllCountries()
    }

    override fun getCountryByName(name: String): Flow<Country?> {
        return countryLocalDataSource.getCountryByName(name)
    }

    override suspend fun searchCountries(name: String): Result<List<Country>> {
        return try {
            val response = countryRemoteDataSource.getCountryDetails(name = name)
            if (response.isNotEmpty()) {
                countryLocalDataSource.insertCountries(countries = response)
            }
            val favoriteStatuses = countryLocalDataSource.getCountriesSimple().associateBy(
                keySelector = { it.officialName },
                valueTransform = { it.isFavorite }
            )
            val countries = response.map { dto ->
                dto.copy(
                    isFavorite = favoriteStatuses[dto.officialName] ?: false
                )
            }
            Result.success(value = countries)
        } catch (e: HttpException) {
            if (e.code() == 404) {
                Result.success(value = emptyList())
            } else {
                e.printStackTrace()
                Result.failure(exception = e)
            }
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(exception = e)
        }
    }

    override suspend fun fetchAndCacheCountryDetails(name: String): Result<Unit> {
        return try {
            val currentEntity = countryLocalDataSource.getCountryByName(name = name)
            currentEntity.collect { entity ->
                if (entity == null) {
                    throw Exception(
                        "No se encontraron detalles del país o no se pudo actualizar."
                    )
                } else {
                    if (entity.region == null) {
                        val remoteCountry = countryRemoteDataSource.getCountryDetails(
                            name = name
                        ).firstOrNull()
                        if (remoteCountry == null) {
                            throw Exception(
                                "No se pudo obtener el detalle del país desde el servidor."
                            )
                        } else {
                            countryLocalDataSource.updateCountry(
                                country = remoteCountry.copy(isFavorite = entity.isFavorite)
                            )
                        }
                    }
                }
            }
            Result.success(value = Unit)
        } catch (e: Exception) {
            Result.failure(exception = e)
        }
    }

    override suspend fun toggleFavoriteStatus(officialName: String) {
        countryLocalDataSource.toggleFavorite(officialName = officialName)
    }

    override suspend fun refreshCountries(): Result<Unit> {
        return try {
            val remoteCountries = countryRemoteDataSource.getAllCountries()
            countryLocalDataSource.insertCountries(countries = remoteCountries)
            Result.success(value = Unit)
        } catch (e: Exception) {
            e.printStackTrace()
            Result.failure(exception = e)
        }
    }

    override fun getFavoriteCountries(): Flow<List<Country>> {
        return countryLocalDataSource.getFavoriteCountries()
    }
}
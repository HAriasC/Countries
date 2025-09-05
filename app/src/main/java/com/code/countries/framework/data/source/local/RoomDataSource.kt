package com.code.countries.framework.data.source.local

import com.code.countries.data.source.local.CountryLocalDataSource
import com.code.countries.usecases.model.Country
import com.code.countries.framework.data.source.local.dao.CountryDao
import com.code.countries.framework.utils.Mappers.toDomain
import com.code.countries.framework.utils.Mappers.toEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RoomDataSource @Inject constructor(
    private val dao: CountryDao
) : CountryLocalDataSource {

    override fun getAllCountries(): Flow<List<Country>> {
        return dao.getAllCountries().map { countries -> countries.map { it.toDomain() } }
    }

    override suspend fun getCountriesSimple(): List<Country> {
        return dao.getCountriesSimple().map { it.toDomain() }
    }

    override suspend fun insertCountries(countries: List<Country>) {
        dao.insertCountries(countries.map { it.toEntity() })
    }

    override suspend fun toggleFavorite(officialName: String) {
        dao.toggleFavorite(officialName = officialName)
    }

    override fun getCountryByName(name: String): Flow<Country?> {
        return dao.getCountryByName(name = name).map { it?.toDomain() }
    }

    override suspend fun updateCountry(country: Country) {
        dao.updateCountry(country = country.toEntity())
    }

    override fun getFavoriteCountries(): Flow<List<Country>> {
        return dao.getFavoriteCountries().map { entities ->
            entities.map { it.toDomain() }
        }
    }
}
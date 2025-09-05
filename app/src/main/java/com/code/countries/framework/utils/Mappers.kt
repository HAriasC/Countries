package com.code.countries.framework.utils

import com.code.countries.framework.data.source.local.model.CountryEntity
import com.code.countries.framework.data.source.remote.dto.CountryDto
import com.code.countries.usecases.model.Country
import com.code.countries.usecases.model.Currency

object Mappers {

    fun CountryEntity.toDomain(): Country {
        return Country(
            commonName = commonName,
            officialName = officialName,
            flagUrlPng = flagUrlPng,
            coatOfArms = coatOfArms,
            population = population?.toInt(),
            region = region,
            languages = languages,
            subregion = subregion,
            car = car,
            capital = capital,
            currencies = currencies,
            area = area,
            timezones = timezones,
            isFavorite = isFavorite
        )
    }

    fun Country.toEntity(): CountryEntity {
        return CountryEntity(
            commonName = commonName,
            officialName = officialName,
            flagUrlPng = flagUrlPng,
            coatOfArms = coatOfArms,
            population = population?.toLong(),
            region = region,
            languages = languages,
            subregion = subregion,
            car = car,
            capital = capital,
            currencies = currencies,
            area = area,
            timezones = timezones,
            isFavorite = isFavorite
        )
    }

    fun CountryDto.toDomain(): Country {
        return Country(
            commonName = this.name?.common ?: "Unknown Name",
            officialName = this.name?.official ?: "Unknown Official Name",
            capital = this.capital?.firstOrNull() ?: "Unknown Capital",
            flagUrlPng = this.flags.png ?: "",
            coatOfArms = this.coatOfArms?.png ?: "",
            population = this.population ?: 0,
            region = this.region,
            languages = this.languages?.values?.toList() ?: emptyList(),
            subregion = this.subregion,
            car = this.car?.side,
            currencies = this.currencies?.map {
                Currency(
                    name = "${it.value.symbol} ${it.value.name}",
                    symbol = it.key
                )
            } ?: emptyList(),
            area = this.area,
            timezones = this.timezones ?: emptyList(),
            isFavorite = false
        )
    }

    fun CountryDto.toEntity(): CountryEntity {
        return CountryEntity(
            officialName = this.name?.official ?: this.name?.common ?: "Unknown",
            commonName = this.name?.common ?: "Unknown",
            flagUrlPng = this.flags.png ?: "",
            coatOfArms = this.coatOfArms?.png ?: "",
            population = this.population?.toLong(),
            region = this.region,
            languages = this.languages?.values?.toList() ?: emptyList(),
            subregion = this.subregion,
            car = this.car?.side,
            capital = this.capital?.firstOrNull() ?: "Unknown",
            currencies = this.currencies?.map {
                Currency(
                    name = "${it.value.symbol} ${it.value.name}",
                    symbol = it.key
                )
            } ?: emptyList(),
            area = this.area,
            timezones = this.timezones ?: emptyList(),
            isFavorite = false
        )
    }
}
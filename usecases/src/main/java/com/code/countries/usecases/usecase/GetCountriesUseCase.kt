package com.code.countries.usecases.usecase

import com.code.countries.data.repository.CountryRepository
import javax.inject.Inject

class GetCountriesUseCase @Inject constructor(
    private val countryRepository: CountryRepository
) {
    operator fun invoke() = countryRepository.getAllCountries()
}
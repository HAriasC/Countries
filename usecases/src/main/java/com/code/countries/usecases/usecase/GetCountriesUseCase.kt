package com.code.countries.usecases.usecase

import com.code.countries.data.repository.CountryRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class GetCountriesUseCase @Inject constructor(
    private val countryRepository: CountryRepository
) {
    operator fun invoke() = countryRepository.getAllCountries().flowOn(context = Dispatchers.IO)
}
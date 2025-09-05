package com.code.countries.usecases.usecase

import com.code.countries.data.repository.CountryRepository
import com.code.countries.usecases.model.Country
import javax.inject.Inject

class SearchCountriesUseCase @Inject constructor(
    private val repository: CountryRepository
) {
    suspend operator fun invoke(name: String): Result<List<Country>> {
        if (name.isBlank()) {
            return Result.success(value = emptyList())
        }
        return repository.searchCountries(name = name)
    }
}
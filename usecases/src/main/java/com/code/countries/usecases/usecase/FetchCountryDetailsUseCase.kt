package com.code.countries.usecases.usecase

import com.code.countries.data.repository.CountryRepository
import javax.inject.Inject

class FetchCountryDetailsUseCase @Inject constructor(
    private val repository: CountryRepository
) {
    suspend operator fun invoke(name: String): Result<Unit> {
        return repository.fetchAndCacheCountryDetails(name = name)
    }
}
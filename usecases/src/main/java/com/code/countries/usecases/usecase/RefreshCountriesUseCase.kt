package com.code.countries.usecases.usecase

import com.code.countries.data.repository.CountryRepository
import javax.inject.Inject

class RefreshCountriesUseCase @Inject constructor(
    private val repository: CountryRepository
) {
    suspend operator fun invoke(): Result<Unit> {
        return repository.refreshCountries()
    }
}
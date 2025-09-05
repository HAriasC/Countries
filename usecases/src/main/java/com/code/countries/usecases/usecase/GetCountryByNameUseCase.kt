package com.code.countries.usecases.usecase

import com.code.countries.data.repository.CountryRepository
import com.code.countries.usecases.model.Country
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCountryByNameUseCase @Inject constructor(
    private val repository: CountryRepository
) {
    operator fun invoke(name: String): Flow<Country?> {
        return repository.getCountryByName(name)
    }
}
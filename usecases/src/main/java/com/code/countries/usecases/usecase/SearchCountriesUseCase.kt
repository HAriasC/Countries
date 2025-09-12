package com.code.countries.usecases.usecase

import com.code.countries.data.repository.CountryRepository
import com.code.countries.usecases.model.Country
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class SearchCountriesUseCase @Inject constructor(
    private val repository: CountryRepository
) {
    suspend operator fun invoke(name: String): Result<List<Country>> =
        withContext(context = Dispatchers.IO) {
            if (name.isBlank()) {
                return@withContext Result.success(value = emptyList())
            }
            return@withContext repository.searchCountries(name = name)
        }
}
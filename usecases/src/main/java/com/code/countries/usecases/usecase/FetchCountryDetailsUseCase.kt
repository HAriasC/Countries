package com.code.countries.usecases.usecase

import com.code.countries.data.repository.CountryRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class FetchCountryDetailsUseCase @Inject constructor(
    private val repository: CountryRepository
) {
    suspend operator fun invoke(name: String): Result<Unit> = withContext(context = Dispatchers.IO){
        return@withContext repository.fetchAndCacheCountryDetails(name = name)
    }
}
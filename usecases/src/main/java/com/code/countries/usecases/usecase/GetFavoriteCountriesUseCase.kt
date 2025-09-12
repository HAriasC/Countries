package com.code.countries.usecases.usecase

import com.code.countries.data.repository.CountryRepository
import com.code.countries.usecases.model.Country
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class GetFavoriteCountriesUseCase @Inject constructor(
    private val repository: CountryRepository
) {
    operator fun invoke(): Flow<List<Country>> {
        return repository.getFavoriteCountries().flowOn(context = Dispatchers.IO)
    }
}
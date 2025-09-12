package com.code.countries.usecases.usecase

import com.code.countries.data.repository.CountryRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class ToggleFavoriteUseCase @Inject constructor(
    private val countryRepository: CountryRepository
) {
    suspend operator fun invoke(officialName: String) = withContext(context = Dispatchers.IO){
        countryRepository.toggleFavoriteStatus(officialName = officialName)
    }
}
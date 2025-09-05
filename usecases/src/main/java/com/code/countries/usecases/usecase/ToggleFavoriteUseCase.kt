package com.code.countries.usecases.usecase

import com.code.countries.data.repository.CountryRepository
import javax.inject.Inject

class ToggleFavoriteUseCase @Inject constructor(
    private val countryRepository: CountryRepository
) {
    suspend operator fun invoke(officialName: String) {
        countryRepository.toggleFavoriteStatus(officialName = officialName)
    }
}
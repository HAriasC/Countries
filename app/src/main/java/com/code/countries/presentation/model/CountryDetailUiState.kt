package com.code.countries.presentation.model

import com.code.countries.usecases.model.Country

data class CountryDetailUiState(
    val country: Country? = null,
    val isLoading: Boolean = true,
    val error: String? = null
)
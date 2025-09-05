package com.code.countries.presentation.model

import com.code.countries.usecases.model.Country

data class CountryUiState(
    val displayedCountries: List<Country> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = true,
    val error: String? = null,
    val isSearching: Boolean = false,
    val noResultsFound: Boolean = false
)
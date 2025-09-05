package com.code.countries.presentation.model

import com.code.countries.usecases.model.Country

data class FavoritesUiState(
    val favorites: List<Country> = emptyList(),
    val searchQuery: String = "",
    val isLoading: Boolean = true
)
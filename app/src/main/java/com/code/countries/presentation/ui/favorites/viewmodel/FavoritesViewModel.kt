package com.code.countries.presentation.ui.favorites.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.code.countries.presentation.model.FavoritesUiState
import com.code.countries.usecases.model.Country
import com.code.countries.usecases.usecase.GetFavoriteCountriesUseCase
import com.code.countries.usecases.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    getFavoriteCountriesUseCase: GetFavoriteCountriesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _searchQuery = MutableStateFlow(value = "")
    private val _isLoading = MutableStateFlow(value = true)

    val state: StateFlow<FavoritesUiState> = combine(
        getFavoriteCountriesUseCase(),
        _searchQuery,
        _isLoading
    ) { favorites, query, isLoading ->
        val filteredList = if (query.isBlank()) {
            favorites
        } else {
            favorites.filter {
                it.commonName.contains(other = query, ignoreCase = true) ||
                        it.officialName.contains(other = query, ignoreCase = true)
            }
        }
        FavoritesUiState(
            favorites = filteredList,
            searchQuery = query,
            isLoading = isLoading
        )
    }.onEach { _isLoading.value = false }
     .stateIn(
        scope = viewModelScope,
        started = SharingStarted.Companion.WhileSubscribed(stopTimeoutMillis = 5000),
        initialValue = FavoritesUiState()
     )

    fun onSearchQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onFavoriteClick(country: Country) {
        viewModelScope.launch {
            toggleFavoriteUseCase(officialName = country.officialName)
        }
    }
}
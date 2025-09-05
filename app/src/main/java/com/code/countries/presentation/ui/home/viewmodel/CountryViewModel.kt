package com.code.countries.presentation.ui.home.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.code.countries.presentation.model.CountryUiState
import com.code.countries.presentation.model.UiEvent
import com.code.countries.usecases.model.Country
import com.code.countries.usecases.usecase.GetCountriesUseCase
import com.code.countries.usecases.usecase.RefreshCountriesUseCase
import com.code.countries.usecases.usecase.ToggleFavoriteUseCase
import com.code.countries.usecases.usecase.SearchCountriesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CountryViewModel @Inject constructor(
    private val getCountriesUseCase: GetCountriesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase,
    private val searchCountriesUseCase: SearchCountriesUseCase,
    private val refreshCountriesUseCase: RefreshCountriesUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(value = CountryUiState())
    val state: StateFlow<CountryUiState> = _state.asStateFlow()

    private val _eventChannel = Channel<UiEvent>()
    val events = _eventChannel.receiveAsFlow()

    private val _searchQueryTrigger = MutableStateFlow(value = "")

    private val _allCountriesFromDb = getCountriesUseCase()
        .catch {
            _eventChannel.send(
                element = UiEvent.ShowSnackbar(
                    message = "Error al cargar datos locales."
                )
            )
            emit(value = emptyList())
        }
        .stateIn(
            viewModelScope,
            started = SharingStarted.WhileSubscribed(stopTimeoutMillis = 5000),
            initialValue = emptyList()
        )

    init {
        viewModelScope.launch {
            _allCountriesFromDb.collect { allCountries ->
                if (_state.value.searchQuery.length < 2) {
                    _state.update { it.copy(displayedCountries = allCountries, isLoading = false) }
                }
            }
        }
        observeDebouncedSearch()
        onRefresh()
    }

    fun onRefresh() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }

            val result = refreshCountriesUseCase()

            result.fold(
                onSuccess = {
                    _state.update { it.copy(isLoading = false) }
                },
                onFailure = { error ->
                    _state.update {
                        it.copy(
                            isLoading = false,
                            error = "No se pudo conectar al servidor. Por favor, revise su conexión a internet."
                        )
                    }
                }
            )
        }
    }

    @OptIn(FlowPreview::class)
    private fun observeDebouncedSearch() {
        viewModelScope.launch {
            _searchQueryTrigger
                .debounce(timeoutMillis = 500L)
                .collectLatest { query ->
                    if (query.length < 2) {
                        _state.update {
                            it.copy(
                                displayedCountries = _allCountriesFromDb.value,
                                isSearching = false,
                                noResultsFound = false
                            )
                        }
                        _eventChannel.send(element = UiEvent.ScrollToTop)
                    } else {
                        _state.update { it.copy(isSearching = true) }
                        val searchResult = searchCountriesUseCase(name = query)
                        searchResult.fold(
                            onSuccess = { foundCountries ->
                                _state.update {
                                    it.copy(
                                        displayedCountries = foundCountries,
                                        isSearching = false,
                                        noResultsFound = foundCountries.isEmpty()
                                    )
                                }
                            },
                            onFailure = { error ->
                                _eventChannel.send(
                                    element = UiEvent.ShowSnackbar(
                                        message = "Error en la búsqueda: ${error.message}"
                                    )
                                )
                                _state.update { it.copy(isSearching = false) }
                            }
                        )
                    }
                }
        }
    }

    fun onSearchQueryChange(query: String) {
        _state.update { it.copy(searchQuery = query) }
        _searchQueryTrigger.value = query
    }

    fun onFavoriteClick(country: Country) {
        viewModelScope.launch {
            try {
                toggleFavoriteUseCase(officialName = country.officialName)
            } catch (_: Exception) {
                _eventChannel.send(
                    element = UiEvent.ShowSnackbar(
                        message = "No se pudo actualizar el favorito."
                    )
                )
            }
        }
    }
}
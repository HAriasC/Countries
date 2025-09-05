package com.code.countries.presentation.ui.detail.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.code.countries.presentation.model.CountryDetailUiState
import com.code.countries.presentation.model.DetailUiEvent
import com.code.countries.usecases.usecase.FetchCountryDetailsUseCase
import com.code.countries.usecases.usecase.GetCountryByNameUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Named

@HiltViewModel
class CountryDetailViewModel @Inject constructor(
    private val getCountryByNameUseCase: GetCountryByNameUseCase,
    private val fetchCountryDetailsUseCase: FetchCountryDetailsUseCase,
    @Named(value = "countryId") private val countryId: String,
) : ViewModel() {

    private val _eventChannel = Channel<DetailUiEvent>()
    val events = _eventChannel.receiveAsFlow()

    val state: StateFlow<CountryDetailUiState> = getCountryByNameUseCase(name = countryId)
        .map { country ->
            CountryDetailUiState(country = country, isLoading = false)
        }
        .catch { error ->
            emit(
                value = CountryDetailUiState(
                    isLoading = false,
                    error = "No se pudieron cargar los detalles del país desde la base de datos."
                )
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(stopTimeoutMillis = 5000),
            initialValue = CountryDetailUiState(isLoading = true)
        )

    init {
        fetchDetails()
    }

    private fun fetchDetails() {
        viewModelScope.launch {
            val result = fetchCountryDetailsUseCase(name = countryId)
            result.onFailure { error ->
                _eventChannel.send(
                    element = DetailUiEvent.ShowSnackbar(
                        message = "No se pudieron actualizar los detalles: ${error.message}"
                    )
                )
            }
        }
    }
}
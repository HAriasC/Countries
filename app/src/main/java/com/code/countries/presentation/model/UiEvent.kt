package com.code.countries.presentation.model

sealed class UiEvent {
    data class ShowSnackbar(val message: String) : UiEvent()
    data object ScrollToTop : UiEvent()
}
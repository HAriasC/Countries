package com.code.countries.presentation.model

sealed class DetailUiEvent {
    data class ShowSnackbar(val message: String) : DetailUiEvent()
}
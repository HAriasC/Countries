package com.code.countries.presentation.ui.detail.di

import androidx.lifecycle.SavedStateHandle
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import java.lang.IllegalStateException
import javax.inject.Named

@Module
@InstallIn(ViewModelComponent::class)
object DetailModule {

    @Provides
    @Named("countryId")
    fun provideCountryId(savedStateHandle: SavedStateHandle): String =
        savedStateHandle.get<String>("countryId")
            ?: throw IllegalStateException("Country Id not found in the state handle")
}
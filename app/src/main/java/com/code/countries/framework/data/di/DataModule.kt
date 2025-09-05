package com.code.countries.framework.data.di

import com.code.countries.data.repository.CountryRepository
import com.code.countries.data.source.local.CountryLocalDataSource
import com.code.countries.data.source.network.CountryRemoteDataSource
import com.code.countries.framework.data.repository.CountryRepositoryImpl
import com.code.countries.framework.data.source.local.RoomDataSource
import com.code.countries.framework.data.source.local.dao.CountryDao
import com.code.countries.framework.data.source.remote.RetrofitDataSource
import com.code.countries.framework.data.source.remote.service.ApiService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object DataModule {

    @Provides
    fun provideCountryRepository(
        countryRemoteDataSource: CountryRemoteDataSource,
        countryLocalDataSource: CountryLocalDataSource
    ): CountryRepository {
        return CountryRepositoryImpl(
            countryRemoteDataSource = countryRemoteDataSource,
            countryLocalDataSource = countryLocalDataSource
        )
    }

    @Provides
    fun provideCountryRemoteDataSource(
        apiService: ApiService
    ): CountryRemoteDataSource {
        return RetrofitDataSource(apiService = apiService)
    }

    @Provides
    fun provideCountryLocalDataSource(
        dao: CountryDao
    ): CountryLocalDataSource {
        return RoomDataSource(dao = dao)
    }
}
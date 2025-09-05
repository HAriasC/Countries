package com.code.countries.framework.data.source.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.code.countries.framework.data.source.local.model.CountryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CountryDao {
    @Insert(onConflict = OnConflictStrategy.Companion.IGNORE)
    suspend fun insertCountries(countries: List<CountryEntity>)

    @Query("SELECT * FROM countries ORDER BY commonName ASC")
    fun getAllCountries(): Flow<List<CountryEntity>>

    @Query("SELECT * FROM countries")
    suspend fun getCountriesSimple(): List<CountryEntity>

    @Query("UPDATE countries SET isFavorite = NOT isFavorite WHERE officialName = :officialName")
    suspend fun toggleFavorite(officialName: String)

    @Query("SELECT COUNT(*) FROM countries")
    suspend fun count(): Int

    @Query("SELECT * FROM countries WHERE officialName = :name")
    fun getCountryByName(name: String): Flow<CountryEntity?>

    @Update
    suspend fun updateCountry(country: CountryEntity)

    @Query("SELECT * FROM countries WHERE isFavorite = 1 ORDER BY commonName ASC")
    fun getFavoriteCountries(): Flow<List<CountryEntity>>
}
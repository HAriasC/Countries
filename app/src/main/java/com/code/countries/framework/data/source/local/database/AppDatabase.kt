package com.code.countries.framework.data.source.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.code.countries.framework.data.source.local.dao.CountryDao
import com.code.countries.framework.data.source.local.model.CountryEntity
import com.code.countries.framework.utils.DatabaseConverters

@Database(entities = [CountryEntity::class], version = 1, exportSchema = false)
@TypeConverters(value = [DatabaseConverters::class])
abstract class AppDatabase : RoomDatabase() {
    abstract fun countryDao(): CountryDao
}
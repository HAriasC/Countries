package com.code.countries.framework.utils

import androidx.room.TypeConverter
import com.code.countries.usecases.model.Currency
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class DatabaseConverters {
    private val gson = Gson()

    @TypeConverter
    fun fromCurrencyList(currencies: List<Currency>?): String? {
        return gson.toJson(currencies)
    }

    @TypeConverter
    fun toCurrencyList(json: String?): List<Currency>? {
        if (json == null) return null
        val type = object : TypeToken<List<Currency>>() {}.type
        return gson.fromJson(json, type)
    }

    @TypeConverter
    fun fromLanguageList(languages: List<String>?): String? {
        return gson.toJson(languages)
    }

    @TypeConverter
    fun toLanguageList(json: String?): List<String>? {
        if (json == null) return null
        val type = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(json, type)
    }
}
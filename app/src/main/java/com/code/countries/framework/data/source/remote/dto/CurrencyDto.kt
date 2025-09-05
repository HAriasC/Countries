package com.code.countries.framework.data.source.remote.dto

import com.google.gson.annotations.SerializedName

data class CurrencyDto(
    @SerializedName("symbol" ) var symbol : String?,
    @SerializedName("name" ) var name : String?
)

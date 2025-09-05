package com.code.countries.framework.data.source.remote.dto

import com.google.gson.annotations.SerializedName

data class NameDto(
    @SerializedName("common") val common: String?,
    @SerializedName("official") val official: String?
)
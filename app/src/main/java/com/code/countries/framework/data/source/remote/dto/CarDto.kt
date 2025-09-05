package com.code.countries.framework.data.source.remote.dto

import com.google.gson.annotations.SerializedName

data class CarDto(
    @SerializedName("signs") var signs: ArrayList<String>,
    @SerializedName("side") var side: String?
)

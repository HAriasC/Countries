package com.code.countries.framework.data.source.remote.dto

import com.google.gson.annotations.SerializedName

data class CoatOfArmsDto(
    @SerializedName("png") val png: String?,
    @SerializedName("svg") val svg: String?
)

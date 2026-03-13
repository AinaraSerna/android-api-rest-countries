package com.efundae.moviles.nivel4.ud5.reto8.data

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

data class Country(
    val name: Name,
    val flags: Flags,
    val cca2: String,
    val translations : Map<String, Translation>?
)

data class Flags(
    @SerializedName("png") val png: String = "",
    @SerializedName("svg") val svg: String = "",
    val alt: String = ""
)

data class Name(
    @SerializedName("common") val common: String = "",
    @SerializedName("official") val official: String = "",
    @SerializedName("nativeName") val nativeName: Map<String, NativeName> = emptyMap()
)

data class NativeName(
    @SerializedName("official") val official: String = "",
    @SerializedName("common") val common: String = ""
)

@Serializable
data class Translation(
    @SerializedName("official")
    val official: String,
    @SerializedName("common")
    val common: String
)
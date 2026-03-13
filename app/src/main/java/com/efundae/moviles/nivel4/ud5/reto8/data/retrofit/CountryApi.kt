package com.efundae.moviles.nivel4.ud5.reto8.data.retrofit

import com.google.gson.annotations.SerializedName

data class CountryApi(
    @SerializedName("name") val nameApi: NameApi?,
    @SerializedName("flags") val flagsApi: FlagsApi?,
    @SerializedName("cca2") val cca2: String?,
    @SerializedName("translations") val translations: Map<String, TranslationSpecApi>? = null
)

data class FlagsApi(
    @SerializedName("png") val png: String?,
    @SerializedName("svg") val svg: String?,
    @SerializedName("alt") val alt: String?
)

data class NameApi(
    @SerializedName("common") val common: String?,
    @SerializedName("official") val official: String?,
    @SerializedName("nativeName") val nativeNameApi: Map<String, NativeNameApi?>?
)

data class NativeNameApi(
    @SerializedName("official") val official: String?,
    @SerializedName("common") val common: String?
)

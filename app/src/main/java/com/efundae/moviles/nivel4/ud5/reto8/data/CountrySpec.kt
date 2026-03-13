package com.efundae.moviles.nivel4.ud5.reto8.data

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class CountrySpec(
    @SerializedName("name")
    val name: NameSpec,
    @SerializedName("tld")
    val tld: List<String>? = null,
    @SerializedName("cca2")
    val cca2: String,
    @SerializedName("ccn3")
    val ccn3: String? = null,
    @SerializedName("cca3")
    val cca3: String? = null,
    @SerializedName("cioc")
    val cioc: String? = null,
    @SerializedName("independent")
    val independent: Boolean? = null,
    @SerializedName("status")
    val status: String? = null,
    @SerializedName("unMember")
    val unMember: Boolean? = null,
    @SerializedName("currencies")
    val currencies: Map<String, Currency>? = null,
    @SerializedName("idd")
    val idd: Idd? = null,
    @SerializedName("capital")
    val capital: List<String>? = null,
    @SerializedName("altSpellings")
    val altSpellings: List<String>? = null,
    @SerializedName("region")
    val region: String,
    @SerializedName("subregion")
    val subregion: String? = null,
    @SerializedName("languages")
    val languages: Map<String, String>? = null,
    @SerializedName("translations")
    val translations: Map<String, TranslationSpec>? = null,
    @SerializedName("latlng")
    val latlng: List<Double>? = null,
    @SerializedName("landlocked")
    val landlocked: Boolean? = null,
    @SerializedName("borders")
    val borders: List<String>? = null,
    @SerializedName("area")
    val area: Double? = null,
    @SerializedName("demonyms")
    val demonyms: Map<String, Demonym>? = null,
    @SerializedName("flag")
    val flag: String? = null,
    @SerializedName("maps")
    val maps: Maps? = null,
    @SerializedName("population")
    val population: Long,
    @SerializedName("gini")
    val gini: Map<String, Double>? = null,
    @SerializedName("fifa")
    val fifa: String? = null,
    @SerializedName("car")
    val car: Car? = null,
    @SerializedName("timezones")
    val timezones: List<String>,
    @SerializedName("continents")
    val continents: List<String>,
    @SerializedName("flags")
    val flags: FlagsSpec,
    @SerializedName("coatOfArms")
    val coatOfArms: CoatOfArms? = null,
    @SerializedName("startOfWeek")
    val startOfWeek: String? = null,
    @SerializedName("capitalInfo")
    val capitalInfo: CapitalInfo? = null,
    @SerializedName("postalCode")
    val postalCode: PostalCode? = null
)

@Serializable
data class NameSpec(
    @SerializedName("common")
    val common: String,
    @SerializedName("official")
    val official: String,
    @SerializedName("nativeName")
    val nativeName: Map<String, NativeNameSpec>? = null
)

@Serializable
data class NativeNameSpec(
    @SerializedName("official")
    val official: String,
    @SerializedName("common")
    val common: String
)

@Serializable
data class Currency(
    @SerializedName("name")
    val name: String,
    @SerializedName("symbol")
    val symbol: String
)

@Serializable
data class Idd(
    @SerializedName("root")
    val root: String? = null,
    @SerializedName("suffixes")
    val suffixes: List<String>? = null
)

@Serializable
data class TranslationSpec(
    @SerializedName("official")
    val official: String,
    @SerializedName("common")
    val common: String
)

@Serializable
data class Demonym(
    @SerializedName("f")
    val f: String,
    @SerializedName("m")
    val m: String
)

@Serializable
data class Maps(
    @SerializedName("googleMaps")
    val googleMaps: String,
    @SerializedName("openStreetMaps")
    val openStreetMaps: String
)

@Serializable
data class Car(
    @SerializedName("signs")
    val signs: List<String>? = null,
    @SerializedName("side")
    val side: String? = null
)

@Serializable
data class FlagsSpec(
    @SerializedName("png")
    val png: String,
    @SerializedName("svg")
    val svg: String,
    @SerializedName("alt")
    val alt: String? = null
)

@Serializable
data class CoatOfArms(
    @SerializedName("png")
    val png: String? = null,
    @SerializedName("svg")
    val svg: String? = null
)

@Serializable
data class CapitalInfo(
    @SerializedName("latlng")
    val latlng: List<Double>? = null
)

@Serializable
data class PostalCode(
    @SerializedName("format")
    val format: String? = null,
    @SerializedName("regex")
    val regex: String? = null
)

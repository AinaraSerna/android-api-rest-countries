package com.efundae.moviles.nivel4.ud5.reto8.data.retrofit

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

@Serializable
data class CountrySpecApi(
    @SerializedName("name") val name: NameSpecApi,
    @SerializedName("tld") val tld: List<String>? = null,
    @SerializedName("cca2") val cca2: String,
    @SerializedName("ccn3") val ccn3: String? = null,
    @SerializedName("cca3") val cca3: String? = null,
    @SerializedName("cioc") val cioc: String? = null,
    @SerializedName("independent") val independent: Boolean? = null,
    @SerializedName("status") val status: String? = null,
    @SerializedName("unMember") val unMember: Boolean? = null,
    @SerializedName("currencies") val currencies: Map<String, CurrencyApi>? = null,
    @SerializedName("idd") val idd: IddApi? = null,
    @SerializedName("capital") val capital: List<String>? = null,
    @SerializedName("altSpellings") val altSpellings: List<String>? = null,
    @SerializedName("region") val region: String,
    @SerializedName("subregion") val subregion: String? = null,
    @SerializedName("languages") val languages: Map<String, String>? = null,
    @SerializedName("translations") val translations: Map<String, TranslationSpecApi>? = null,
    @SerializedName("latlng") val latlng: List<Double>? = null,
    @SerializedName("landlocked") val landlocked: Boolean? = null,
    @SerializedName("borders") val borders: List<String>? = null,
    @SerializedName("area") val area: Double? = null,
    @SerializedName("demonyms") val demonyms: Map<String, DemonymApi>? = null,
    @SerializedName("flag") val flag: String? = null,
    @SerializedName("maps") val maps: MapsApi? = null,
    @SerializedName("population") val population: Long,
    @SerializedName("gini") val gini: Map<String, Double>? = null,
    @SerializedName("fifa") val fifa: String? = null,
    @SerializedName("car") val car: CarApi? = null,
    @SerializedName("timezones") val timezones: List<String>,
    @SerializedName("continents") val continents: List<String>,
    @SerializedName("flags") val flags: FlagsSpecApi,
    @SerializedName("coatOfArms") val coatOfArms: CoatOfArmsApi? = null,
    @SerializedName("startOfWeek") val startOfWeek: String? = null,
    @SerializedName("capitalInfo") val capitalInfo: CapitalInfoApi? = null,
    @SerializedName("postalCode") val postalCode: PostalCodeApi? = null
)

@Serializable
data class NameSpecApi(
    @SerializedName("common") val common: String,
    @SerializedName("official") val official: String,
    @SerializedName("nativeName") val nativeName: Map<String, NativeNameSpecApi>? = null
)

@Serializable
data class NativeNameSpecApi(
    @SerializedName("official") val official: String,
    @SerializedName("common") val common: String
)

@Serializable
data class CurrencyApi(
    @SerializedName("name") val name: String,
    @SerializedName("symbol") val symbol: String
)

@Serializable
data class IddApi(
    @SerializedName("root") val root: String? = null,
    @SerializedName("suffixes") val suffixes: List<String>? = null
)

@Serializable
data class TranslationSpecApi(
    @SerializedName("official") val official: String,
    @SerializedName("common") val common: String
)

@Serializable
data class DemonymApi(
    @SerializedName("f") val f: String,
    @SerializedName("m") val m: String
)

@Serializable
data class MapsApi(
    @SerializedName("googleMaps") val googleMaps: String,
    @SerializedName("openStreetMaps") val openStreetMaps: String
)

@Serializable
data class CarApi(
    @SerializedName("signs") val signs: List<String>? = null,
    @SerializedName("side") val side: String? = null
)

@Serializable
data class FlagsSpecApi(
    @SerializedName("png") val png: String,
    @SerializedName("svg") val svg: String,
    @SerializedName("alt") val alt: String? = null
)

@Serializable
data class CoatOfArmsApi(
    @SerializedName("png") val png: String? = null,
    @SerializedName("svg") val svg: String? = null
)

@Serializable
data class CapitalInfoApi(
    @SerializedName("latlng") val latlng: List<Double>? = null
)

@Serializable
data class PostalCodeApi(
    @SerializedName("format") val format: String? = null,
    @SerializedName("regex") val regex: String? = null
)

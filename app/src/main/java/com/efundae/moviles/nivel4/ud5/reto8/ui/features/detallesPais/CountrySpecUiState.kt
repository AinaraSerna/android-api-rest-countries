package com.efundae.moviles.nivel4.ud5.reto8.ui.features.detallesPais

import com.efundae.moviles.nivel4.ud5.reto8.data.*
import kotlinx.serialization.Serializable

@Serializable
data class CountrySpecUiState(
    val name: NameSpecUiState = NameSpecUiState(),
    val tld: List<String>? = null,
    val cca2: String = "",
    val ccn3: String? = null,
    val cca3: String? = null,
    val cioc: String? = null,
    val independent: Boolean? = null,
    val status: String? = null,
    val unMember: Boolean? = null,
    val currencies: Map<String, CurrencyUiState>? = null,
    val idd: IddUiState? = null,
    val capital: List<String>? = null,
    val altSpellings: List<String>? = null,
    val region: String = "",
    val subregion: String? = null,
    val languages: Map<String, String>? = null,
    val translations: Map<String, TranslationUiState>? = null,
    val latlng: List<Double>? = null,
    val landlocked: Boolean? = null,
    val borders: List<String>? = null,
    val area: Double? = null,
    val demonyms: Map<String, DemonymUiState>? = null,
    val flag: String? = null,
    val maps: MapsUiState? = null,
    val population: Long = 0L,
    val gini: Map<String, Double>? = null,
    val fifa: String? = null,
    val car: CarUiState? = null,
    val timezones: List<String> = emptyList(),
    val continents: List<String> = emptyList(),
    val flags: FlagsSpecUiState = FlagsSpecUiState(),
    val coatOfArms: CoatOfArmsUiState? = null,
    val startOfWeek: String? = null,
    val capitalInfo: CapitalInfoUiState? = null,
    val postalCode: PostalCodeUiState? = null
)

@Serializable
data class NameSpecUiState(
    val common: String = "",
    val official: String = "",
    val nativeName: Map<String, NativeNameSpecUiState>? = null
)

@Serializable
data class NativeNameSpecUiState(
    val official: String = "",
    val common: String = ""
)

@Serializable
data class CurrencyUiState(
    val name: String = "",
    val symbol: String = ""
)

@Serializable
data class IddUiState(
    val root: String? = null,
    val suffixes: List<String>? = null
)

@Serializable
data class TranslationUiState(
    val official: String = "",
    val common: String = ""
)

@Serializable
data class DemonymUiState(
    val f: String = "",
    val m: String = ""
)

@Serializable
data class MapsUiState(
    val googleMaps: String = "",
    val openStreetMaps: String = ""
)

@Serializable
data class CarUiState(
    val signs: List<String>? = null,
    val side: String? = null
)

@Serializable
data class FlagsSpecUiState(
    val png: String = "",
    val svg: String = "",
    val alt: String? = null
)

@Serializable
data class CoatOfArmsUiState(
    val png: String? = null,
    val svg: String? = null
)

@Serializable
data class CapitalInfoUiState(
    val latlng: List<Double>? = null
)

@Serializable
data class PostalCodeUiState(
    val format: String? = null,
    val regex: String? = null
)

fun CountrySpec.toCountrySpecUiState() = CountrySpecUiState(
    name = name.toNameSpecUiState(),
    tld = tld,
    cca2 = cca2,
    ccn3 = ccn3,
    cca3 = cca3,
    cioc = cioc,
    independent = independent,
    status = status,
    unMember = unMember,
    currencies = currencies?.mapValues { it.value.toCurrencyUiState() },
    idd = idd?.toIddUiState(),
    capital = capital,
    altSpellings = altSpellings,
    region = region,
    subregion = subregion,
    languages = languages,
    translations = translations?.mapValues { it.value.toTranslationUiState() },
    latlng = latlng,
    landlocked = landlocked,
    borders = borders,
    area = area,
    demonyms = demonyms?.mapValues { it.value.toDemonymUiState() },
    flag = flag,
    maps = maps?.toMapsUiState(),
    population = population,
    gini = gini,
    fifa = fifa,
    car = car?.toCarUiState(),
    timezones = timezones,
    continents = continents,
    flags = flags.toFlagsSpecUiState(),
    coatOfArms = coatOfArms?.toCoatOfArmsUiState(),
    startOfWeek = startOfWeek,
    capitalInfo = capitalInfo?.toCapitalInfoUiState(),
    postalCode = postalCode?.toPostalCodeUiState()
)

private fun NameSpec.toNameSpecUiState() = NameSpecUiState(
    common = common,
    official = official,
    nativeName = nativeName?.mapValues { it.value.toNativeNameSpecUiState() }
)

private fun NativeNameSpec.toNativeNameSpecUiState() = NativeNameSpecUiState(
    official = official,
    common = common
)

private fun Currency.toCurrencyUiState() = CurrencyUiState(
    name = name,
    symbol = symbol
)

private fun Idd.toIddUiState() = IddUiState(
    root = root,
    suffixes = suffixes
)

private fun TranslationSpec.toTranslationUiState() = TranslationUiState(
    official = official,
    common = common
)

private fun Demonym.toDemonymUiState() = DemonymUiState(
    f = f,
    m = m
)

private fun Maps.toMapsUiState() = MapsUiState(
    googleMaps = googleMaps,
    openStreetMaps = openStreetMaps
)

private fun Car.toCarUiState() = CarUiState(
    signs = signs,
    side = side
)

private fun FlagsSpec.toFlagsSpecUiState() = FlagsSpecUiState(
    png = png,
    svg = svg,
    alt = alt
)

private fun CoatOfArms.toCoatOfArmsUiState() = CoatOfArmsUiState(
    png = png,
    svg = svg
)

private fun CapitalInfo.toCapitalInfoUiState() = CapitalInfoUiState(
    latlng = latlng
)

private fun PostalCode.toPostalCodeUiState() = PostalCodeUiState(
    format = format,
    regex = regex
)

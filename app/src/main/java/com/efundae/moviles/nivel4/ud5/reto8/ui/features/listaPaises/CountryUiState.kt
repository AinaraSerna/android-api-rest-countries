package com.efundae.moviles.nivel4.ud5.reto8.ui.features.listaPaises

import com.efundae.moviles.nivel4.ud5.reto8.data.Country
import com.efundae.moviles.nivel4.ud5.reto8.data.Flags
import com.efundae.moviles.nivel4.ud5.reto8.data.Name
import com.efundae.moviles.nivel4.ud5.reto8.data.NativeName
import com.efundae.moviles.nivel4.ud5.reto8.data.Translation
import com.efundae.moviles.nivel4.ud5.reto8.ui.features.detallesPais.TranslationUiState
import kotlinx.serialization.Serializable

@Serializable
data class CountryUiState(
    val nameUiState: NameUiState = NameUiState(),
    val flagsUiState: FlagsUiState = FlagsUiState(),
    val cca2: String = "",
    val translations: Map<String, TranslationUiState>? = null
)

@Serializable
data class FlagsUiState(
    val png: String = "",
    val svg: String = "",
    val alt: String = ""
)

@Serializable
data class NameUiState(
    val common: String = "",
    val official: String = "",
    val nativeNameUiState: Map<String, NativeNameUiState> = emptyMap()
)

@Serializable
data class NativeNameUiState(
    val official: String = "",
    val common: String = ""
)


fun Country.toCountryUiState() = CountryUiState(
    nameUiState = this.name.toNameUiState(),
    flagsUiState = this.flags.toFlagsUiState(),
    cca2 = this.cca2,
    translations = this.translations?.mapValues { it.value.toTranslationUiState() }
)

fun CountryUiState.toCountry() = Country(
    name = this.nameUiState.toName(),
    flags = this.flagsUiState.toFlags(),
    cca2 = this.cca2,
    translations = this.translations?.mapValues { it.value.toTranslation() }
)

private fun NameUiState.toName() = Name(
    common = this.common,
    official = this.official,
    nativeName = this.nativeNameUiState.mapValues { it.value.toNativeName() }
)

private fun Name.toNameUiState() = NameUiState(
    common = this.common,
    official = this.official,
    nativeNameUiState = this.nativeName.mapValues { it.value.toNativeNameUiState() }
)

private fun Flags.toFlagsUiState() = FlagsUiState(
    png = this.png,
    svg = this.svg,
    alt = this.alt
)

private fun FlagsUiState.toFlags() = Flags(
    png = this.png,
    svg = this.svg,
    alt = this.alt
)

private fun NativeName.toNativeNameUiState() = NativeNameUiState(
    official = this.official,
    common = this.common
)

private fun NativeNameUiState.toNativeName() = NativeName(
    official = this.official,
    common = this.common
)

private fun TranslationUiState.toTranslation() = Translation(
    official = this.official,
    common = this.common
)

private fun Translation.toTranslationUiState() = TranslationUiState(
    official = this.official,
    common = this.common
)

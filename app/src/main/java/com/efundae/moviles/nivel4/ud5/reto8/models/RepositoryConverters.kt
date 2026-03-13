package com.efundae.moviles.nivel4.ud5.reto8.models

import com.efundae.moviles.nivel4.ud5.reto8.data.*
import com.efundae.moviles.nivel4.ud5.reto8.data.retrofit.*

// --- Converters for Country (list view) ---

fun Country.toCountryApi() = CountryApi(
    nameApi = this.name.toNameApi(),
    flagsApi = this.flags.toFlagsApi(),
    cca2 = this.cca2,
    translations = this.translations?.mapValues { it.value.toTranslationSpecApi() }
)

fun CountryApi.toCountry() = Country(
    name = this.nameApi?.toName() ?: Name(),
    flags = this.flagsApi?.toFlags() ?: Flags(),
    cca2 = this.cca2 ?: "",
    translations = this.translations?.mapValues { it.value.toTranslation() }
)

private fun NameApi.toName() = Name(
    common = this.common ?: "",
    official = this.official ?: "",
    nativeName = this.nativeNameApi?.mapNotNull { entry ->
        entry.value?.let { nativeNameApi ->
            entry.key to nativeNameApi.toNativeName()
        }
    }?.toMap() ?: emptyMap()
)

private fun Name.toNameApi() = NameApi(
    common = this.common,
    official = this.official,
    nativeNameApi = this.nativeName.map { it.key to it.value.toNativeNameApi() }.toMap()
)

private fun Flags.toFlagsApi() = FlagsApi(
    png = this.png,
    svg = this.svg,
    alt = this.alt
)

private fun FlagsApi.toFlags() = Flags(
    png = this.png ?: "",
    svg = this.svg ?: "",
    alt = this.alt ?: ""
)

private fun NativeName.toNativeNameApi() = NativeNameApi(
    official = this.official,
    common = this.common
)

private fun NativeNameApi.toNativeName() = NativeName(
    official = this.official ?: "",
    common = this.common ?: ""
)


// --- Converters for CountrySpec (detail view) ---

fun CountrySpec.toCountrySpecApi(): CountrySpecApi {
    return CountrySpecApi(
        name = name.toNameApi(),
        tld = tld,
        cca2 = cca2,
        ccn3 = ccn3,
        cca3 = cca3,
        cioc = cioc,
        independent = independent,
        status = status,
        unMember = unMember,
        currencies = currencies?.mapValues { it.value.toCurrencyApi() },
        idd = idd?.toIddApi(),
        capital = capital,
        altSpellings = altSpellings,
        region = region,
        subregion = subregion,
        languages = languages,
        translations = translations?.mapValues { it.value.toTranslationSpecApi() },
        latlng = latlng,
        landlocked = landlocked,
        borders = borders,
        area = area,
        demonyms = demonyms?.mapValues { it.value.toDemonymApi() },
        flag = flag,
        maps = maps?.toMapsApi(),
        population = population,
        gini = gini,
        fifa = fifa,
        car = car?.toCarApi(),
        timezones = timezones,
        continents = continents,
        flags = flags.toFlagsApi(),
        coatOfArms = coatOfArms?.toCoatOfArmsApi(),
        startOfWeek = startOfWeek,
        capitalInfo = capitalInfo?.toCapitalInfoApi(),
        postalCode = postalCode?.toPostalCodeApi()
    )
}

fun CountrySpecApi.toCountrySpec(): CountrySpec {
    return CountrySpec(
        name = name.toNameSpec(),
        tld = tld,
        cca2 = cca2,
        ccn3 = ccn3,
        cca3 = cca3,
        cioc = cioc,
        independent = independent,
        status = status,
        unMember = unMember,
        currencies = currencies?.mapValues { it.value.toCurrency() },
        idd = idd?.toIdd(),
        capital = capital,
        altSpellings = altSpellings,
        region = region,
        subregion = subregion,
        languages = languages,
        translations = translations?.mapValues { it.value.toTranslationSpec() },
        latlng = latlng,
        landlocked = landlocked,
        borders = borders,
        area = area,
        demonyms = demonyms?.mapValues { it.value.toDemonym() },
        flag = flag,
        maps = maps?.toMaps(),
        population = population,
        gini = gini,
        fifa = fifa,
        car = car?.toCar(),
        timezones = timezones,
        continents = continents,
        flags = flags.toFlagsSpec(),
        coatOfArms = coatOfArms?.toCoatOfArms(),
        startOfWeek = startOfWeek,
        capitalInfo = capitalInfo?.toCapitalInfo(),
        postalCode = postalCode?.toPostalCode()
    )
}

private fun NameSpec.toNameApi() = NameSpecApi(
    common = common,
    official = official,
    nativeName = nativeName?.mapValues { it.value.toNativeNameSpecApi() }
)

private fun NameSpecApi.toNameSpec() = NameSpec(
    common = common,
    official = official,
    nativeName = nativeName?.mapValues { it.value.toNativeNameSpec() }
)

private fun NativeNameSpec.toNativeNameSpecApi() = NativeNameSpecApi(
    official = official,
    common = common
)

private fun NativeNameSpecApi.toNativeNameSpec() = NativeNameSpec(
    official = official,
    common = common
)

private fun Currency.toCurrencyApi() = CurrencyApi(
    name = name,
    symbol = symbol
)

private fun CurrencyApi.toCurrency() = Currency(
    name = name,
    symbol = symbol
)

private fun Idd.toIddApi() = IddApi(
    root = root,
    suffixes = suffixes
)

private fun IddApi.toIdd() = Idd(
    root = root,
    suffixes = suffixes
)

// Converters for Translation (List)
private fun Translation.toTranslationSpecApi() = TranslationSpecApi(
    official = official,
    common = common
)

private fun TranslationSpecApi.toTranslation() = Translation(
    official = official,
    common = common
)

// Converters for TranslationSpec (Detail)
private fun TranslationSpec.toTranslationSpecApi() = TranslationSpecApi(
    official = official,
    common = common
)

private fun TranslationSpecApi.toTranslationSpec() = TranslationSpec(
    official = official,
    common = common
)

private fun Demonym.toDemonymApi() = DemonymApi(
    f = f,
    m = m
)

private fun DemonymApi.toDemonym() = Demonym(
    f = f,
    m = m
)

private fun Maps.toMapsApi() = MapsApi(
    googleMaps = googleMaps,
    openStreetMaps = openStreetMaps
)

private fun MapsApi.toMaps() = Maps(
    googleMaps = googleMaps,
    openStreetMaps = openStreetMaps
)

private fun Car.toCarApi() = CarApi(
    signs = signs,
    side = side
)

private fun CarApi.toCar() = Car(
    signs = signs,
    side = side
)

private fun FlagsSpec.toFlagsApi() = FlagsSpecApi(
    png = png,
    svg = svg,
    alt = alt
)

private fun FlagsSpecApi.toFlagsSpec() = FlagsSpec(
    png = png,
    svg = svg,
    alt = alt
)

private fun CoatOfArms.toCoatOfArmsApi() = CoatOfArmsApi(
    png = png,
    svg = svg
)

private fun CoatOfArmsApi.toCoatOfArms() = CoatOfArms(
    png = png,
    svg = svg
)

private fun CapitalInfo.toCapitalInfoApi() = CapitalInfoApi(
    latlng = latlng
)

private fun CapitalInfoApi.toCapitalInfo() = CapitalInfo(
    latlng = latlng
)

private fun PostalCode.toPostalCodeApi() = PostalCodeApi(
    format = format,
    regex = regex
)

private fun PostalCodeApi.toPostalCode() = PostalCode(
    format = format,
    regex = regex
)

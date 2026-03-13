package com.efundae.moviles.nivel4.ud5.reto8.models

import com.efundae.moviles.nivel4.ud5.reto8.data.Country
import com.efundae.moviles.nivel4.ud5.reto8.data.CountrySpec
import com.efundae.moviles.nivel4.ud5.reto8.data.retrofit.CountryServiceImplementation
import javax.inject.Inject

class CountryRepository @Inject constructor(
    private val countryService: CountryServiceImplementation,
) {
    suspend fun getAllCountries(): List<Country> =
        countryService.getAllCountries().map { it.toCountry() }
    suspend fun getCountryByCode(code: String): CountrySpec =
        countryService.getCountryByCode(code).toCountrySpec()

    suspend fun getCountryByNameInSpanish(name: String): List<Country> =
        countryService.getCountryByNameInSpanish(name).map { it.toCountry() }

    suspend fun getCountriesByName(name: String): List<Country> =
        countryService.getCountriesByName(name).map { it.toCountry() }

    suspend fun getCountriesByRegion(region: String): List<Country> =
        countryService.getCountriesByRegion(region).map { it.toCountry() }

    suspend fun getCountriesBySubregion(subregion: String): List<Country> =
        countryService.getCountriesBySubregion(subregion).map { it.toCountry() }

    suspend fun getCountriesByLanguage(lang: String): List<Country> =
        countryService.getCountriesByLanguage(lang).map { it.toCountry() }

    suspend fun getCountriesByCurrency(currency: String): List<Country> =
        countryService.getCountriesByCurrency(currency).map { it.toCountry() }
}
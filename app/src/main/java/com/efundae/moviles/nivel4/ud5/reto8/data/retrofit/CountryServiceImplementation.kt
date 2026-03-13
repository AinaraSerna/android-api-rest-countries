package com.efundae.moviles.nivel4.ud5.reto8.data.retrofit

import android.util.Log
import com.google.gson.Gson
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CountryServiceImplementation @Inject constructor(
    private val countryService: CountryService
) {
    private val logTag: String = "OkHttp"

    suspend fun getAllCountries(): List<CountryApi> {
        val mensajeError = "No se han podido obtener los datos de los países"
        try {
            val response = countryService.getAllCountries()
            if (response.isSuccessful) {
                Log.d(logTag, response.toString())
                return response.body() ?: emptyList()
            } else {
                val errorBody = response.errorBody()?.string()
                val errorResponse = try { Gson().fromJson(errorBody, ErrorApi::class.java) } catch (e: Exception) { null }
                val finalMessage = errorResponse?.message ?: mensajeError
                Log.e(logTag, "$finalMessage (código ${response.code()}): $this\n${errorBody}")
                throw ApiServicesException(finalMessage)
            }
        } catch (e: Exception) {
            if (e is ApiServicesException) throw e
            Log.e(logTag, mensajeError, e)
            throw ApiServicesException(mensajeError)
        }
    }

    suspend fun getCountryByCode(code: String): CountrySpecApi {
        val mensajeError = "No se han podido obtener los datos del país"
        try {
            val response = countryService.getCountryByCode(code)
            if (response.isSuccessful) {
                Log.d(logTag, response.toString())
                return response.body()?.first() ?: throw ApiServicesException(mensajeError)
            } else {
                val errorBody = response.errorBody()?.string()
                val errorResponse = try { Gson().fromJson(errorBody, ErrorApi::class.java) } catch (e: Exception) { null }
                val finalMessage = errorResponse?.message ?: mensajeError
                Log.e(logTag, "$finalMessage (código ${response.code()}): $this\n${errorBody}")
                throw ApiServicesException(finalMessage)
            }
        } catch (e: Exception) {
            Log.e(logTag, mensajeError, e)
            throw ApiServicesException(mensajeError)
        }
    }

    suspend fun getCountryByNameInSpanish(name: String): List<CountryApi> {
        val mensajeError = "No se han podido obtener los datos del país"

        try {
            val response = countryService.getCountryByNameInSpanish(name)
            if (response.isSuccessful) {
                Log.d(logTag, response.toString())
                return response.body() ?: emptyList()
            } else {
                val errorBody = response.errorBody()?.string()
                Log.e(logTag, "$mensajeError (código ${response.code()}): $this\n${errorBody}")
                return emptyList()
            }
        } catch (e: Exception) {
            Log.e(logTag, mensajeError, e)
            throw ApiServicesException(mensajeError)
        }
    }

    suspend fun getCountriesByName(name: String): List<CountryApi> {
        val mensajeError = "No se han podido obtener los datos de los países"
        try {
            val response = countryService.getCountriesByName(name)
            if (response.isSuccessful) {
                Log.d(logTag, response.toString())
                return response.body() ?: emptyList()
            } else {
                val body = response.errorBody()?.string()
                Log.e(logTag, "$mensajeError (código ${response.code()}): $this\n${body}")
                throw ApiServicesException(mensajeError)
            }
        } catch (e: Exception) {
            Log.e(logTag, mensajeError, e)
            throw ApiServicesException(mensajeError)
        }
    }

    suspend fun getCountriesByRegion(region: String): List<CountryApi> {
        val mensajeError = "No se han podido obtener los datos de los países"
        try {
            val response = countryService.getCountriesByRegion(region)
            if (response.isSuccessful) {
                Log.d(logTag, response.toString())
                return response.body() ?: emptyList()
            } else {
                val body = response.errorBody()?.string()
                Log.e(logTag, "$mensajeError (código ${response.code()}): $this\n${body}")
                throw ApiServicesException(mensajeError)
            }
        } catch (e: Exception) {
            Log.e(logTag, mensajeError, e)
            throw ApiServicesException(mensajeError)
        }
    }

    suspend fun getCountriesBySubregion(subregion: String): List<CountryApi> {
        val mensajeError = "No se han podido obtener los datos de los países"
        try {
            val response = countryService.getCountriesBySubregion(subregion)
            if (response.isSuccessful) {
                Log.d(logTag, response.toString())
                return response.body() ?: emptyList()
            } else {
                val body = response.errorBody()?.string()
                Log.e(logTag, "$mensajeError (código ${response.code()}): $this\n${body}")
                throw ApiServicesException(mensajeError)
            }
        } catch (e: Exception) {
            Log.e(logTag, mensajeError, e)
            throw ApiServicesException(mensajeError)
        }
    }

    suspend fun getCountriesByLanguage(lang: String): List<CountryApi> {
        val mensajeError = "No se han podido obtener los datos de los países"
        try {
            val response = countryService.getCountriesByLanguage(lang)
            if (response.isSuccessful) {
                Log.d(logTag, response.toString())
                return response.body() ?: emptyList()
            } else {
                val body = response.errorBody()?.string()
                Log.e(logTag, "$mensajeError (código ${response.code()}): $this\n${body}")
                return emptyList()
            }
        } catch (e: Exception) {
            Log.e(logTag, mensajeError, e)
            throw ApiServicesException(mensajeError)
        }
    }

    suspend fun getCountriesByCurrency(currency: String): List<CountryApi> {
        val mensajeError = "No se han podido obtener los datos de los países"
        try {
            val response = countryService.getCountriesByCurrency(currency)
            if (response.isSuccessful) {
                Log.d(logTag, response.toString())
                return response.body() ?: emptyList()
            } else {
                val body = response.errorBody()?.string()
                Log.e(logTag, "$mensajeError (código ${response.code()}): $this\n${body}")
                return emptyList()
            }
        } catch (e: Exception) {
            Log.e(logTag, mensajeError, e)
            throw ApiServicesException(mensajeError)
        }
    }
}
package com.efundae.moviles.nivel4.ud5.reto8.data.retrofit

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Headers
import retrofit2.http.Path

interface CountryService {
    @GET("all?fields=name,flags,cca2,translations")
    @Headers("Accept: application/json", "Content-Type: application/json")
    suspend fun getAllCountries(): Response<List<CountryApi>>

    @GET("alpha/{code}")
    @Headers("Accept: application/json", "Content-Type: application/json")
    suspend fun getCountryByCode(@Path("code") code: String): Response<List<CountrySpecApi>>

    @GET("translation/{name}")
    @Headers("Accept: application/json", "Content-Type: application/json")
    suspend fun getCountryByNameInSpanish(@Path("name") name: String): Response<List<CountryApi>>

    @GET("name/{name}")
    @Headers("Accept: application/json", "Content-Type: application/json")
    suspend fun getCountriesByName(@Path("name") name: String): Response<List<CountryApi>>

    @GET("region/{region}")
    @Headers("Accept: application/json", "Content-Type: application/json")
    suspend fun getCountriesByRegion(@Path("region") region: String): Response<List<CountryApi>>

    @GET("subregion/{subregion}")
    @Headers("Accept: application/json", "Content-Type: application/json")
    suspend fun getCountriesBySubregion(@Path("subregion") subregion: String): Response<List<CountryApi>>

    @GET("lang/{lang}")
    @Headers("Accept: application/json", "Content-Type: application/json")
    suspend fun getCountriesByLanguage(@Path("lang") lang: String): Response<List<CountryApi>>

    @GET("currency/{currency}")
    @Headers("Accept: application/json", "Content-Type: application/json")
    suspend fun getCountriesByCurrency(@Path("currency") currency: String): Response<List<CountryApi>>
}
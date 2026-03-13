package com.efundae.moviles.nivel4.ud5.reto8.ui.features.listaPaises

sealed interface CountryEvent {
    data object OnGetCountries : CountryEvent
    data object OnFilterCountriesByNameInSpanish : CountryEvent
    data class OnCambiarCampoTextField(val nombre: String) : CountryEvent
    data class OnMostrarDropDownMenu(val mostrar: Boolean) : CountryEvent
    data class OnMostrarDialogoFiltrarPorContinente(val mostrar: Boolean) : CountryEvent
    data class OnMostrarDialogoFiltrarPorRegion(val mostrar: Boolean) : CountryEvent
    data class OnMostrarDialogoFiltrarPorIdioma(val mostrar: Boolean) : CountryEvent
    data class OnMostrarDialogoFiltrarPorDivisa(val mostrar: Boolean) : CountryEvent
    data class OnFilterCountriesByContinent(val continente: String, val continenteEspanol : String) : CountryEvent
    data class OnFilterCountriesByRegion(val region : String, val regionEspanol : String) : CountryEvent
    data class OnFilterCountriesByLanguage(val idioma : String, val idiomaEspanol : String) : CountryEvent
    data class OnFilterCountriesByCurrency(val divisa : String, val divisaEspanol : String) : CountryEvent

}

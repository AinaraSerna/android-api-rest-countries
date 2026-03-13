package com.efundae.moviles.nivel4.ud5.reto8.ui.features.listaPaises

import android.annotation.SuppressLint
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.efundae.moviles.nivel4.ud5.reto8.models.CountryRepository
import com.efundae.moviles.nivel4.ud5.reto8.ui.utils.Traductor
import com.efundae.moviles.nivel4.ud5.reto8.ui.utils.listaTraduccionesDivisas
import com.efundae.moviles.nivel4.ud5.reto8.ui.utils.listaTraduccionesIdiomas
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@SuppressLint("MutableCollectionMutableState")
@HiltViewModel
class CountryViewModel @Inject constructor(
    private val repository: CountryRepository
) : ViewModel() {

    private val _listaPaises = MutableStateFlow<List<CountryUiState>>(value = emptyList())
    val listaPaises = _listaPaises.asStateFlow()

    init {
        loadCountries()
    }

    var nombreTextField by mutableStateOf(value = "")
    var tituloTopAppBar by mutableStateOf(value = "Países del mundo")
    var mostrarDropDownMenu by mutableStateOf(value = false)
    var mostrarDialogoFiltrarPorContinente by mutableStateOf(value = false)
    var mostrarDialogoFiltrarPorRegion by mutableStateOf(value = false)
    var mostrarDialogoFiltrarPorIdioma by mutableStateOf(value = false)
    var mostrarDialogoFiltrarPorDivisa by mutableStateOf(value = false)

    fun onCountryEvent(event: CountryEvent) {
        when (event) {
            is CountryEvent.OnGetCountries -> loadCountries()
            is CountryEvent.OnFilterCountriesByNameInSpanish -> filterCountriesByNameInSpanish()
            is CountryEvent.OnFilterCountriesByContinent -> filterCountriesByContinent(
                event.continente,
                event.continenteEspanol
            )

            is CountryEvent.OnFilterCountriesByRegion -> filterCountriesByRegion(
                event.region,
                event.regionEspanol
            )

            is CountryEvent.OnFilterCountriesByLanguage -> filterCountriesByLanguage(
                event.idioma,
                event.idiomaEspanol
            )

            is CountryEvent.OnFilterCountriesByCurrency -> filterCountriesByCurrency(
                event.divisa,
                event.divisaEspanol
            )

            is CountryEvent.OnCambiarCampoTextField -> nombreTextField = event.nombre
            is CountryEvent.OnMostrarDropDownMenu -> mostrarDropDownMenu = event.mostrar
            is CountryEvent.OnMostrarDialogoFiltrarPorContinente ->
                mostrarDialogoFiltrarPorContinente = event.mostrar

            is CountryEvent.OnMostrarDialogoFiltrarPorRegion ->
                mostrarDialogoFiltrarPorRegion = event.mostrar

            is CountryEvent.OnMostrarDialogoFiltrarPorIdioma ->
                mostrarDialogoFiltrarPorIdioma = event.mostrar

            is CountryEvent.OnMostrarDialogoFiltrarPorDivisa ->
                mostrarDialogoFiltrarPorDivisa = event.mostrar
        }
    }

    private fun loadCountries() {
        viewModelScope.launch {
            _listaPaises.value = repository.getAllCountries().map { it.toCountryUiState() }
            nombreTextField = ""
            tituloTopAppBar = "Países del mundo"
        }
    }

    private fun filterCountriesByNameInSpanish() {
        viewModelScope.launch {
            _listaPaises.value =
                repository.getCountryByNameInSpanish(name = nombreTextField.trim())
                    .map { it.toCountryUiState() }
            tituloTopAppBar = "Resultados de '${nombreTextField.trim()}'"
        }
    }

    private fun filterCountriesByContinent(continente: String, continenteEspanol: String) {
        viewModelScope.launch {
            _listaPaises.value = repository.getCountriesByRegion(region = continente)
                .map { it.toCountryUiState() }
            nombreTextField = ""
            tituloTopAppBar = "Países de $continenteEspanol"
        }
    }

    private fun filterCountriesByRegion(region: String, regionEspanol: String) {
        viewModelScope.launch {
            _listaPaises.value =
                repository.getCountriesBySubregion(subregion = region).map { it.toCountryUiState() }
            nombreTextField = ""
            tituloTopAppBar = "Países de $regionEspanol"
        }
    }

    private fun filterCountriesByLanguage(idioma: String, idiomaEspanol: String) {
        Traductor.traducirAIngles(texto = idioma.trim()) { trad ->
            var idiomaTraducido = ""
            listaTraduccionesIdiomas.forEach {
                if (trad == it.second && idiomaTraducido == "") idiomaTraducido = it.first
            }
            if (idiomaTraducido == "") idiomaTraducido = trad
            viewModelScope.launch {
                _listaPaises.value =
                    repository.getCountriesByLanguage(lang = idiomaTraducido.lowercase())
                        .map { it.toCountryUiState() }
                nombreTextField = ""
                tituloTopAppBar = "Países donde se habla ${idiomaEspanol.lowercase()}"
            }
        }
    }

    private fun filterCountriesByCurrency(divisa: String, divisaEspanol: String) {
        Traductor.traducirAIngles(texto = divisa.trim()) { trad ->
            var divisaTraducida =
                if (divisa.trim().lowercase() == "corona")
                    "kron"
                else if (divisa.trim().lowercase() == "rupia")
                    "rup"
                else
                    ""
            if (divisaTraducida == "") {
                listaTraduccionesDivisas.forEach {
                    if (trad == it.second && divisaTraducida == "") divisaTraducida = it.first
                }
            }
            if (divisaTraducida == "") divisaTraducida = trad
            viewModelScope.launch {
                _listaPaises.value =
                    repository.getCountriesByCurrency(currency = divisaTraducida.lowercase())
                        .map { it.toCountryUiState() }
                nombreTextField = ""
                tituloTopAppBar = "Países con la divisa ${divisaEspanol.lowercase()}"
            }
        }
    }
}

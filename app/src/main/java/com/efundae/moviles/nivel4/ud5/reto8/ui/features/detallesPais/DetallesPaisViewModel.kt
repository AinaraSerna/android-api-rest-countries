package com.efundae.moviles.nivel4.ud5.reto8.ui.features.detallesPais

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.efundae.moviles.nivel4.ud5.reto8.models.CountryRepository
import com.efundae.moviles.nivel4.ud5.reto8.ui.utils.Traductor
import com.efundae.moviles.nivel4.ud5.reto8.ui.utils.listaTraduccionesDivisas
import com.efundae.moviles.nivel4.ud5.reto8.ui.utils.listaTraduccionesIdiomas
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Locale
import kotlin.collections.component1
import kotlin.collections.component2
import kotlin.collections.emptyList
import kotlin.text.replace

@HiltViewModel
class DetallesPaisViewModel @Inject constructor(
    private val repository: CountryRepository,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {
    private val _pais = MutableStateFlow(value = CountrySpecUiState())
    val pais = _pais.asStateFlow()
    private val _paisesFronterizos = MutableStateFlow<List<String>>(value = emptyList())
    val paisesFronterizos = _paisesFronterizos.asStateFlow()
    val nombreEnEspanol = MutableStateFlow("")
    val estatusTraducido = MutableStateFlow("")
    val capitalesTraducidas = MutableStateFlow<List<String>>(value = emptyList())
    val nombreCompletoEnEspanol = MutableStateFlow("")
    val continentesTraducidos = MutableStateFlow<List<String>>(value = emptyList())
    val subregionTraducida = MutableStateFlow(value = "")
    val idiomasTraducidos = MutableStateFlow<List<String>>(value = emptyList())
    val ladoPreferenteConduccionTraducido = MutableStateFlow(value = "")
    val diaSemanaTraducido = MutableStateFlow(value = "")
    val salidaMonedas = MutableStateFlow<List<String>>(value = emptyList())

    init {
        loadCountry()
    }

    private fun loadCountry() {
        viewModelScope.launch {
            savedStateHandle.get<String>("code")?.let { code ->
                val country = repository.getCountryByCode(code).toCountrySpecUiState()
                _pais.value = country

                nombreEnEspanol.value =
                    country.translations?.get("spa")?.common ?: country.name.common
                nombreCompletoEnEspanol.value =
                    country.translations?.get("spa")?.official ?: country.name.official

                // Estatus
                country.status?.let { status ->
                    Traductor.traducirAEspanol(texto = status) { estatus ->
                        estatusTraducido.value =
                            if (estatus == "el usuario asignado") "autoasignado" else estatus.replace(
                                "-",
                                " "
                            )
                    }
                }

                // Capitales
                country.capital?.let { lista ->
                    val temporal = MutableList(lista.size) { "" }
                    var procesados = 0
                    lista.forEachIndexed { index, capital ->
                        Traductor.traducirAEspanol(texto = capital) { trad ->
                            // Eliminamos "de " o "De " al principio si el traductor lo añade
                            val tradLimpia = if (trad.startsWith("de ", ignoreCase = true)) {
                                trad.drop(3)
                            } else {
                                trad
                            }

                            temporal[index] = tradLimpia.split(" ").joinToString(" ") { p ->
                                p.replaceFirstChar {
                                    if (it.isLowerCase()) it.titlecase(Locale.ROOT) else it.toString()
                                }
                            }
                            procesados++
                            if (procesados == lista.size) capitalesTraducidas.value =
                                temporal.toList()
                        }
                    }
                }

                // Continentes
                country.continents.let { lista ->
                    val temporal = MutableList(lista.size) { "" }
                    var procesados = 0
                    lista.forEachIndexed { index, cont ->
                        Traductor.traducirAEspanol(texto = cont) { trad ->
                            val continente = if (trad.contains(
                                    other = "américa",
                                    ignoreCase = true
                                ) || trad == "Caribe"
                            )
                                "América"
                            else if (trad == "La Antártida")
                                "Antártida"
                            else
                                trad
                            temporal[index] = continente
                            procesados++
                            if (procesados == lista.size) continentesTraducidos.value =
                                temporal.toList()
                        }
                    }
                }

                // Región
                country.subregion?.let { subregion ->
                    Traductor.traducirAEspanol(texto = subregion) { trad ->
                        val region = if (trad.contains(other = "media", ignoreCase = true))
                            trad.replace("media", "central")
                        else if (trad == "Western Europe")
                            "Europa occidental"
                        else
                            trad
                        subregionTraducida.value = region
                    }
                }

                // Idiomas
                country.languages?.values?.let { lista ->
                    val temporal = MutableList(lista.size) { "" }
                    var procesados = 0
                    lista.toList().forEachIndexed { index, idioma ->
                        Traductor.traducirAEspanol(texto = idioma) { trad ->
                            var traduccion = ""
                            listaTraduccionesIdiomas.forEach {
                                if (trad.lowercase() == it.first && traduccion == "") traduccion = it.second
                            }
                            temporal[index] = if (traduccion == "") trad else traduccion
                            procesados++
                            if (procesados == lista.size) idiomasTraducidos.value =
                                temporal.toList()
                        }
                    }
                }

                // Monedas
                country.currencies?.let { currencies ->
                    val entries = currencies.entries.toList()
                    val temporal = MutableList(entries.size) { "" }
                    var procesados = 0
                    entries.forEachIndexed { index, (cod, mon) ->
                        Traductor.traducirAEspanol(texto = mon.name) { trad ->
                            var monedaTraducida = ""
                            listaTraduccionesDivisas.forEach {
                                if (trad == it.first) monedaTraducida = it.second
                            }
                            temporal[index] =
                                "$cod - ${if (monedaTraducida == "") trad else monedaTraducida} (${mon.symbol})"
                            procesados++
                            if (procesados == entries.size) salidaMonedas.value = temporal.toList()
                        }
                    }
                }

                // Lado conducción e inicio semana
                country.car?.side?.let { lado ->
                    Traductor.traducirAEspanol(texto = lado) {
                        ladoPreferenteConduccionTraducido.value = it
                    }
                }
                country.startOfWeek?.let { dia ->
                    Traductor.traducirAEspanol(texto = dia) { diaSemanaTraducido.value = it }
                }

                // Fronteras
                country.borders?.let { codes ->
                    _paisesFronterizos.value = codes.map { borderCode ->
                        val borderCountry = repository.getCountryByCode(borderCode)
                        borderCountry.translations?.get("spa")?.common ?: borderCountry.name.common
                    }
                }
            }
        }
    }
}

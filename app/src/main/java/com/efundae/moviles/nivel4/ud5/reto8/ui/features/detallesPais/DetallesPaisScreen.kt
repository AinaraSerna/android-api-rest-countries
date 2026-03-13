package com.efundae.moviles.nivel4.ud5.reto8.ui.features.detallesPais

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.efundae.moviles.nivel4.ud5.reto8.ui.composables.LineaDetallesPais
import com.efundae.moviles.nivel4.ud5.reto8.ui.composables.TituloSeccionDetallesPais
import com.efundae.moviles.nivel4.ud5.reto8.ui.composables.topappbar.TopAppBarDetallesPais
import com.efundae.moviles.nivel4.ud5.reto8.ui.utils.booleanATexto
import com.efundae.moviles.nivel4.ud5.reto8.ui.utils.idiomaPorCodigo
import com.efundae.moviles.nivel4.ud5.reto8.ui.utils.numerosConPuntos
import kotlin.math.round

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun DetallesPaisScreen(
    paisUiState: CountrySpecUiState,
    onIrAtras: () -> Unit,
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
    paisesFronterizos: List<String>,
    nombreEnEspanol: String,
    nombreCompletoEnEspanol: String,
    continentesTraducidos: List<String>,
    salidaMonedas: List<String>,
    estatusTraducido: String,
    capitalesTraducidas: List<String>,
    subregionTraducida: String,
    idiomasTraducidos: List<String>,
    ladoPreferenteConduccionTraducido: String,
    diaSemanaTraducido: String
) {
    val uriHandler = LocalUriHandler.current
    val scrollState = rememberScrollState()

    Scaffold(
        topBar = {
            TopAppBarDetallesPais(
                onIrAtras = onIrAtras,
                isDarkTheme = isDarkTheme,
                onThemeChange = onThemeChange,
                titulo = "Información de $nombreEnEspanol"
            )
        }) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(scrollState),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                modifier = Modifier
                    .padding(20.dp)
                    .animateContentSize(),
                elevation = CardDefaults.elevatedCardElevation(
                    defaultElevation = 8.dp
                ),
                colors = CardDefaults.elevatedCardColors(
                    containerColor = MaterialTheme.colorScheme.inversePrimary
                ),
                shape = MaterialTheme.shapes.small
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        GlideImage(
                            model = paisUiState.flags.png,
                            contentDescription = "Bandera de ${paisUiState.name.common}",
                            modifier = Modifier
                                .size(60.dp)
                                .padding(end = 12.dp)
                        )
                        Text(
                            text = nombreEnEspanol,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.ExtraBold
                        )
                    }
                    TituloSeccionDetallesPais("Cabecera")
                    LineaDetallesPais(
                        campo = "Nombre oficial: ",
                        valor = nombreCompletoEnEspanol
                    )
                    LineaDetallesPais(
                        campo = "Bandera: ",
                        valor = paisUiState.flags.png,
                        modifier = Modifier.clickable {
                            uriHandler.openUri(paisUiState.flags.png)
                        })
                    if (paisUiState.coatOfArms?.png != null) {
                        LineaDetallesPais(
                            campo = "Escudo: ",
                            valor = paisUiState.coatOfArms.png,
                            modifier = Modifier.clickable {
                                uriHandler.openUri(paisUiState.coatOfArms.png)
                            })
                    }
                    if (paisUiState.flag != null) {
                        LineaDetallesPais(
                            campo = "Emoji de bandera: ",
                            valor = paisUiState.flag
                        )
                    }

                    TituloSeccionDetallesPais("Información general")
                    LineaDetallesPais(
                        campo = "Códigos: ",
                        valor = "${paisUiState.cca2} - ${paisUiState.cca3}"
                    )
                    if (paisUiState.status != null) {
                        LineaDetallesPais(
                            campo = "Estatus: ",
                            valor = estatusTraducido
                        )
                    }
                    if (paisUiState.independent != null) {
                        LineaDetallesPais(
                            campo = "Independiente: ",
                            valor = booleanATexto(paisUiState.independent)
                        )
                    }
                    if (paisUiState.unMember != null) {
                        LineaDetallesPais(
                            campo = "Miembro de ONU: ",
                            valor = booleanATexto(paisUiState.unMember)
                        )
                    }
                    if (paisUiState.altSpellings != null) {
                        LineaDetallesPais(
                            campo = "Nombres alternativos: "
                        )
                        paisUiState.altSpellings.forEach { nombre ->
                            LineaDetallesPais(
                                campo = "\t· ",
                                valor = nombre
                            )
                        }
                    }
                    TituloSeccionDetallesPais("Geografía")
                    if (paisUiState.capital != null) {
                        LineaDetallesPais(
                            campo = "Capital" + if (paisUiState.capital.size > 1) "es: " else ": ",
                            valor = capitalesTraducidas.joinToString()
                        )
                    }
                    LineaDetallesPais(
                        campo = "Continente" + if (continentesTraducidos.size > 1) "s: " else ": ",
                        valor = continentesTraducidos.joinToString()
                    )
                    if (paisUiState.subregion != null) {
                        LineaDetallesPais(
                            campo = "Región: ",
                            valor = subregionTraducida
                        )
                    }
                    if (paisesFronterizos.isNotEmpty()) {
                        LineaDetallesPais(
                            campo = "Países fronterizos: ",
                            valor = paisesFronterizos.joinToString()
                        )
                    }
                    if (paisUiState.area != null) {
                        LineaDetallesPais(
                            campo = "Área: ",
                            valor = numerosConPuntos(paisUiState.area) + " km²"
                        )
                    }
                    if (paisUiState.latlng != null) {
                        LineaDetallesPais(
                            campo = "Coordenadas: ",
                            valor = paisUiState.latlng.joinToString { round(x = it).toString() }
                        )
                    }
                    if (paisUiState.capitalInfo?.latlng != null) {
                        LineaDetallesPais(
                            campo = "Coordenadas capital: ",
                            valor = paisUiState.capitalInfo.latlng.joinToString { round(x = it).toString() }
                        )
                    }
                    if (paisUiState.landlocked != null) {
                        LineaDetallesPais(
                            campo = "Con salida al mar: ",
                            valor = booleanATexto(!paisUiState.landlocked)
                        )
                    }

                    TituloSeccionDetallesPais("Demografía y cultura")
                    LineaDetallesPais(
                        campo = "Población: ",
                        valor = numerosConPuntos(paisUiState.population) + " habitantes"
                    )
                    if (paisUiState.area != null && paisUiState.population != 0L) {
                        LineaDetallesPais(
                            campo = "Densidad de población: ",
                            valor = "${round(x = paisUiState.population / paisUiState.area)} hab. / km²"
                        )
                    }
                    if (paisUiState.demonyms != null) {
                        LineaDetallesPais(campo = "Gentilicios: ")
                        paisUiState.demonyms.forEach { (codIdioma, gentilicios) ->
                            LineaDetallesPais(
                                campo = "· ${idiomaPorCodigo(codIdioma)}: ",
                                valor = gentilicios.m + " - " + gentilicios.f
                            )
                        }
                    }
                    if (paisUiState.gini != null) {
                        LineaDetallesPais(campo = "Índice de Gini: ")
                        paisUiState.gini.forEach { (year, indice) ->
                            LineaDetallesPais(
                                campo = " · $year: ",
                                valor = indice.toString()
                            )
                        }
                    }
                    if (paisUiState.languages != null) {
                        LineaDetallesPais(
                            campo = "Idioma" + if (idiomasTraducidos.size > 1) "s: " else ": ",
                            valor = idiomasTraducidos.joinToString()
                        )
                    }
                    if (paisUiState.name.nativeName != null) {
                        LineaDetallesPais(campo = "Nombre oficial en idiomas oficiales: ")
                        paisUiState.name.nativeName.forEach { (codIdioma, nombre) ->
                            LineaDetallesPais(
                                campo = "· ${idiomaPorCodigo(codIdioma)}: ",
                                valor = nombre.official
                            )
                        }
                    }
                    TituloSeccionDetallesPais("Economía y comunicaciones")
                    if (paisUiState.currencies != null) {
                        LineaDetallesPais(
                            campo = "Divisa" + if (salidaMonedas.size > 1) "s: " else ": ",
                            valor = salidaMonedas.joinToString()
                        )
                    }
                    if (paisUiState.tld != null) {
                        LineaDetallesPais(
                            campo = "Dominios (TLD): ",
                            valor = paisUiState.tld.joinToString()
                        )
                    }
                    if (paisUiState.idd != null && paisUiState.idd.root != null && paisUiState.idd.root != "" && paisUiState.idd.suffixes != null) {
                        if (paisUiState.idd.suffixes.size in 1..4) {
                            LineaDetallesPais(
                                campo = "Prefijo numérico: ",
                                valor = paisUiState.idd.root + paisUiState.idd.suffixes.first()
                            )
                        }
                        else {
                            LineaDetallesPais(
                                campo = "Prefijo numérico: ",
                                valor = paisUiState.idd.root
                            )
                        }
                    }
                    LineaDetallesPais(
                        campo = "Husos horarios: ",
                        valor = paisUiState.timezones.joinToString()
                    )
                    if (paisUiState.car != null) {
                        LineaDetallesPais(campo = "Conducción: ")
                        if (paisUiState.car.signs != null && paisUiState.car.signs.first() != "") {
                            LineaDetallesPais(
                                campo = "\t· Distintivo matrícula: ",
                                valor = paisUiState.car.signs.joinToString()
                            )
                        }
                        if (paisUiState.car.side != null) {
                            LineaDetallesPais(
                                campo = "\t· Lado preferente: ",
                                valor = ladoPreferenteConduccionTraducido
                            )
                        }
                    }
                    if (paisUiState.fifa != null || paisUiState.cioc != null) {
                        TituloSeccionDetallesPais("Deportes")
                        if (paisUiState.fifa != null) {
                            LineaDetallesPais(campo = "FIFA: ", valor = paisUiState.fifa)
                        }
                        if (paisUiState.cioc != null) {
                            LineaDetallesPais(
                                campo = "JJ.OO. (CIOC): ",
                                valor = paisUiState.cioc
                            )
                        }
                    }
                    TituloSeccionDetallesPais("Otros detalles")
                    if (paisUiState.startOfWeek != null) {
                        LineaDetallesPais(
                            campo = "Primer día de la semana: ",
                            valor = diaSemanaTraducido
                        )
                    }
                    if (paisUiState.maps != null) {
                        LineaDetallesPais(
                            campo = "Google Maps: ",
                            valor = paisUiState.maps.googleMaps,
                            modifier = Modifier.clickable { uriHandler.openUri(paisUiState.maps.googleMaps) }
                        )
                        LineaDetallesPais(
                            campo = "OpenStreetMaps: ",
                            valor = paisUiState.maps.openStreetMaps,
                            modifier = Modifier.clickable { uriHandler.openUri(paisUiState.maps.openStreetMaps) }
                        )
                    }
                    if (paisUiState.postalCode != null && paisUiState.postalCode.format != null && paisUiState.postalCode.regex != null) {
                        LineaDetallesPais(campo = "Código postal: ")
                        LineaDetallesPais(
                            campo = "\t· Formato: ",
                            valor = paisUiState.postalCode.format
                        )
                        LineaDetallesPais(
                            campo = "\t· Expresión regular: ",
                            valor = paisUiState.postalCode.regex
                        )
                    }
                    if (paisUiState.translations != null) {
                        TituloSeccionDetallesPais("Nombre del país en distintos idiomas")
                        paisUiState.translations.forEach { (codIdioma, traduccion) ->
                            LineaDetallesPais(
                                campo = "· ${idiomaPorCodigo(codIdioma)}: ",
                                valor = "${traduccion.common} - ${traduccion.official}"
                            )
                        }
                    }
                }
            }
        }
    }
}

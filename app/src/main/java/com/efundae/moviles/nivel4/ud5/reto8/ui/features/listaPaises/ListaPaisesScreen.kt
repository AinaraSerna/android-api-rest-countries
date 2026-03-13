package com.efundae.moviles.nivel4.ud5.reto8.ui.features.listaPaises

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FabPosition
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.efundae.moviles.nivel4.ud5.reto8.ui.composables.MiBotonFlotante
import com.efundae.moviles.nivel4.ud5.reto8.ui.composables.dialogos.DialogoFiltrarPorContinente
import com.efundae.moviles.nivel4.ud5.reto8.ui.composables.dialogos.DialogoFiltrarPorDivisa
import com.efundae.moviles.nivel4.ud5.reto8.ui.composables.dialogos.DialogoFiltrarPorIdioma
import com.efundae.moviles.nivel4.ud5.reto8.ui.composables.dialogos.DialogoFiltrarPorRegion
import com.efundae.moviles.nivel4.ud5.reto8.ui.composables.topappbar.TopAppBarListaPaises

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun ListaPaisesScreen(
    onIrADetallesPais: (String) -> Unit,
    listaPaises: List<CountryUiState>,
    onThemeChange: (Boolean) -> Unit,
    isDarkTheme: Boolean,
    onCountryEvent: (CountryEvent) -> Unit,
    valorNombreTextField: String,
    tituloTopAppBar: String,
    mostrarDropDownMenu: Boolean,
    mostrarDialogoFiltrarPorContinente: Boolean,
    mostrarDialogoFiltrarPorRegion: Boolean,
    mostrarDialogoFiltrarPorIdioma: Boolean,
    mostrarDialogoFiltrarPorDivisa: Boolean,
) {
    val cs = rememberCoroutineScope()
    val lazyListState = rememberLazyListState()
    val primeroVisible by remember {
        derivedStateOf { lazyListState.firstVisibleItemIndex == 0 }
    }
    if (mostrarDialogoFiltrarPorContinente) {
        DialogoFiltrarPorContinente(
            onCountryEvent = onCountryEvent
        )
    }
    if (mostrarDialogoFiltrarPorRegion) {
        DialogoFiltrarPorRegion(
            onCountryEvent = onCountryEvent
        )
    }
    if (mostrarDialogoFiltrarPorIdioma) {
        DialogoFiltrarPorIdioma(
            onCountryEvent = onCountryEvent
        )
    }
    if (mostrarDialogoFiltrarPorDivisa) {
        DialogoFiltrarPorDivisa(
            onCountryEvent = onCountryEvent
        )
    }
    Scaffold(
        topBar = {
            TopAppBarListaPaises(
                isDarkTheme = isDarkTheme,
                onThemeChange = onThemeChange,
                onCountryEvent = onCountryEvent,
                titulo = tituloTopAppBar,
                mostrarDropDownMenu = mostrarDropDownMenu,
                valorNombreTextField = valorNombreTextField,
            )
        },
        floatingActionButton = {
            if (!primeroVisible) {
                MiBotonFlotante(cs, lazyListState)
            }
        },
        floatingActionButtonPosition = FabPosition.End
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Spacer(Modifier.size(12.dp))
            LazyColumn(state = lazyListState) {
                items(listaPaises) { pais ->
                    val nombrePaisEnEspanol =
                        pais.translations?.get("spa")?.common ?: pais.nameUiState.common
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp, horizontal = 2.dp),
                        onClick = { onIrADetallesPais(pais.cca2) },
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        elevation = CardDefaults.elevatedCardElevation(
                            defaultElevation = 6.dp, pressedElevation = 12.dp
                        ),
                        border = BorderStroke(
                            width = 1.dp, color = MaterialTheme.colorScheme.primary
                        ),
                        shape = MaterialTheme.shapes.small
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            GlideImage(
                                model = pais.flagsUiState.png,
                                contentDescription = "Bandera de ${pais.nameUiState.common}",
                                modifier = Modifier.size(60.dp)
                            )
                            Spacer(Modifier.size(16.dp))
                            Text(
                                text = "${pais.cca2} - $nombrePaisEnEspanol", fontSize = 20.sp
                            )
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ListaPaisesScreenPreview() {
    ListaPaisesScreen(
        onIrADetallesPais = {},
        listaPaises = listOf(
            CountryUiState(
                nameUiState = NameUiState(
                    common = "Spain", official = "Reino de España", nativeNameUiState = mapOf(
                        "spa" to NativeNameUiState(
                            official = "Reino de España", common = "España"
                        ), "cat" to NativeNameUiState(
                            official = "Reino d'Espanya", common = "Espanya"
                        ), "eng" to NativeNameUiState(
                            official = "Kingdom of Spain", common = "Spain"
                        )
                    )
                ), flagsUiState = FlagsUiState(
                    png = "https://flagcdn.com/w320/es.png",
                    svg = "https://flagcdn.com/es.svg",
                    alt = "Bandera de España"
                ), cca2 = "ES"
            ), CountryUiState(
                nameUiState = NameUiState(
                    common = "France", official = "French Republic", nativeNameUiState = mapOf(
                        "fra" to NativeNameUiState(
                            official = "République française", common = "France"
                        ), "eng" to NativeNameUiState(
                            official = "French Republic", common = "France"
                        )
                    )
                ),

                flagsUiState = FlagsUiState(
                    png = "https://flagcdn.com/w320/fr.png",
                    svg = "https://flagcdn.com/fr.svg",
                    alt = "Bandera de Francia"
                ), cca2 = "FR"
            )
        ),
        onThemeChange = {},
        isDarkTheme = true,
        onCountryEvent = {},
        valorNombreTextField = "",
        tituloTopAppBar = "Lista de países",
        mostrarDropDownMenu = false,
        mostrarDialogoFiltrarPorContinente = false,
        mostrarDialogoFiltrarPorRegion = false,
        mostrarDialogoFiltrarPorIdioma = false,
        mostrarDialogoFiltrarPorDivisa = false
    )
}

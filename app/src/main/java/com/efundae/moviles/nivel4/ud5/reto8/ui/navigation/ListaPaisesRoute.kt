package com.efundae.moviles.nivel4.ud5.reto8.ui.navigation

import androidx.compose.runtime.getValue
import androidx.compose.runtime.collectAsState
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.efundae.moviles.nivel4.ud5.reto8.ui.features.listaPaises.CountryViewModel
import com.efundae.moviles.nivel4.ud5.reto8.ui.features.listaPaises.ListaPaisesScreen
import kotlinx.serialization.Serializable

@Serializable
data object ListaPaisesRoute

fun NavGraphBuilder.listaPaisesDestination(
    onIrADetallesPais: (String) -> Unit,
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit
) {
    composable<ListaPaisesRoute> {
        val countryVM = hiltViewModel<CountryViewModel>()
        val listaPaises by countryVM.listaPaises.collectAsState()

        ListaPaisesScreen(
            onIrADetallesPais = onIrADetallesPais,
            listaPaises = listaPaises,
            onCountryEvent = countryVM::onCountryEvent,
            isDarkTheme = isDarkTheme,
            onThemeChange = onThemeChange,
            valorNombreTextField = countryVM.nombreTextField,
            tituloTopAppBar = countryVM.tituloTopAppBar,
            mostrarDropDownMenu = countryVM.mostrarDropDownMenu,
            mostrarDialogoFiltrarPorContinente = countryVM.mostrarDialogoFiltrarPorContinente,
            mostrarDialogoFiltrarPorRegion = countryVM.mostrarDialogoFiltrarPorRegion,
            mostrarDialogoFiltrarPorIdioma = countryVM.mostrarDialogoFiltrarPorIdioma,
            mostrarDialogoFiltrarPorDivisa = countryVM.mostrarDialogoFiltrarPorDivisa
        )
    }
}
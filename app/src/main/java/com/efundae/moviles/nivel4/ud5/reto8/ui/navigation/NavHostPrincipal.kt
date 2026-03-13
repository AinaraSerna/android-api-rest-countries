package com.efundae.moviles.nivel4.ud5.reto8.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import com.efundae.moviles.nivel4.ud5.reto8.ui.features.listaPaises.CountryViewModel
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

@Composable
fun NavHostPrincipal(
    navController: NavHostController,
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = ListaPaisesRoute
    ) {
        listaPaisesDestination(
            onIrADetallesPais = { code ->
                navController.navigate(route = DetallesPaisRoute(code))
            },
            isDarkTheme = isDarkTheme,
            onThemeChange = onThemeChange,
        )
        detallesPaisDestination(
            onIrAtras = { navController.popBackStack() },
            isDarkTheme = isDarkTheme,
            onThemeChange = onThemeChange
        )
    }
}
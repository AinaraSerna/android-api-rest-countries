package com.efundae.moviles.nivel4.ud5.reto8.ui.views

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.rememberNavController
import com.efundae.moviles.nivel4.ud5.reto8.ui.features.settings.SettingsViewModel
import com.efundae.moviles.nivel4.ud5.reto8.ui.features.listaPaises.CountryViewModel
import com.efundae.moviles.nivel4.ud5.reto8.ui.navigation.NavHostPrincipal
import com.efundae.moviles.nivel4.ud5.reto8.ui.theme.ApiRestRetrofitTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val navController = rememberNavController()
            val settingsViewModel: SettingsViewModel = hiltViewModel()
            val isDarkTheme by settingsViewModel.isDarkTheme.collectAsState()
            ApiRestRetrofitTheme(darkTheme = isDarkTheme) {
                NavHostPrincipal(
                    navController = navController,
                    isDarkTheme = isDarkTheme,
                    onThemeChange = { settingsViewModel.setTheme(it) }
                )
            }
        }
    }
}

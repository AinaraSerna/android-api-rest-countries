package com.efundae.moviles.nivel4.ud5.reto8.ui.composables.topappbar

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarDetallesPais(
    onThemeChange: (Boolean) -> Unit,
    onIrAtras: () -> Unit,
    isDarkTheme: Boolean,
    titulo: String
) {
    TopAppBar(
        title = {
            Text(
                text = titulo,
                color = MaterialTheme.colorScheme.onPrimary,
                style = MaterialTheme.typography.titleMedium
            )
        },
        navigationIcon = {
            IconButton(
                onClick = onIrAtras,
                content = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver a la lista de países",
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            )
        },
        actions = {
            IconButton(
                onClick = { onThemeChange(!isDarkTheme) },
                content = {
                    Icon(
                        imageVector = if (isDarkTheme) Icons.Filled.DarkMode else Icons.Filled.LightMode,
                        contentDescription = "Cambiar tema",
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    )
}

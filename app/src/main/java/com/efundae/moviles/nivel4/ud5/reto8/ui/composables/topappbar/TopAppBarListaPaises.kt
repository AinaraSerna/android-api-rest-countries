package com.efundae.moviles.nivel4.ud5.reto8.ui.composables.topappbar

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.efundae.moviles.nivel4.ud5.reto8.ui.composables.DropDownMenuFiltrarPaises
import com.efundae.moviles.nivel4.ud5.reto8.ui.features.listaPaises.CountryEvent


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarListaPaises(
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
    onCountryEvent: (CountryEvent) -> Unit = {},
    titulo: String = "",
    mostrarDropDownMenu: Boolean,
    valorNombreTextField: String,
) {
    val (mostrarBuscador, onMostrarBuscador) = rememberSaveable {
        mutableStateOf(value = false)
    }
    TopAppBar(
        title = {
            if (mostrarBuscador) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextField(
                        value = valorNombreTextField,
                        onValueChange = { onCountryEvent(CountryEvent.OnCambiarCampoTextField(nombre = it)) },
                        label = { Text(text = "Buscar país") },
                        placeholder = { Text(text = "Alemania, España, etc.") },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.LocationOn,
                                contentDescription = "Buscar país",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        singleLine = true
                    )
                    Spacer(Modifier.size(10.dp))
                    IconButton(
                        onClick = {
                            onCountryEvent(CountryEvent.OnFilterCountriesByNameInSpanish)
                            onMostrarBuscador(false)
                        },
                        content = {
                            Icon(
                                imageVector = Icons.Filled.Search,
                                contentDescription = "Buscar país"
                            )
                        },
                        colors = IconButtonDefaults.iconButtonColors(
                            contentColor = MaterialTheme.colorScheme.onPrimary,
                        ),
                        enabled = valorNombreTextField.isNotEmpty()
                    )
                }
            } else {
                Text(
                    text = titulo,
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        },
        navigationIcon = {
            IconButton(
                onClick = {
                    onMostrarBuscador(false)
                    onCountryEvent(CountryEvent.OnGetCountries)
                },
                content = {
                    Icon(
                        imageVector = Icons.Filled.Home,
                        contentDescription = "Volver a la lista de países",
                        tint = MaterialTheme.colorScheme.onPrimary
                    )
                }
            )
        },
        actions = {
            if (!mostrarBuscador) {
                IconButton(
                    onClick = { onMostrarBuscador(true) },
                    content = {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = "Buscar países",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                )
                IconButton(
                    onClick = { onThemeChange(!isDarkTheme) },
                    content = {
                        Icon(
                            imageVector = if (isDarkTheme) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                            contentDescription = "Cambiar tema"
                        )
                    },
                    colors = IconButtonDefaults.iconButtonColors(
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                )
                IconButton(
                    onClick = { onCountryEvent(CountryEvent.OnMostrarDropDownMenu(mostrar = true)) },
                    content = {
                        Icon(
                            imageVector = Icons.Filled.MoreVert,
                            contentDescription = "Más opciones",
                            tint = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                )
                DropDownMenuFiltrarPaises(
                    expanded = mostrarDropDownMenu,
                    onDismissRequest = { onCountryEvent(CountryEvent.OnMostrarDropDownMenu(mostrar = false)) },
                    onMostrarDialogoFiltrarPorContinente = {
                        onCountryEvent(CountryEvent.OnMostrarDialogoFiltrarPorContinente(mostrar = it))
                    },
                    onMostrarDialogoFiltrarPorRegion = {
                        onCountryEvent(CountryEvent.OnMostrarDialogoFiltrarPorRegion(mostrar = it))
                    },
                    onMostrarDialogoFiltrarPorIdioma = {
                        onCountryEvent(CountryEvent.OnMostrarDialogoFiltrarPorIdioma(mostrar = it))
                    },
                    onMostrarDialogoFiltrarPorDivisa = {
                        onCountryEvent(CountryEvent.OnMostrarDialogoFiltrarPorDivisa(mostrar = it))
                    }
                )
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary
        )
    )
}

@Preview(showBackground = true)
@Composable
fun TopAppBarListaPaisesPreview() {
    TopAppBarListaPaises(
        isDarkTheme = false,
        onThemeChange = {},
        titulo = "Lista de países",
        mostrarDropDownMenu = false,
        valorNombreTextField = "",
    )
}

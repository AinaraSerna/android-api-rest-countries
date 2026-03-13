package com.efundae.moviles.nivel4.ud5.reto8.ui.composables

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Place
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.efundae.moviles.nivel4.ud5.reto8.data.OpcionesDropDownMenu

@Composable
fun DropDownMenuFiltrarPaises(
    expanded: Boolean,
    onDismissRequest: () -> Unit,
    onMostrarDialogoFiltrarPorContinente: (Boolean) -> Unit,
    onMostrarDialogoFiltrarPorRegion: (Boolean) -> Unit,
    onMostrarDialogoFiltrarPorIdioma: (Boolean) -> Unit,
    onMostrarDialogoFiltrarPorDivisa: (Boolean) -> Unit
) {
    DropdownMenu(
        expanded = expanded,
        onDismissRequest = onDismissRequest,
    ) {
        val opciones = listOf(
            OpcionesDropDownMenu(
                icon = Icons.Filled.Public,
                titulo = "Filtrar por continente",
                accion = { onMostrarDialogoFiltrarPorContinente(true) }
            ),
            OpcionesDropDownMenu(
                icon = Icons.Filled.Place,
                titulo = "Filtrar por región",
                accion = { onMostrarDialogoFiltrarPorRegion(true) }
            ),
            OpcionesDropDownMenu(
                icon = Icons.Filled.Language,
                titulo = "Filtrar por idioma",
                accion = { onMostrarDialogoFiltrarPorIdioma(true) }
            ),
            OpcionesDropDownMenu(
                icon = Icons.Filled.CurrencyExchange,
                titulo = "Filtrar por moneda",
                accion = { onMostrarDialogoFiltrarPorDivisa(true) }
            )
        )
        opciones.forEach { opcion ->
            DropdownMenuItem(
                leadingIcon = {
                    Icon(
                        imageVector = opcion.icon,
                        contentDescription = opcion.titulo
                    )
                },
                text = { Text(text = opcion.titulo) },
                onClick = {
                    opcion.accion()
                    onDismissRequest()
                }
            )
        }
    }
}
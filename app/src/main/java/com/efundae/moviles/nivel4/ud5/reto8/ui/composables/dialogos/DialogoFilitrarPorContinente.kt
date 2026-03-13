package com.efundae.moviles.nivel4.ud5.reto8.ui.composables.dialogos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.efundae.moviles.nivel4.ud5.reto8.ui.features.listaPaises.CountryEvent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DialogoFiltrarPorContinente(
    onCountryEvent: (CountryEvent) -> Unit
) {
    val listaContinentes = listOf(
        "africa" to "África",
        "americas" to "América",
        "asia" to "Asia",
        "europe" to "Europa",
        "oceania" to "Oceanía",
        "antarctic" to "Antártida"
    )
    val (opcionSeleccionada, onOpcionSeleccionada) = rememberSaveable {
        mutableStateOf(value = listaContinentes[0])
    }
    AlertDialog(
        onDismissRequest = { onCountryEvent(CountryEvent.OnMostrarDialogoFiltrarPorContinente(mostrar = false)) },
        title = {
            Text(
                text = "Filtrar por continente",
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold
            )
        },
        text = {
            Column(Modifier.selectableGroup()) {
                listaContinentes.forEach {
                    Row(
                        Modifier
                            .fillMaxWidth()
                            .selectable(
                                selected = (it == opcionSeleccionada),
                                onClick = { onOpcionSeleccionada(it) },
                                role = Role.RadioButton
                            )
                            .padding(5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            modifier = Modifier.padding(end = 8.dp),
                            selected = it == opcionSeleccionada,
                            onClick = null
                        )
                        Text(text = it.second, fontSize = 20.sp)
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                onCountryEvent(
                    CountryEvent.OnFilterCountriesByContinent(
                        continente = opcionSeleccionada.first,
                        continenteEspanol = opcionSeleccionada.second
                    )
                )
                onCountryEvent(CountryEvent.OnMostrarDialogoFiltrarPorContinente(mostrar = false))
            }) {
                Text(text = "Confirmar")
            }
        },
        dismissButton = {
            TextButton(onClick = {
                onCountryEvent(CountryEvent.OnMostrarDialogoFiltrarPorContinente(mostrar = false))
            }) {
                Text(text = "Cancelar")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun DialogoFiltrarPorContinentePreview() {
    DialogoFiltrarPorContinente(
        onCountryEvent = {}
    )
}
package com.efundae.moviles.nivel4.ud5.reto8.ui.composables.dialogos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CurrencyExchange
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextFieldDefaults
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

@Composable
fun DialogoFiltrarPorDivisa(onCountryEvent: (CountryEvent) -> Unit) {
    val listaDivisas = listOf(
        "dollar" to "Dólar",
        "euro" to "Euro",
        "pound" to "Libra",
        "yuan" to "Yuan",
        "yen" to "Yen",
        "dinar" to "Dinar",
        "rup" to "Rupia",
        "ruble" to "Rublo",
        "franc" to "Franco",
        "won" to "Won",
        "peso" to "Peso",
        "real" to "Real",
        "rand" to "Rand",
        "rial" to "Rial",
        "dirham" to "Dirham",
        "shekel" to "Shekel",
        "otra" to "Otra"
    )
    val verticalScrollState = rememberScrollState()
    val (opcionSeleccionada, onOpcionSeleccionada) = rememberSaveable {
        mutableStateOf(value = listaDivisas.first())
    }
    val (valorTextField, onValorTextField) = rememberSaveable {
        mutableStateOf(value = "")
    }
    AlertDialog(
        onDismissRequest = { onCountryEvent(CountryEvent.OnMostrarDialogoFiltrarPorDivisa(false)) },
        title = {
            Text(
                text = "Filtrar por divisa",
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold
            )
        },
        text = {
            Column(Modifier
                .selectableGroup()
                .verticalScroll(verticalScrollState)) {
                listaDivisas.forEach {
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
                if (opcionSeleccionada == listaDivisas.last()) {
                    OutlinedTextField(
                        modifier = Modifier.padding(top = 5.dp),
                        value = valorTextField,
                        onValueChange = onValorTextField,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.CurrencyExchange,
                                contentDescription = "Icono de edición",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            unfocusedIndicatorColor = MaterialTheme.colorScheme.primary
                        ),
                        label = { Text("Divisa") },
                        placeholder = { Text("Lira, corona, florín, etc.") }
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (opcionSeleccionada != listaDivisas.last()) {
                        onCountryEvent(
                            CountryEvent.OnFilterCountriesByCurrency(
                                divisa = opcionSeleccionada.first,
                                divisaEspanol = opcionSeleccionada.second
                            )
                        )
                    } else {
                        onCountryEvent(
                            CountryEvent.OnFilterCountriesByCurrency(
                                divisa = valorTextField,
                                divisaEspanol = valorTextField
                            )
                        )
                    }
                    onCountryEvent(CountryEvent.OnMostrarDialogoFiltrarPorDivisa(mostrar = false))
                },
                enabled =
                    opcionSeleccionada != listaDivisas.last() || valorTextField.isNotEmpty()
            ) {
                Text("Confirmar")
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    onCountryEvent(
                        CountryEvent.OnMostrarDialogoFiltrarPorDivisa(
                            false
                        )
                    )
                }
            ) {
                Text("Cancelar")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun DialogoFiltrarPorDivisaPreview() {
    DialogoFiltrarPorDivisa(onCountryEvent = {})
}
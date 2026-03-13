package com.efundae.moviles.nivel4.ud5.reto8.ui.composables.dialogos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Language
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DialogoFiltrarPorIdioma(onCountryEvent: (CountryEvent) -> Unit) {
    val listaIdiomas = listOf(
        "english" to "Inglés",
        "spanish" to "Español",
        "portuguese" to "Portugués",
        "chinese" to "Chino",
        "arabic" to "Árabe",
        "russian" to "Ruso",
        "french" to "Francés",
        "dutch" to "Neerlandés",
        "german" to "Alemán",
        "italian" to "Italiano",
        "otros" to "Otros"
    )
    val (opcionSeleccionada, onOpcionSeleccionada) = rememberSaveable {
        mutableStateOf(value = listaIdiomas.first())
    }
    val (valorTextField, onValorTextField) = rememberSaveable {
        mutableStateOf(value = "")
    }

    AlertDialog(
        onDismissRequest = { onCountryEvent(CountryEvent.OnMostrarDialogoFiltrarPorIdioma(mostrar = false)) },
        title = {
            Text(
                text = "Filtrar por idioma",
                color = MaterialTheme.colorScheme.onPrimaryContainer,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold
            )
        },
        text = {
            Column(Modifier.selectableGroup()) {
                listaIdiomas.forEach {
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
                if (opcionSeleccionada == listaIdiomas.last()) {
                    OutlinedTextField(
                        modifier = Modifier.padding(top = 5.dp),
                        value = valorTextField,
                        onValueChange = onValorTextField,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Filled.Language,
                                contentDescription = "Icono de edición",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        colors = TextFieldDefaults.colors(
                            focusedIndicatorColor = MaterialTheme.colorScheme.onPrimaryContainer,
                            unfocusedIndicatorColor = MaterialTheme.colorScheme.primary
                        ),
                        label = { Text("Idioma") },
                        placeholder = { Text("Turco, japonés, tamil, etc.") }
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (opcionSeleccionada != listaIdiomas.last()) {
                        onCountryEvent(
                            CountryEvent.OnFilterCountriesByLanguage(
                                idioma = opcionSeleccionada.first,
                                idiomaEspanol = opcionSeleccionada.second
                            )
                        )
                    } else {
                        onCountryEvent(
                            CountryEvent.OnFilterCountriesByLanguage(
                                idioma = valorTextField, idiomaEspanol = valorTextField
                            )
                        )
                    }
                    onCountryEvent(CountryEvent.OnMostrarDialogoFiltrarPorIdioma(mostrar = false))
                },
                enabled = opcionSeleccionada != listaIdiomas.last() || valorTextField.isNotEmpty()
            ) {
                Text("Confirmar")
            }
        },
        dismissButton = {
            TextButton(
                onClick = { onCountryEvent(CountryEvent.OnMostrarDialogoFiltrarPorIdioma(false)) }
            ) {
                Text("Cancelar")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun DialogoFiltrarPorIdiomaPreview() {
    DialogoFiltrarPorIdioma(
        onCountryEvent = {}
    )
}
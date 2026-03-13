package com.efundae.moviles.nivel4.ud5.reto8.ui.composables.dialogos

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.verticalScroll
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
fun DialogoFiltrarPorRegion(onCountryEvent: (CountryEvent) -> Unit) {
    val listaRegionesAfrica = listOf(
        "northern africa" to "África del Norte",
        "southern africa" to "África del Sur",
        "western africa" to "África Occidental",
        "eastern africa" to "África Oriental",
        "middle africa" to "África Central",
    )
    val listaRegionesAmerica = listOf(
        "north america" to "América del Norte",
        "south america" to "América del Sur",
        "central america" to "América Central",
        "caribbean" to "Caribe",
    )
    val listaRegionesAsia = listOf(
        "southern asia" to "Asia del Sur",
        "western asia" to "Asia Occidental",
        "eastern asia" to "Asia Oriental",
        "central asia" to "Asia Central",
        "south-eastern asia" to "Asia del Sur Este",
    )
    val listaRegionesEuropa = listOf(
        "northern europe" to "Europa del Norte",
        "southern europe" to "Europa del Sur",
        "western europe" to "Europa Occidental",
        "eastern europe" to "Europa Oriental",
        "central europe" to "Europa Central",
        "southeast europe" to "Europa del Sur Este",
    )
    val listaRegionesOceania = listOf(
        "australia and new zealand" to "Australia y Nueva Zelanda",
        "melanesia" to "Melanesia",
        "micronesia" to "Micronesia",
        "polynesia" to "Polinesia",
    )
    val (opcionSeleccionada, onOpcionSeleccionada) = rememberSaveable {
        mutableStateOf(value = listaRegionesAfrica[0])
    }
    val scrollState = rememberScrollState()
    AlertDialog(
        onDismissRequest = { onCountryEvent(CountryEvent.OnMostrarDialogoFiltrarPorRegion(mostrar = false)) },
        title = {
            Text(
                text = "Filtrar por región",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
        },
        text = {
            Column(
                Modifier
                    .selectableGroup()
                    .verticalScroll(scrollState)
            ) {
                Column {
                    Text(
                        modifier = Modifier.padding(top = 8.dp),
                        text = "África",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 20.sp
                    )
                    listaRegionesAfrica.forEach { region ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = (region == opcionSeleccionada),
                                    onClick = { onOpcionSeleccionada(region) },
                                    role = Role.RadioButton
                                )
                                .padding(5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                modifier = Modifier.padding(end = 8.dp),
                                selected = region == opcionSeleccionada,
                                onClick = null
                            )
                            Text(text = region.second, fontSize = 20.sp)
                        }
                    }
                    Text(
                        modifier = Modifier.padding(top = 8.dp),
                        text = "América",
                        color = MaterialTheme.colorScheme.primary,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 20.sp
                    )
                    listaRegionesAmerica.forEach { region ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = (region == opcionSeleccionada),
                                    onClick = { onOpcionSeleccionada(region) },
                                    role = Role.RadioButton
                                )
                                .padding(5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                modifier = Modifier.padding(end = 8.dp),
                                selected = region == opcionSeleccionada,
                                onClick = null
                            )
                            Text(text = region.second, fontSize = 20.sp)
                        }
                    }
                    Text(
                        modifier = Modifier.padding(top = 8.dp),
                        text = "Asia",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary,
                        fontSize = 20.sp
                    )
                    listaRegionesAsia.forEach { region ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = (region == opcionSeleccionada),
                                    onClick = { onOpcionSeleccionada(region) },
                                    role = Role.RadioButton
                                )
                                .padding(5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                modifier = Modifier.padding(end = 8.dp),
                                selected = region == opcionSeleccionada,
                                onClick = null
                            )
                            Text(text = region.second, fontSize = 20.sp)
                        }
                    }
                    Text(
                        modifier = Modifier.padding(top = 8.dp),
                        text = "Europa",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary,
                        fontSize = 20.sp
                    )
                    listaRegionesEuropa.forEach { region ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = (region == opcionSeleccionada),
                                    onClick = { onOpcionSeleccionada(region) },
                                    role = Role.RadioButton
                                )
                                .padding(5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                modifier = Modifier.padding(end = 8.dp),
                                selected = region == opcionSeleccionada,
                                onClick = null
                            )
                            Text(text = region.second, fontSize = 20.sp)
                        }
                    }
                    Text(
                        modifier = Modifier.padding(top = 8.dp),
                        text = "Oceanía",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary,
                        fontSize = 20.sp
                    )
                    listaRegionesOceania.forEach { region ->
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .selectable(
                                    selected = (region == opcionSeleccionada),
                                    onClick = { onOpcionSeleccionada(region) },
                                    role = Role.RadioButton
                                )
                                .padding(5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                modifier = Modifier.padding(end = 8.dp),
                                selected = region == opcionSeleccionada,
                                onClick = null
                            )
                            Text(text = region.second, fontSize = 20.sp)
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                onCountryEvent(CountryEvent.OnMostrarDialogoFiltrarPorRegion(mostrar = false))
                onCountryEvent(
                    CountryEvent.OnFilterCountriesByRegion(
                        region = opcionSeleccionada.first, regionEspanol = opcionSeleccionada.second
                    )
                )
            }) {
                Text(text = "Confirmar")
            }
        },
        dismissButton = {
            TextButton(onClick = {
                onCountryEvent(
                    CountryEvent.OnMostrarDialogoFiltrarPorRegion(mostrar = false)
                )
            }) {
                Text(text = "Cancelar")
            }
        }
    )
}

@Preview(showBackground = true)
@Composable
fun DialogoFiltrarPorRegionPreview() {
    DialogoFiltrarPorRegion(
        onCountryEvent = {}
    )
}
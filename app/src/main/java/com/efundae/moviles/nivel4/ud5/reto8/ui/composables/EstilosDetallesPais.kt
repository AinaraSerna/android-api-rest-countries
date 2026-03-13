package com.efundae.moviles.nivel4.ud5.reto8.ui.composables

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp

@Composable
fun TituloSeccionDetallesPais(titulo: String) {
    Text(
        text = titulo,
        style = MaterialTheme.typography.titleLarge,
        fontWeight = FontWeight.ExtraBold,
        color = MaterialTheme.colorScheme.primary,
        modifier = Modifier.padding(top = 10.dp, bottom = 4.dp)
    )
}

@Composable
fun LineaDetallesPais(modifier: Modifier = Modifier, campo: String, valor: String = "") {
    Text(
        text = estiloLineaDetallesPais(campo, valor),
        style = MaterialTheme.typography.bodyMedium,
        modifier = modifier.then(other =  Modifier.padding(vertical = 2.dp))
    )
}

@Composable
fun estiloLineaDetallesPais(campo: String, valor: String = "", fontWeight: FontWeight = FontWeight.SemiBold): AnnotatedString {
    return buildAnnotatedString {
        withStyle(
            style = SpanStyle(
                fontWeight = fontWeight
            ),
            block = {
                append(campo)
            }
        )
        withStyle(
            style = SpanStyle(
                fontStyle = FontStyle.Italic
            ),
            block = {
                append(valor)
            }
        )
    }
}
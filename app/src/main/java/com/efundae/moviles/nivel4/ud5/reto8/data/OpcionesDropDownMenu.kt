package com.efundae.moviles.nivel4.ud5.reto8.data

import androidx.compose.ui.graphics.vector.ImageVector

data class OpcionesDropDownMenu(
    val icon: ImageVector,
    val titulo: String,
    val accion: () -> Unit
)

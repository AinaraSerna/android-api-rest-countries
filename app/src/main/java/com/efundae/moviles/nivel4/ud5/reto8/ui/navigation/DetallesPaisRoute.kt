package com.efundae.moviles.nivel4.ud5.reto8.ui.navigation

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import com.efundae.moviles.nivel4.ud5.reto8.ui.features.detallesPais.DetallesPaisScreen
import com.efundae.moviles.nivel4.ud5.reto8.ui.features.detallesPais.DetallesPaisViewModel
import kotlinx.serialization.Serializable

@Serializable
data class DetallesPaisRoute(val code: String)

fun NavGraphBuilder.detallesPaisDestination(
    onIrAtras: () -> Unit,
    isDarkTheme: Boolean,
    onThemeChange: (Boolean) -> Unit,
) {
    composable<DetallesPaisRoute> {
        val detallesPaisVM = hiltViewModel<DetallesPaisViewModel>()
        val paisUiState by detallesPaisVM.pais.collectAsState()
        val paisesFronterizos by detallesPaisVM.paisesFronterizos.collectAsState()
        DetallesPaisScreen(
            paisUiState = paisUiState,
            onIrAtras = onIrAtras,
            isDarkTheme = isDarkTheme,
            onThemeChange = onThemeChange,
            paisesFronterizos = paisesFronterizos,
            nombreEnEspanol = detallesPaisVM.nombreEnEspanol.value,
            nombreCompletoEnEspanol = detallesPaisVM.nombreCompletoEnEspanol.value,
            continentesTraducidos = detallesPaisVM.continentesTraducidos.value,
            salidaMonedas = detallesPaisVM.salidaMonedas.value,
            estatusTraducido = detallesPaisVM.estatusTraducido.value,
            capitalesTraducidas = detallesPaisVM.capitalesTraducidas.value,
            subregionTraducida = detallesPaisVM.subregionTraducida.value,
            idiomasTraducidos = detallesPaisVM.idiomasTraducidos.value,
            ladoPreferenteConduccionTraducido = detallesPaisVM.ladoPreferenteConduccionTraducido.value,
            diaSemanaTraducido = detallesPaisVM.diaSemanaTraducido.value
        )
    }
}

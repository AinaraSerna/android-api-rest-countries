package com.efundae.moviles.nivel4.ud5.reto8.ui.composables

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowUpward
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

@Composable
fun MiBotonFlotante(cs: CoroutineScope, lazyListState: LazyListState) {
    FloatingActionButton(
        modifier = Modifier.size(70.dp),
        onClick = { cs.launch { lazyListState.animateScrollToItem(index = 0) } },
        containerColor = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        elevation = FloatingActionButtonDefaults.elevation(
            defaultElevation = 16.dp,
            pressedElevation = 32.dp
        ),
        shape = MaterialTheme.shapes.large
    ) {
        Icon(
            modifier = Modifier.size(30.dp),
            imageVector = Icons.Filled.ArrowUpward,
            contentDescription = "Volver al principio"
        )
    }
}
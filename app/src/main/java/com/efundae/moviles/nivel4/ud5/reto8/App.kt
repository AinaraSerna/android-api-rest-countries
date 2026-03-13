package com.efundae.moviles.nivel4.ud5.reto8

import android.app.Application
import com.efundae.moviles.nivel4.ud5.reto8.ui.utils.Traductor
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class App : Application() {
    override fun onCreate() {
        super.onCreate()
        // Inicializamos el traductor al arrancar la app
        Traductor.prepararTraductor()
    }
}

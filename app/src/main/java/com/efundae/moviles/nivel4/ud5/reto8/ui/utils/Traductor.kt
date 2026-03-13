package com.efundae.moviles.nivel4.ud5.reto8.ui.utils

import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.TranslatorOptions

/**
 * Objeto para gestionar traducciones usando ML Kit de Google.
 */
object Traductor {

    // Opciones para Inglés -> Español
    private val optionsENES = TranslatorOptions.Builder()
        .setSourceLanguage(TranslateLanguage.ENGLISH)
        .setTargetLanguage(TranslateLanguage.SPANISH)
        .build()
    private val englishSpanishTranslator = Translation.getClient(optionsENES)

    // Opciones para Español -> Inglés
    private val optionsESEN = TranslatorOptions.Builder()
        .setSourceLanguage(TranslateLanguage.SPANISH)
        .setTargetLanguage(TranslateLanguage.ENGLISH)
        .build()
    private val spanishEnglishTranslator = Translation.getClient(optionsESEN)

    // Condiciones de descarga (requiere WiFi para no gastar datos)
    private val conditions = DownloadConditions.Builder()
        .requireWifi()
        .build()

    /**
     * Descarga los modelos de idioma si es necesario. 
     * Conviene llamarlo al iniciar la aplicación.
     */
    fun prepararTraductor(onCompletado: () -> Unit = {}) {
        // Descargamos el modelo Inglés-Español y luego el Español-Inglés
        englishSpanishTranslator.downloadModelIfNeeded(conditions)
            .addOnSuccessListener {
                spanishEnglishTranslator.downloadModelIfNeeded(conditions)
                    .addOnSuccessListener {
                        onCompletado()
                    }
            }
    }

    /**
     * Traduce un texto de Inglés a Español.
     * @param texto El texto original en inglés.
     * @param resultado Callback que recibe el texto traducido.
     */
    fun traducirAEspanol(texto: String, resultado: (String) -> Unit) {
        englishSpanishTranslator.translate(texto)
            .addOnSuccessListener { translation ->
                resultado(translation)
            }
            .addOnFailureListener {
                resultado(texto)
            }
    }

    /**
     * Traduce un texto de Español a Inglés.
     * @param texto El texto original en español.
     * @param resultado Callback que recibe el texto traducido.
     */
    fun traducirAIngles(texto: String, resultado: (String) -> Unit) {
        spanishEnglishTranslator.translate(texto)
            .addOnSuccessListener { translation ->
                resultado(translation)
            }
            .addOnFailureListener {
                resultado(texto)
            }
    }
}

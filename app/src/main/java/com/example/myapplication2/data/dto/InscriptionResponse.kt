package com.example.myapplication2.data.dto

import com.google.gson.annotations.SerializedName

/**
 * Respuesta del servidor para una inscripción.
 * Incluye campos denormalizados (nombres) para facilitar la visualización en la UI.
 */
data class InscriptionResponse(
    @SerializedName("id") val id: Long,
    @SerializedName("usuarioId") val usuarioId: Long,
    @SerializedName("claseId") val claseId: Long,
    @SerializedName("estado") val estado: String,
    @SerializedName("fechaInscripcion") val fechaInscripcion: String, // ISO String
    
    // Campos extra que vienen en el JSON del logcat
    @SerializedName("claseNombre") val claseNombre: String? = null,
    @SerializedName("coachNombre") val coachNombre: String? = null,
    @SerializedName("fechaHora") val fechaHora: String? = null
)

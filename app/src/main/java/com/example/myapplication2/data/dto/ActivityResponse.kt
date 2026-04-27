package com.example.myapplication2.data.dto

import com.google.gson.annotations.SerializedName

/**
 * Modelo de respuesta para las actividades desde la API.
 */
data class ActivityResponse(
    @SerializedName("id") val id: Long,
    @SerializedName("nombre") val nombre: String,
    @SerializedName("descripcion") val descripcion: String?
)
package com.example.myapplication2.data.dto

import com.google.gson.annotations.SerializedName

data class ClassResponse(
    @SerializedName("id") val id: Long,
    @SerializedName("actividadId") val actividadId: Long,
    @SerializedName("actividadNombre") val actividadNombre: String,
    @SerializedName("descripcion") val descripcion: String?,
    @SerializedName("fechaHora") val fechaHora: String, // ISO String
    @SerializedName("aforoMaximo") val aforoMaximo: Int,
    @SerializedName("coachId") val coachId: Long,
    @SerializedName("coachNombre") val coachNombre: String
)
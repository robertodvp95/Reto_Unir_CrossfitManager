package com.example.myapplication2.data.dto

/**
 * Data Transfer Object para la Clase.
 *  incluye detalles de texto para que la UI pueda mostrarlos directamente.
 */
data class ClassDTO(
    val id: Long = 0,
    val aforoMaximo: Int,
    val descripcion: String? = null,
    val fechaHora: Long,
    val coachId: Long,
    val actividadId: Long,
    val nombreCoach: String = "",
    val nombreActividad: String = "",
    val estaReservada: Boolean = false
)
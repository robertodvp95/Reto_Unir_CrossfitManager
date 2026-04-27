package com.example.myapplication2.data.dto

import com.example.myapplication2.data.local.entities.EstadoInscripcion

/**
 * Data Transfer Object para la Inscripción.
 */
data class InscriptionDTO(
    val id: Long = 0,
    val estado: EstadoInscripcion,
    val fechaInscripcion: Long,
    val claseId: Long,
    val usuarioId: Long,
    
    // Campos denormalizados opcionales para visualización rápida
    val nombreClase: String = "",
    val nombreUsuario: String = "",
    val nombreCoach: String = "",
    val fechaHoraClase: String = ""
)

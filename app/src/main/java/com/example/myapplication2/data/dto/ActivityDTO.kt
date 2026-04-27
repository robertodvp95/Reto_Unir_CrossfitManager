package com.example.myapplication2.data.dto

/**
 * Data Transfer Object para el Usuario.
 * Se utiliza para mover datos entre el repositorio y la UI.
 */
data class ActivityDTO(
    val id: Long = 0,
    val nombre: String,
    val descripcion: String?
)
package com.example.myapplication2.data.dto

import com.example.myapplication2.data.local.entities.EstadoCuota
import com.example.myapplication2.data.local.entities.RolUsuario
import com.example.myapplication2.data.local.entities.SexoUsuario

/**
 * Data Transfer Object para el Usuario.
 * Se utiliza para mover datos entre el repositorio y la UI.
 */
data class UserDTO(
    val id: Long = 0,
    val email: String,
    val nombre: String,
    val rol: RolUsuario,
    val estadoCuota: EstadoCuota,
    val telefono: String?,
    val sexo: SexoUsuario?,
    val fechaAlta: Long
)

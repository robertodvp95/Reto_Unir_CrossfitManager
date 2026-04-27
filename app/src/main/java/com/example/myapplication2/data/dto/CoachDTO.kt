package com.example.myapplication2.data.dto


data class CoachDTO(
    val id: Long = 0,
    val nombre: String,
    val certificaciones: String? = null,
    val descripcion: String? = null,
    val email: String? = null,
    val telefono: String? = null
)

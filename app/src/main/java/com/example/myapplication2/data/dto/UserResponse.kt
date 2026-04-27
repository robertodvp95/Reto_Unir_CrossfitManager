package com.example.myapplication2.data.dto

data class UserResponse(
    val id: Long,
    val email: String,
    val nombre: String,
    val rol: String,
    val estadoCuota: String,
    val fechaAlta: String, // Recibimos el String de Spring Boot
    val telefono: String?,
    val sexo: String?
)
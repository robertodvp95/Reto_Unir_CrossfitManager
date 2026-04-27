package com.example.myapplication2.data.dto

import com.google.gson.annotations.SerializedName


/**
 * Representa la respuesta del servidor tras un registro exitoso.
 * Refleja la estructura exacta del JSON recibido.
 */
data class RegisterResponse(
    @SerializedName("id") val id: Long,

    @SerializedName("nombre") val nombre: String,

    @SerializedName("email") val email: String,

    @SerializedName("estadoCuota") val estadoCuota: String,

    @SerializedName("rol") val rol: String,

    @SerializedName("fechaAlta") val fechaAlta: String,

    @SerializedName("telefono") val telefono: String?,

    @SerializedName("sexo") val sexo: String?
)
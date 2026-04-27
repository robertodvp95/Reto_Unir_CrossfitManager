package com.example.myapplication2.data.dto

import com.google.gson.annotations.SerializedName

data class LoginResponse(
    @SerializedName("token")
    val token: String,

    @SerializedName("usuario") // Nombre exacto del JSON
    val user: UserResponse     // Nombre que usaremos en Kotlin (Senior Style)
)
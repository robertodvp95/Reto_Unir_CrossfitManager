package com.example.myapplication2.data.dto

import com.google.gson.annotations.SerializedName

data class InscriptionRequest(
    @SerializedName("usuarioId") val usuarioId: Long,
    @SerializedName("claseId") val claseId: Long
)
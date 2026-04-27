package com.example.myapplication2.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "coach")
data class CoachEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val nombre: String,
    val certificaciones: String? = null,
    val descripcion: String? = null,
    val email: String? = null,
    val telefono: String? = null
)

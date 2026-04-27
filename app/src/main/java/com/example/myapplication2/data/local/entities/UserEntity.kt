package com.example.myapplication2.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Entidad que representa la tabla "usuario" en la base de datos.
 * estado_cuota
 *
 */
@Entity(
    tableName = "usuario",
    indices = [Index(value = ["email"], unique = true)]
)
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,

    @ColumnInfo(name = "email")
    val email: String,

    @ColumnInfo(name = "estado_cuota")
    val estadoCuota: EstadoCuota,

    @ColumnInfo(name = "fecha_alta")
    val fechaAlta: Long,

    @ColumnInfo(name = "nombre")
    val nombre: String,

    @ColumnInfo(name = "password_hash")
    val passwordHash: String,

    @ColumnInfo(name = "rol")
    val rol: RolUsuario,

    @ColumnInfo(name = "sexo")
    val sexo: SexoUsuario?,

    @ColumnInfo(name = "telefono")
    val telefono: String?
)

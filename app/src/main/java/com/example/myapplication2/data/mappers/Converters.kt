package com.example.myapplication2.data.mappers

import androidx.room.TypeConverter
import com.example.myapplication2.data.local.entities.EstadoCuota
import com.example.myapplication2.data.local.entities.EstadoInscripcion
import com.example.myapplication2.data.local.entities.RolUsuario
import com.example.myapplication2.data.local.entities.SexoUsuario

/**
 * Clase para convertir tipos complejos (como Enums) a tipos que SQLite entienda.
 */
class Converters {

    // --- Convertidores para EstadoCuota ---
    @TypeConverter
    fun fromEstadoCuota(value: EstadoCuota): String = value.name

    @TypeConverter
    fun toEstadoCuota(value: String): EstadoCuota = EstadoCuota.valueOf(value)

    // --- Convertidores para RolUsuario ---
    @TypeConverter
    fun fromRolUsuario(value: RolUsuario): String = value.name

    @TypeConverter
    fun toRolUsuario(value: String): RolUsuario = RolUsuario.valueOf(value)

    // --- Convertidores para SexoUsuario ---
    @TypeConverter
    fun fromSexoUsuario(value: SexoUsuario?): String? = value?.name

    @TypeConverter
    fun toSexoUsuario(value: String?): SexoUsuario? {
        return value?.let { SexoUsuario.valueOf(it) }
    }

    // --- Convertidores para EstadoInscripcion ---
    @TypeConverter
    fun fromEstadoInscripcion(value: EstadoInscripcion): String = value.name

    @TypeConverter
    fun toEstadoInscripcion(value: String): EstadoInscripcion = EstadoInscripcion.valueOf(value)
}

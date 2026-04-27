package com.example.myapplication2.data.mappers

import com.example.myapplication2.data.dto.ActivityDTO
import com.example.myapplication2.data.dto.ActivityResponse
import com.example.myapplication2.data.dto.ClassDTO
import com.example.myapplication2.data.dto.ClassResponse
import com.example.myapplication2.data.dto.CoachDTO
import com.example.myapplication2.data.dto.InscriptionDTO
import com.example.myapplication2.data.dto.InscriptionResponse
import com.example.myapplication2.data.dto.RegisterResponse
import com.example.myapplication2.data.dto.UserDTO
import com.example.myapplication2.data.dto.UserResponse
import com.example.myapplication2.data.local.entities.ActivityEntity
import com.example.myapplication2.data.local.entities.ClassEntity
import com.example.myapplication2.data.local.entities.CoachEntity
import com.example.myapplication2.data.local.entities.EstadoCuota
import com.example.myapplication2.data.local.entities.EstadoInscripcion
import com.example.myapplication2.data.local.entities.InscriptionEntity
import com.example.myapplication2.data.local.entities.RolUsuario
import com.example.myapplication2.data.local.entities.SexoUsuario
import com.example.myapplication2.data.local.entities.UserEntity
import java.time.OffsetDateTime

/**
 * Mapeadores para Usuario
 */
fun UserEntity.toDto(): UserDTO {
    return UserDTO(
        id = this.id,
        email = this.email,
        nombre = this.nombre,
        rol = this.rol,
        estadoCuota = this.estadoCuota,
        telefono = this.telefono,
        sexo = this.sexo,
        fechaAlta = this.fechaAlta
    )
}

fun UserDTO.toEntity(passwordHash: String = ""): UserEntity {
    return UserEntity(
        id = this.id,
        email = this.email,
        nombre = this.nombre,
        rol = this.rol,
        estadoCuota = this.estadoCuota,
        telefono = this.telefono,
        sexo = this.sexo,
        fechaAlta = this.fechaAlta,
        // Usamos el parámetro que entra en la función
        passwordHash = passwordHash
    )
}

fun UserResponse.toDomainDto(): UserDTO {
    return UserDTO(
        id = this.id, email = this.email, nombre = this.nombre, rol = try {
            RolUsuario.valueOf(this.rol.uppercase())
        } catch (e: Exception) {
            RolUsuario.USER
        }, estadoCuota = try {
            EstadoCuota.valueOf(this.estadoCuota.uppercase())
        } catch (e: Exception) {
            EstadoCuota.INACTIVA
        }, telefono = this.telefono, sexo = this.sexo?.let {
            try {
                SexoUsuario.valueOf(it.uppercase())
            } catch (e: Exception) {
                null
            }
        }, fechaAlta = try {
            OffsetDateTime.parse(this.fechaAlta).toInstant().toEpochMilli()
        } catch (e: Exception) {
            System.currentTimeMillis()
        }
    )
}

/**
 * Mapeador para la respuesta de Registro (Estructura plana del backend)
 */
fun RegisterResponse.toDomainDto(): UserDTO {
    return UserDTO(
        id = this.id, email = this.email, nombre = this.nombre, rol = try {
            RolUsuario.valueOf(this.rol.uppercase())
        } catch (e: Exception) {
            RolUsuario.USER
        }, estadoCuota = try {
            EstadoCuota.valueOf(this.estadoCuota.uppercase())
        } catch (e: Exception) {
            EstadoCuota.INACTIVA
        }, telefono = this.telefono, sexo = this.sexo?.let {
            try {
                SexoUsuario.valueOf(it.uppercase())
            } catch (e: Exception) {
                null
            }
        }, fechaAlta = try {
            OffsetDateTime.parse(this.fechaAlta).toInstant().toEpochMilli()
        } catch (e: Exception) {
            System.currentTimeMillis()
        }
    )
}

/**
 * Mapeadores para Actividad
 */
fun ActivityEntity.toDto(): ActivityDTO {
    return ActivityDTO(id = this.id, nombre = this.nombre, descripcion = this.descripcion ?: "")
}

fun ActivityDTO.toEntity(): ActivityEntity {
    return ActivityEntity(id = this.id, nombre = this.nombre, descripcion = this.descripcion)
}

fun ActivityResponse.toDto(): ActivityDTO {
    return ActivityDTO(
        id = this.id, nombre = this.nombre, descripcion = this.descripcion ?: ""
    )
}

/**
 * Mapeadores para Entrenador (Coach)
 */
fun CoachEntity.toDto(): CoachDTO {
    return CoachDTO(
        id = this.id,
        nombre = this.nombre,
        certificaciones = this.certificaciones,
        descripcion = this.descripcion,
        email = this.email,
        telefono = this.telefono
    )
}

fun CoachDTO.toEntity(): CoachEntity {
    return CoachEntity(
        id = this.id,
        nombre = this.nombre,
        certificaciones = this.certificaciones,
        descripcion = this.descripcion,
        email = this.email,
        telefono = this.telefono
    )
}

/**
 * Mapeadores para Clase
 */
fun ClassEntity.toDto(): ClassDTO {
    return ClassDTO(
        id = this.id,
        aforoMaximo = this.aforoMaximo,
        descripcion = this.descripcion,
        fechaHora = this.fechaHora,
        coachId = this.coachId,
        actividadId = this.actividadId
    )
}

fun ClassDTO.toEntity(): ClassEntity {
    return ClassEntity(
        id = this.id,
        aforoMaximo = this.aforoMaximo,
        descripcion = this.descripcion,
        fechaHora = this.fechaHora,
        coachId = this.coachId,
        actividadId = this.actividadId
    )
}

fun ClassResponse.toDto(): ClassDTO {
    return ClassDTO(
        id = this.id,
        aforoMaximo = this.aforoMaximo,
        descripcion = this.descripcion ?: "",
        coachId = this.coachId,
        actividadId = this.actividadId,
        fechaHora = try {
            OffsetDateTime.parse(this.fechaHora).toInstant().toEpochMilli()
        } catch (e: Exception) {
            System.currentTimeMillis()
        }
    )
}

/**
 * Mapeadores para Inscripción
 */
fun InscriptionEntity.toDto(): InscriptionDTO {
    return InscriptionDTO(
        id = this.id,
        estado = this.estado,
        fechaInscripcion = this.fechaInscripcion,
        claseId = this.claseId,
        usuarioId = this.usuarioId
    )
}

fun InscriptionDTO.toEntity(): InscriptionEntity {
    return InscriptionEntity(
        id = this.id,
        estado = this.estado,
        fechaInscripcion = this.fechaInscripcion,
        claseId = this.claseId,
        usuarioId = this.usuarioId
    )
}

fun InscriptionResponse.toDto(): InscriptionDTO {
    return InscriptionDTO(
        id = this.id,
        estado = try {
            EstadoInscripcion.valueOf(this.estado.uppercase())
        } catch (e: Exception) {
            EstadoInscripcion.INSCRITO
        },
        claseId = this.claseId,
        usuarioId = this.usuarioId,
        fechaInscripcion = try {
            OffsetDateTime.parse(this.fechaInscripcion).toInstant().toEpochMilli()
        } catch (e: Exception) {
            System.currentTimeMillis()
        },
        nombreClase = this.claseNombre ?: "",
        nombreCoach = this.coachNombre ?: "",
        fechaHoraClase = this.fechaHora ?: "",
        nombreUsuario = ""
    )
}

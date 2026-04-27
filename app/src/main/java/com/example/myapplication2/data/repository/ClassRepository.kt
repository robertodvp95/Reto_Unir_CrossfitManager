package com.example.myapplication2.data.repository

import com.example.myapplication2.data.dto.ClassDTO
import com.example.myapplication2.data.local.dao.ActivityDAO
import com.example.myapplication2.data.local.dao.ClassDAO
import com.example.myapplication2.data.local.dao.CoachDAO
import com.example.myapplication2.data.local.dao.InscriptionDAO
import com.example.myapplication2.data.local.entities.ActivityEntity
import com.example.myapplication2.data.local.entities.CoachEntity
import com.example.myapplication2.data.mappers.toDto
import com.example.myapplication2.data.mappers.toEntity
import com.example.myapplication2.data.remote.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Repositorio de Clases: Gestiona la sincronización de horarios, coaches y actividades.
 */
class ClassRepository(
    private val classDAO: ClassDAO,
    private val activityDAO: ActivityDAO,
    private val coachDAO: CoachDAO,
    private val inscriptionDAO: InscriptionDAO, // Añadido para cruzar estados
    private val api: ApiService
) {

    /**
     * Sincroniza las clases desde la API y recompone las entidades relacionadas en Room.
     * Sigue el patrón Offline-First: API -> Room.
     */
    suspend fun sincronizarClases(): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            val respuesta = api.obtenerClases()
            if (respuesta.isSuccessful && respuesta.body() != null) {
                val clasesNube = respuesta.body()!!

                clasesNube.forEach { response ->
                    // 1. Recomponer Actividad (Si no existe, se crea)
                    activityDAO.insertarActividad(
                        ActivityEntity(
                            id = response.actividadId,
                            nombre = response.actividadNombre,
                            descripcion = ""
                        )
                    )

                    // 2. Recomponer Coach
                    coachDAO.insertarCoach(
                        CoachEntity(
                            id = response.coachId,
                            nombre = response.coachNombre,
                            certificaciones = "",
                            descripcion = "",
                            email = "",
                            telefono = ""
                        )
                    )

                    // 3. Persistir Clase
                    val dto = response.toDto()
                    classDAO.insertarClase(dto.toEntity())
                }
                Result.success(Unit)
            } else {
                Result.failure(Exception("Error al conectar con el servidor"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Obtiene las clases de Room y les inyecta el estado de inscripción del usuario.
     * Esta es la función que consume el UserViewModel para refrescar la UI.
     */
    suspend fun obtenerTodasClases(): List<ClassDTO> = withContext(Dispatchers.IO) {
        classDAO.obtenerTodasClasesConNombres()
    }

    /**
     * Obtiene las clases de Room y les inyecta el estado de inscripción del usuario.
     */
    suspend fun obtenerClasesConEstado(usuarioId: Long): List<ClassDTO> =
        withContext(Dispatchers.IO) {
            // 1. Obtenemos todas las clases de la base de datos
            val clasesLocal = classDAO.obtenerTodasClasesConNombres()

            // 2. Obtenemos los IDs de las clases donde el usuario está inscrito
            val idsInscritos = inscriptionDAO.obtenerInscripcionesPorUsuario(usuarioId)
                .map { it.claseId }
                .toSet()

            // 3. Devolvemos los DTOs actualizados
            clasesLocal.map { claseDto ->
                claseDto.copy(estaReservada = idsInscritos.contains(claseDto.id))
            }
        }
}
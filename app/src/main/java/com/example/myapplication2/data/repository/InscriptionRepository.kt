package com.example.myapplication2.data.repository

import com.example.myapplication2.data.dto.InscriptionDTO
import com.example.myapplication2.data.dto.InscriptionRequest
import com.example.myapplication2.data.local.dao.InscriptionDAO
import com.example.myapplication2.data.mappers.toDto
import com.example.myapplication2.data.mappers.toEntity
import com.example.myapplication2.data.remote.ApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Repositorio encargado de gestionar las inscripciones.
 * Implementa el patrón Offline-First: Sincroniza con la API y persiste en Room.
 */
class InscriptionRepository(
    private val inscriptionDAO: InscriptionDAO, private val api: ApiService
) {

    /**
     * Sincroniza todas las inscripciones del usuario desde la API y las guarda en Room.
     * Este proceso asegura que el estado de las clases (reservada o no) sea correcto localmente.
     */
    suspend fun sincronizarInscripciones(usuarioId: Long): Result<Unit> =
        withContext(Dispatchers.IO) {
            try {
                val respuesta = api.obtenerInscripcionesUsuario(usuarioId)

                if (respuesta.isSuccessful && respuesta.body() != null) {
                    val inscripcionesRemotas = respuesta.body()!!

                    // 1. Convertir respuestas de red a DTOs y luego a Entities
                    val entities = inscripcionesRemotas.map { response ->
                        response.toDto().toEntity()
                    }

                    // 2. Persistencia atómica: Limpiamos las antiguas y guardamos las nuevas
                    // Nota: Se recomienda tener un método en el DAO que haga esto en una @Transaction
                    inscriptionDAO.borrarInscripcionesPorUsuario(usuarioId)
                    inscriptionDAO.insertarListaInscripciones(entities)
                    Result.success(Unit)
                } else {
                    Result.failure(Exception("Error al obtener inscripciones del servidor"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }

    /**
     * Recupera las inscripciones directamente de la base de datos local.
     */
    suspend fun obtenerInscripcionesPorUsuarioLocal(usuarioId: Long): List<InscriptionDTO> =
        withContext(Dispatchers.IO) {
            inscriptionDAO.obtenerInscripcionesPorUsuario(usuarioId).map { it.toDto() }
        }

    // Inscribimos usuario a la clase por API y persistimos en local
    suspend fun inscribirUsuarioAClase(
        claseId: Long, usuarioId: Long
    ): Result<InscriptionDTO> = withContext(Dispatchers.IO) {
        try {
            // El request usa @SerializedName("usuarioId") y "claseId" coincidiendo con la web
            val request = InscriptionRequest(usuarioId = usuarioId, claseId = claseId)
            val respuesta = api.inscribirUsuario(request)

            if (respuesta.isSuccessful && respuesta.body() != null) {
                val dto = respuesta.body()!!.toDto()

                // PERSISTENCIA: Guardamos en local para que la UI se entere al instante
                inscriptionDAO.insertarInscripcion(dto.toEntity())

                Result.success(dto)
            } else {
                // Capturamos el error 500 para debug
                val errorMsg = respuesta.errorBody()?.string() ?: "Error desconocido"
                val errorBody = respuesta.errorBody()?.string()
                // Este print aparecerá en el Logcat
                println("DEBUG_BACKEND_ERROR: $errorMsg | Body: $errorBody")
                Result.failure(Exception("Error 500 del servidor: $errorBody"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    // EL METODO REALIZA UN PUT EN BACKEND, ESPERA EL ID DE LA INSCRIPCION QUE QUEREMOS MODIFICAR.


    suspend fun cancelarInscripcionUsuarioAClase(
        inscripcionId: Long
    ): Result<Unit> = withContext(Dispatchers.IO) {
        try {
            // Nota: Requiere ID Inscripcion para cancelar
            val respuesta = api.cancelarInscripcion(inscripcionId)
            // CANCELAMOS POR ID INSCRIPCION, CONFIRMAR EN DBVEAVER
            if (respuesta.isSuccessful) {
                // Sincronización local: Eliminamos la inscripción de la base de datos
                // Se utiliza el método del DAO que filtra por clase y usuario
                inscriptionDAO.eliminarInscripcion(inscripcionId)

                Result.success(Unit)
            } else {
                Result.failure(Exception("Error al cancelar la inscripción en el servidor"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
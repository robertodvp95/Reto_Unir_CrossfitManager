package com.example.myapplication2.data.repository
import com.example.myapplication2.data.dto.ActivityDTO
import com.example.myapplication2.data.local.dao.ActivityDAO
import com.example.myapplication2.data.mappers.toDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext


/**
 * Repositorio de Actividades.
 *
 * Nota de Arquitectura: Las actividades se persisten en Room de forma indirecta
 * durante la sincronización de clases. Este repositorio gestiona la lectura
 * para la UI.
 */
class ActivityRepository(
    private val activityDAO: ActivityDAO
) {

    /**
     * Recupera la lista completa de actividades disponibles en la base de datos local.
     * Se utiliza para mostrar el catálogo en popups y selectores.
     */
    suspend fun obtenerActividadesLocal(): List<ActivityDTO> = withContext(Dispatchers.IO) {
        try {
            activityDAO.obtenerTodasActividades().map { it.toDto() }
        } catch (e: Exception) {
            emptyList()
        }
    }

    /**
     * Obtiene una actividad específica por su ID.
     */
    suspend fun obtenerActividadPorId(id: Long): ActivityDTO? = withContext(Dispatchers.IO) {
        activityDAO.obtenerActividadPorId(id)?.toDto()
    }
}
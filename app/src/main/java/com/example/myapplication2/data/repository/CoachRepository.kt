package com.example.myapplication2.data.repository

import com.example.myapplication2.data.dto.CoachDTO
import com.example.myapplication2.data.local.dao.CoachDAO
import com.example.myapplication2.data.mappers.toDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class CoachRepository(private val coachDAO: CoachDAO) {

    /**
     * Obtiene la lista de todas los coach y convierte a DTO.
     */
    suspend fun obtenerTodoCoach(): List<CoachDTO> = withContext(Dispatchers.IO) {
        coachDAO.obtenerTodosCoach().map { it.toDto() }
    }

    /**
     * Obtiene un coach por su ID.
     */
    suspend fun obtenerCoachPorId(id: Long): CoachDTO? = withContext(Dispatchers.IO) {
        coachDAO.obtenerCoachPorId(id)?.toDto()
    }
}

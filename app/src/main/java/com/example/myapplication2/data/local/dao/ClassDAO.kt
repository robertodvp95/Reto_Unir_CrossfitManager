package com.example.myapplication2.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.myapplication2.data.dto.ClassDTO
import com.example.myapplication2.data.local.entities.ClassEntity

@Dao
interface ClassDAO {

    @Query("""
        SELECT 
            clase.id AS id, 
            clase.aforo_maximo AS aforoMaximo, 
            clase.descripcion AS descripcion, 
            clase.fecha_hora AS fechaHora, 
            clase.coach_id AS coachId, 
            clase.actividad_id AS actividadId,
            coach.nombre AS nombreCoach, 
            actividad.nombre AS nombreActividad,
            0 AS estaReservada
        FROM clase
        INNER JOIN coach ON clase.coach_id = coach.id
        INNER JOIN actividad ON clase.actividad_id = actividad.id
    """)
    suspend fun obtenerTodasClasesConNombres(): List<ClassDTO>

    @Query("SELECT * FROM clase WHERE id = :id")
    suspend fun obtenerClasePorId(id: Long): ClassEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarClase(clase: ClassEntity): Long

    @Update
    suspend fun actualizarClase(clase: ClassEntity)

    @Delete
    suspend fun eliminarClase(clase: ClassEntity)
}
package com.example.myapplication2.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.myapplication2.data.local.entities.ActivityEntity

@Dao
interface ActivityDAO {
    /**
     * Obtiene todas las actividades registradas.
     */
    @Query("SELECT * FROM actividad")
    suspend fun obtenerTodasActividades(): List<ActivityEntity>

    /**
     * Obtiene una actividad específica por su ID.
     */
    @Query("SELECT * FROM actividad WHERE id = :id")
    suspend fun obtenerActividadPorId(id: Long): ActivityEntity?

    /**
     * Inserta una nueva actividad. Si ya existe (mismo ID), la reemplaza.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarActividad(actividad: ActivityEntity): Long

    /**
     * Actualiza los datos de una actividad existente.
     */
    @Update
    suspend fun actualizarActividad(actividad: ActivityEntity)

    /**
     * Elimina una actividad de la base de datos.
     */
    @Delete
    suspend fun eliminarActividad(actividad: ActivityEntity)
}

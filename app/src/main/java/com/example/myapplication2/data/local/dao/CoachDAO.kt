package com.example.myapplication2.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication2.data.local.entities.CoachEntity

@Dao
interface CoachDAO {
    /**
     * Obtiene todos los coach.
     */
    @Query("SELECT * FROM coach")
    suspend fun obtenerTodosCoach(): List<CoachEntity>


    /**
     * Obtiene coach por ID
     */
    @Query("SELECT * FROM coach WHERE id = :id")
    suspend fun obtenerCoachPorId(id: Long): CoachEntity?


    /**
     * Inserta un Coach. Si ya existe (mismo ID), lo reemplaza.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarCoach(coach: CoachEntity): Long
}
package com.example.myapplication2.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.myapplication2.data.local.entities.UserEntity

@Dao
interface UserDAO {

    //Obtener usuario por id
    @Query("SELECT * FROM usuario WHERE id = :id LIMIT 1")
    suspend fun obtenerPorId(id: Long): UserEntity?

    @Query("SELECT * FROM usuario WHERE email = :email LIMIT 1")
    suspend fun obtenerPorEmailUsuario(email: String): UserEntity?

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insertarUsuario(user: UserEntity): Long

    @Update
    suspend fun actualizarUsuario(user: UserEntity)

}
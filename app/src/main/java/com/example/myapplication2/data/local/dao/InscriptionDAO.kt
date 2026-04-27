package com.example.myapplication2.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.myapplication2.data.local.entities.InscriptionEntity

@Dao
interface InscriptionDAO {

    /**
     * Inserta o actualiza una inscripción en Room.
     * Retorna el Row ID generado.
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarInscripcion(inscriptionEntity: InscriptionEntity): Long

    @Query("SELECT * FROM inscripcion WHERE usuario_id = :usuarioId")
    suspend fun obtenerInscripcionesPorUsuario(usuarioId: Long): List<InscriptionEntity>

    @Query("SELECT EXISTS(SELECT 1 FROM inscripcion WHERE usuario_id = :usuarioId AND clase_id = :claseId AND estado = 'INSCRITO')")
    suspend fun verificarSiExisteInscripcion(usuarioId: Long, claseId: Long): Boolean

    /**
     * Borra físicamente la inscripción de Room.
     */
    @Query("DELETE FROM inscripcion WHERE id = :id")
    suspend fun eliminarInscripcion(id: Long)

    @Query("DELETE FROM inscripcion WHERE usuario_id = :usuarioId")
    suspend fun borrarInscripcionesPorUsuario(usuarioId: Long)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarListaInscripciones(inscripciones: List<InscriptionEntity>)
}

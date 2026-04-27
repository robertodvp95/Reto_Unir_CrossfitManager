package com.example.myapplication2.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey


@Entity(
    tableName = "inscripcion",
    foreignKeys = [
        ForeignKey(
            entity = ClassEntity::class,
            parentColumns = ["id"],
            childColumns = ["clase_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["id"],
            childColumns = ["usuario_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["clase_id"]),
        Index(value = ["usuario_id"])
    ]
)
data class InscriptionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "estado")
    val estado: EstadoInscripcion, // Almacena 'INSCRITO' o 'CANCELADO' según el ENUM del DDL

    @ColumnInfo(name = "fecha_inscripcion")
    val fechaInscripcion: Long, // Almacenado como Timestamp (Long)

    @ColumnInfo(name = "clase_id")
    val claseId: Long,

    @ColumnInfo(name = "usuario_id")
    val usuarioId: Long
)
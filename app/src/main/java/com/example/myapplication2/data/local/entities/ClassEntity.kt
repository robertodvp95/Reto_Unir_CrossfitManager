package com.example.myapplication2.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "clase",
    foreignKeys = [
        ForeignKey(
            entity = CoachEntity::class,
            parentColumns = ["id"],
            childColumns = ["coach_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = ActivityEntity::class,
            parentColumns = ["id"],
            childColumns = ["actividad_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index(value = ["coach_id"]),
        Index(value = ["actividad_id"])
    ]
)
data class ClassEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    @ColumnInfo(name = "aforo_maximo")
    val aforoMaximo: Int,

    val descripcion: String? = null,

    @ColumnInfo(name = "fecha_hora")
    val fechaHora: Long, // Almacenamos el datetime como Long (Timestamp)

    @ColumnInfo(name = "coach_id")
    val coachId: Long,

    @ColumnInfo(name = "actividad_id")
    val actividadId: Long
)
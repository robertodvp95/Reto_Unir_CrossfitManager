package com.example.myapplication2.data.local
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.myapplication2.data.local.dao.ActivityDAO
import com.example.myapplication2.data.local.dao.ClassDAO
import com.example.myapplication2.data.local.dao.CoachDAO
import com.example.myapplication2.data.local.dao.InscriptionDAO
import com.example.myapplication2.data.local.dao.UserDAO
import com.example.myapplication2.data.local.entities.ActivityEntity
import com.example.myapplication2.data.local.entities.ClassEntity
import com.example.myapplication2.data.local.entities.CoachEntity
import com.example.myapplication2.data.local.entities.InscriptionEntity
import com.example.myapplication2.data.local.entities.UserEntity
import com.example.myapplication2.data.mappers.Converters

/**
 * Configuración central de Room para la aplicación.
 * Versión incrementada a 2 para incluir la tabla de inscripciones.
 */
@Database(
    entities = [
        UserEntity::class,
        ActivityEntity::class,
        CoachEntity::class,
        ClassEntity::class,
        InscriptionEntity::class
    ],
    version = 2,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDAO(): UserDAO
    abstract fun activityDAO(): ActivityDAO
    abstract fun coachDAO(): CoachDAO
    abstract fun classDAO(): ClassDAO
    abstract fun inscriptionDAO(): InscriptionDAO

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun obtenerBaseDeDatos(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "crossfitmanager_db"
                )
                    // Recrea la base de datos si la versión cambia (necesario para añadir la tabla inscripcion)
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
package com.example.myapplication2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.myapplication2.data.local.AppDatabase
import com.example.myapplication2.data.remote.RetrofitClient
import com.example.myapplication2.data.remote.SessionManager
import com.example.myapplication2.data.repository.ActivityRepository
import com.example.myapplication2.data.repository.ClassRepository
import com.example.myapplication2.data.repository.CoachRepository
import com.example.myapplication2.data.repository.InscriptionRepository
import com.example.myapplication2.data.repository.UserRepository
import com.example.myapplication2.ui.navigation.AppNavigation
import com.example.myapplication2.ui.theme.MyApplication2Theme

class MainActivity2 : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 1. Inicializamos la Infraestructura de Red y Sesión (JWT)
        val sessionManager = SessionManager(this)
        val retrofitClient = RetrofitClient(sessionManager)
        val apiService = retrofitClient.apiService

        // 2. Inicializamos la base de datos local (Room)
        val database = AppDatabase.obtenerBaseDeDatos(this)

        // 3. Inicializamos los Repositorios
        // Inyectamos el apiService al UserRepository para que pueda hacer llamadas a Render
        val userRepository = UserRepository(
            userDAO = database.userDAO(), api = apiService, sessionManager = sessionManager
        )
        val activityRepository = ActivityRepository(database.activityDAO())
        val classRepository = ClassRepository(
            classDAO = database.classDAO(),
            activityDAO = database.activityDAO(),
            coachDAO = database.coachDAO(),
            inscriptionDAO = database.inscriptionDAO(),
            api = apiService
        )
        val coachRepository = CoachRepository(database.coachDAO())
        val inscriptionRepository = InscriptionRepository(
            inscriptionDAO = database.inscriptionDAO(), api = apiService
        )

        enableEdgeToEdge()
        setContent {
            MyApplication2Theme {
                // 4. Pasamos los repositorios a la navegación centralizada
                AppNavigation(
                    userRepository = userRepository,
                    activityRepository = activityRepository,
                    classRepository = classRepository,
                    coachRepository = coachRepository,
                    inscriptionRepository = inscriptionRepository
                )
            }
        }
    }
}

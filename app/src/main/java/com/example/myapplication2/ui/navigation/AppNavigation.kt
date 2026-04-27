package com.example.myapplication2.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.myapplication2.data.remote.SessionManager
import com.example.myapplication2.data.repository.ActivityRepository
import com.example.myapplication2.data.repository.ClassRepository
import com.example.myapplication2.data.repository.CoachRepository
import com.example.myapplication2.data.repository.InscriptionRepository
import com.example.myapplication2.data.repository.UserRepository
import com.example.myapplication2.ui.home.HomeConector
import com.example.myapplication2.ui.login.LoginScreen
import com.example.myapplication2.ui.login.LoginViewModel
import com.example.myapplication2.ui.membership.MembershipConnector
import com.example.myapplication2.ui.register.RegisterScreenConector
import com.example.myapplication2.ui.register.RegisterViewModel
import com.example.myapplication2.ui.user.UserBookingConnector
import com.example.myapplication2.ui.user.UserHomeConector
import com.example.myapplication2.ui.user.UserProfileConector
import com.example.myapplication2.ui.user.UserViewModel

@Composable
fun AppNavigation(
    userRepository: UserRepository,
    activityRepository: ActivityRepository,
    classRepository: ClassRepository,
    coachRepository: CoachRepository,
    inscriptionRepository: InscriptionRepository
) {
    val navController = rememberNavController()
    val contexto = LocalContext.current

    // Instanciamos el SessionManager una sola vez para toda la navegación
    val sessionManager = SessionManager(contexto)

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        // --- LOGIN ---
        composable("login") {
            val loginViewModel: LoginViewModel =
                viewModel(factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return LoginViewModel(userRepository, sessionManager) as T
                    }
                })
            LoginScreen(navController, loginViewModel)
        }

        // --- REGISTRO ---
        composable("register") {
            val registerViewModel: RegisterViewModel =
                viewModel(factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return RegisterViewModel(userRepository) as T
                    }
                })
            RegisterScreenConector(navController, registerViewModel)
        }

        // --- PANTALLA DE BIENVENIDA (HOME PÚBLICA) ---
        composable("home") {
            HomeConector(navController)
        }

        // --- DASHBOARD PRINCIPAL DEL USUARIO ---
        composable(
            route = "userpage/{userId}",
            arguments = listOf(navArgument("userId") { type = NavType.LongType })
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getLong("userId") ?: 0L

            val userViewModel: UserViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return UserViewModel(
                            userRepository = userRepository,
                            activityRepository = activityRepository,
                            classRepository = classRepository,
                            inscriptionRepository = inscriptionRepository
                        ) as T
                    }
                }
            )
            UserHomeConector(navController, userViewModel, userId)
        }

        // --- PANTALLA DE RESERVAS ---
        composable(
            route = "bookingUserPage/{userId}",
            arguments = listOf(navArgument("userId") { type = NavType.LongType })
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getLong("userId") ?: 0L

            val userViewModel: UserViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return UserViewModel(
                            userRepository = userRepository,
                            activityRepository = activityRepository,
                            classRepository = classRepository,
                            inscriptionRepository = inscriptionRepository
                        ) as T
                    }
                }
            )
            UserBookingConnector(navController, userViewModel, userId)
        }

        // --- PERFIL DE USUARIO ---
        composable(
            route = "userProfilePage/{userId}",
            arguments = listOf(navArgument("userId") { type = NavType.LongType })
        ) { backStackEntry ->
            val userId = backStackEntry.arguments?.getLong("userId") ?: 0L

            val userViewModel: UserViewModel = viewModel(
                factory = object : ViewModelProvider.Factory {
                    override fun <T : ViewModel> create(modelClass: Class<T>): T {
                        @Suppress("UNCHECKED_CAST")
                        return UserViewModel(
//                            usuarioId = userId,
                            userRepository = userRepository,
                            activityRepository = activityRepository,
                            classRepository = classRepository,
                            inscriptionRepository = inscriptionRepository
                        ) as T
                    }
                }
            )
            UserProfileConector(navController, userId, userViewModel)
        }

        // --- SUSCRIPCIONES ---
        composable("MemberShipPage") {
            MembershipConnector(navController)
        }
    }
}


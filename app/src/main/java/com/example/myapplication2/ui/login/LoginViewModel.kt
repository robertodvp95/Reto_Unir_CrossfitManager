package com.example.myapplication2.ui.login

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication2.data.dto.UserDTO
import com.example.myapplication2.data.remote.SessionManager
import com.example.myapplication2.data.repository.UserRepository
import kotlinx.coroutines.launch

class LoginViewModel(
    private val userRepository: UserRepository, private val sessionManager: SessionManager
) : ViewModel() {

    // --- Variables de Estado (UI) ---
    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    var cargando by mutableStateOf(false)
        private set

    var mensajeError by mutableStateOf<String?>(null)
        private set

    var resultadoLogin by mutableStateOf(LoginState.Idle)
        private set

    var loggedUser by mutableStateOf<UserDTO?>(null)
        private set

    // --- Funciones de Modificación ---
    fun modificarEmail(nuevoEmail: String) {
        email = nuevoEmail
        mensajeError = null
        resultadoLogin = LoginState.Idle
    }

    fun modificarPassword(nuevoPassword: String) {
        password = nuevoPassword
        mensajeError = null
        resultadoLogin = LoginState.Idle
    }

    /**
     * Proceso de Login con JWT:
     * 1. Autentica en Render.
     * 2. Guarda el Token.
     * 3. Descarga el perfil si no existe localmente (crucial para navegación).
     */
    fun login() {
        if (email.isBlank() || password.isBlank()) {
            mensajeError = "Introduce email y contraseña"
            resultadoLogin = LoginState.Error
            return
        }

        viewModelScope.launch {
            cargando = true
            mensajeError = null
            resultadoLogin = LoginState.Loading

            // El ViewModel solo hace UNA llamada. El Repo hace el resto.
            userRepository.autenticarYPersistir(email, password).onSuccess { usuario ->
                    loggedUser = usuario
                    resultadoLogin = LoginState.Success
                }.onFailure { error ->
                    mensajeError = "Error: ${error.message}"
                    resultadoLogin = LoginState.Error
                }

            cargando = false
        }
    }
}
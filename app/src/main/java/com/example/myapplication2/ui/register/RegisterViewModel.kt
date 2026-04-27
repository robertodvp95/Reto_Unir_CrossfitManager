package com.example.myapplication2.ui.register

import android.util.Patterns
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication2.data.repository.UserRepository
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    // Variables de estado del formulario
    var nombre by mutableStateOf("")
        private set

    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    // Estados de la UI
    var cargando by mutableStateOf(false)
        private set

    var mensajeError by mutableStateOf<String?>(null)
        private set

    var registroExitoso by mutableStateOf(false)
        private set

    // Funciones de modificación
    fun modificarNombre(nuevoNombre: String) {
        nombre = nuevoNombre
        mensajeError = null
    }

    fun modificarEmail(nuevoEmail: String) {
        email = nuevoEmail
        mensajeError = null
    }

    fun modificarPassword(nuevoPassword: String) {
        password = nuevoPassword
        mensajeError = null
    }

    // Validaciones
    private fun validarMail(email: String): Boolean {
        return Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun validarPassword(password: String): Boolean {
        return password.length >= 6
    }

    fun formularioValido(): Boolean {
        return nombre.isNotBlank() && validarMail(email) && validarPassword(password)
    }

    /**
     * Proceso de Registro:
     * 1. Llama a la API en Render.
     * 2. Si tiene éxito, persiste al usuario en Room para acceso offline/sesión.
     */
    fun ejecutarRegistro() {
        if (!formularioValido()) {
            mensajeError = "Por favor, revisa los campos del formulario."
            return
        }

        viewModelScope.launch {
            try {
                cargando = true
                mensajeError = null
                // El Repositorio ya se encarga de: API -> Mapper -> Room
                userRepository.registrarYPersistir(nombre, email, password).onSuccess {
                        registroExitoso = true
                    }.onFailure { error ->
                        mensajeError = "No se pudo completar el registro: ${error.message}"
                    }
            } catch (e: Exception) {
                mensajeError = "Error inesperado en el sistema"
            } finally {
                cargando = false
            }
        }
    }
}

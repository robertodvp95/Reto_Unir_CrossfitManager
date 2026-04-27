package com.example.myapplication2.data.repository

import com.example.myapplication2.data.dto.LoginRequest
import com.example.myapplication2.data.dto.RegisterRequest
import com.example.myapplication2.data.dto.UserDTO
import com.example.myapplication2.data.local.dao.UserDAO
import com.example.myapplication2.data.mappers.toDomainDto // IMPORT CRUCIAL
import com.example.myapplication2.data.mappers.toDto
import com.example.myapplication2.data.mappers.toEntity
import com.example.myapplication2.data.remote.ApiService
import com.example.myapplication2.data.remote.SessionManager
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class UserRepository(
    private val userDAO: UserDAO,
    private val api: ApiService,
    private val sessionManager: SessionManager
) {

    /**
     * Autentica, guarda token y persiste perfil en un solo paso atómico.
     */
    suspend fun autenticarYPersistir(email: String, pass: String): Result<UserDTO> =
        withContext(Dispatchers.IO) {
            try {
                val respuesta = api.iniciarSesion(LoginRequest(email, pass))

                if (respuesta.isSuccessful && respuesta.body() != null) {
                    val loginResponse = respuesta.body()!!

                    // 1. Guardar Token
                    sessionManager.guardarToken(loginResponse.token)

                    // 2. Mapear perfil de red a DTO
                    val usuarioDto = loginResponse.user.toDomainDto()

                    // 3. PERSISTENCIA INTELIGENTE:
                    // Guardamos siempre con la 'pass' que acabamos de usar para loguearnos.
                    // Esto asegura que aunque la API no mande la pass, Room mantenga la válida.
                    userDAO.insertarUsuario(usuarioDto.toEntity(passwordHash = pass))

                    Result.success(usuarioDto)
                } else {
                    Result.failure(Exception("Credenciales incorrectas"))
                }
            } catch (e: Exception) {
                Result.failure(e)
            }
        }

    /**
     * Obtener perfil local para el UserViewModel
     */
    suspend fun obtenerUsuarioLocal(id: Long): UserDTO? = withContext(Dispatchers.IO) {
        userDAO.obtenerPorId(id)?.toDto()
    }

    suspend fun registrarYPersistir(
        nombre: String, email: String, password: String
    ): Result<UserDTO> = withContext(Dispatchers.IO) {
        try {
            val request = RegisterRequest(nombre, email, password)
            val respuesta = api.registrarUsuario(request)

            if (respuesta.isSuccessful && respuesta.body() != null) {
                val registerResponse = respuesta.body()!!
                val usuarioDto = registerResponse.toDomainDto()

                // Al registrar, usamos la password del formulario
                userDAO.insertarUsuario(usuarioDto.toEntity(passwordHash = password))

                Result.success(usuarioDto)
            } else {
                Result.failure(Exception("Error en el registro"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
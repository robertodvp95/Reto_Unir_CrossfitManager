package com.example.myapplication2.data.remote

import com.example.myapplication2.data.dto.ActivityResponse
import com.example.myapplication2.data.dto.ClassResponse
import com.example.myapplication2.data.dto.InscriptionRequest
import com.example.myapplication2.data.dto.InscriptionResponse
import com.example.myapplication2.data.dto.LoginRequest
import com.example.myapplication2.data.dto.LoginResponse
import com.example.myapplication2.data.dto.RegisterRequest
import com.example.myapplication2.data.dto.RegisterResponse
import com.example.myapplication2.data.dto.UserResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

/**
 * Interfaz que define los endpoints de la API en Render.
 */
interface ApiService {

    /**
     * Registro de nuevo usuario (Público)
     */
    @POST("usuarios/registro")
    suspend fun registrarUsuario(
        @Body usuario: RegisterRequest
    ): Response<RegisterResponse>

    /**
     * Inicio de sesión (Público)
     * Devuelve el token JWT necesario para peticiones protegidas.
     */
    @POST("usuarios/login")
    suspend fun iniciarSesion(
        @Body request: LoginRequest
    ): Response<LoginResponse>

    /**
     * Obtiene todas las clases disponibles (Protegido por JWT)
     */
    @GET("clases")
    suspend fun obtenerClases(): Response<List<ClassResponse>>

    /**
     * Obtiene las inscripciones de un usuario específico (Protegido por JWT)
     */
    @GET("inscripciones/usuario/{userId}")
    suspend fun obtenerInscripcionesUsuario(
        @Path("userId") userId: Long
    ): Response<List<InscriptionResponse>>

    /**
     * Obtiene el catálogo de actividades (Protegido por JWT)
     */
    @GET("actividades")
    suspend fun obtenerActividades(): Response<List<ActivityResponse>>

    /**
     * Obtiene el perfil del usuario logueado (Protegido por JWT)
     */
    @GET("usuarios/me")
    suspend fun obtenerPerfilActual(): Response<UserResponse>

    /**
     * Crea una nueva inscripción en el servidor.
     */
    @POST("inscripciones")
    suspend fun inscribirUsuario(
        @Body solicitud: InscriptionRequest
    ): Response<InscriptionResponse>

    /**
     * Elimina una inscripción en el servidor usando su ID único.
     */
    @PUT("inscripciones/{id}/cancelar")
    suspend fun cancelarInscripcion(
        @Path("id") id: Long
    ): Response<InscriptionResponse>
}

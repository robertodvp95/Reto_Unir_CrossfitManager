package com.example.myapplication2.data.remote

import okhttp3.Interceptor
import okhttp3.Response

/**
 * Interceptor encargado de añadir el Token JWT a las cabeceras
 * de todas las peticiones salientes.
 */
class AuthInterceptor(private val sessionManager: SessionManager) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val requestBuilder = chain.request().newBuilder()

        // Recuperamos el token del almacenamiento seguro
        val token = sessionManager.obtenerToken()

        // Si existe el token, lo añadimos siguiendo el estándar 'Bearer'
        token?.let {
            requestBuilder.addHeader("Authorization", "Bearer $it")
        }

        return chain.proceed(requestBuilder.build())
    }
}
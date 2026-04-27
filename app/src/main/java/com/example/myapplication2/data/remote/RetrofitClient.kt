package com.example.myapplication2.data.remote

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

/**
 * Cliente de red configurado para producción.
 * Recibe el SessionManager para poder interceptar las peticiones y añadir el JWT.
 */
class RetrofitClient(private val sessionManager: SessionManager) {

    // URL de producción en Render
    private val BASE_URL = "https://tfg-dam-rob.onrender.com/"

    // Interceptor para ver las peticiones en el Logcat (Debug)
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    // Interceptor personalizado para añadir el Token Bearer
    private val authInterceptor = AuthInterceptor(sessionManager)

    // Configuración del cliente HTTP
    private val httpClient = OkHttpClient.Builder().addInterceptor(loggingInterceptor)
        .addInterceptor(authInterceptor) // <--- El "peaje" que inyecta el token
        .connectTimeout(180, TimeUnit.SECONDS) // Necesario para el "Cold Start" de Render
        .readTimeout(180, TimeUnit.SECONDS).writeTimeout(180, TimeUnit.SECONDS).build()

    /**
     * Instancia única del servicio API generada por Retrofit.
     */
    val apiService: ApiService by lazy {
        Retrofit.Builder().baseUrl(BASE_URL).client(httpClient)
            .addConverterFactory(GsonConverterFactory.create()).build()
            .create(ApiService::class.java)
    }
}
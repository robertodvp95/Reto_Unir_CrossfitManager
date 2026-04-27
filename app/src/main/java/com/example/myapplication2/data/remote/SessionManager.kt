package com.example.myapplication2.data.remote

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey

/**
 * Gestor de sesión moderno que utiliza EncryptedSharedPreferences
 * con la API de MasterKey.Builder
 */
class SessionManager(context: Context) {

    // Se crea la llave maestra usando el Builder recomendado
    private val masterKey = MasterKey.Builder(context)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    private val prefs: SharedPreferences = EncryptedSharedPreferences.create(
        context,
        "sesion_segura_prefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

    companion object {
        private const val KEY_TOKEN = "jwt_token"
    }

    /**
     * Guarda el token JWT de forma cifrada en el KeyStore de Android.
     */
    fun guardarToken(token: String) {
        prefs.edit().putString(KEY_TOKEN, token).apply()
    }

    /**
     * Recupera el token para adjuntarlo a las peticiones remotas.
     */
    fun obtenerToken(): String? {
        return prefs.getString(KEY_TOKEN, null)
    }

    /**
     * Limpia la sesión del usuario (Logout).
     */
    fun cerrarSesion() {
        prefs.edit().remove(KEY_TOKEN).apply()
    }
}
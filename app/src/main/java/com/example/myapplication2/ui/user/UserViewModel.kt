package com.example.myapplication2.ui.user

import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication2.data.dto.ActivityDTO
import com.example.myapplication2.data.dto.ClassDTO
import com.example.myapplication2.data.dto.InscriptionDTO
import com.example.myapplication2.data.dto.UserDTO
import com.example.myapplication2.data.repository.ActivityRepository
import com.example.myapplication2.data.repository.ClassRepository
import com.example.myapplication2.data.repository.InscriptionRepository
import com.example.myapplication2.data.repository.UserRepository
import kotlinx.coroutines.launch

/**
 * ViewModel para la gestión del Dashboard de Usuario.
 * Sigue el patrón Offline-First: Sincroniza con la API y actualiza la UI desde Room.
 */
class UserViewModel(
    private val userRepository: UserRepository,
    private val activityRepository: ActivityRepository,
    private val classRepository: ClassRepository,
    private val inscriptionRepository: InscriptionRepository
) : ViewModel() {

    // --- Estados de la UI ---
    var datosUsuario by mutableStateOf<UserDTO?>(null)
        private set

    var listaClases by mutableStateOf<List<ClassDTO>>(emptyList())
        private set

    var listaInscripciones by mutableStateOf<List<InscriptionDTO>>(emptyList())
        private set
    var listaActividades by mutableStateOf<List<ActivityDTO>>(emptyList())
        private set

    var cargandoClases by mutableStateOf(false)
        private set

    var mostrarActividades by mutableStateOf(false)
        private set

    var mensajeError by mutableStateOf<String?>(null)
        private set

    val clasesReservadasUsuario by derivedStateOf {
        val idsInscritos = listaInscripciones.map { it.claseId }.toSet()
        listaClases.filter { idsInscritos.contains(it.id) }
    }

    // --- Lógica de Carga Inicial (Invocada por el Conector) ---

    /**
     * Punto de entrada único para la carga de datos del usuario.
     * Ejecuta la sincronización API -> Room y refresca la UI.
     */
    fun cargarDatosIniciales(userId: Long) {
        viewModelScope.launch {
            try {
                cargandoClases = true
                mensajeError = null

                // 1. Cargar perfil básico desde Local (para inmediatez visual)
                actualizarPerfilLocal(userId)

                // 2. Sincronizar datos desde la API
                // El repositorio maneja internamente: API -> Mapper -> Room
                classRepository.sincronizarClases()
                inscriptionRepository.sincronizarInscripciones(userId)
                listaClases = classRepository.obtenerTodasClases()
                listaInscripciones = inscriptionRepository.obtenerInscripcionesPorUsuarioLocal(userId)
                // 3. Refrescar la UI con los datos finales de Room
                refrescarDatosLocal(userId)

            } catch (e: Exception) {
                mensajeError = "Aviso: Mostrando datos locales. ${e.message}"
                refrescarDatosLocal(userId)
            } finally {
                cargandoClases = false
            }
        }
    }

    // --- Acciones de Usuario ---

    fun inscribirAClase(claseId: Long) {
        viewModelScope.launch {
            try {
                // Lógica de inscripción a través del repositorio
                inscriptionRepository.inscribirUsuarioAClase(claseId, datosUsuario!!.id)
                // Tras éxito, refrescamos la lista de clases
                refrescarDatosLocal(datosUsuario!!.id)
            } catch (e: Exception) {
                mensajeError = "No se pudo realizar la reserva"
            }
        }
    }

    fun cancelarInscripcion(inscripcionId: Long) {
        viewModelScope.launch {
            try {
                // Lógica de cancelación
                inscriptionRepository.cancelarInscripcionUsuarioAClase( inscripcionId) // revisar recibir id inscripcion
                // Tras éxito, refrescamos la lista de clases
                refrescarDatosLocal(datosUsuario!!.id)
            } catch (e: Exception) {
                mensajeError = "Error al cancelar la reserva"
            }
        }
    }

    fun alternarVistaActividades(mostrar: Boolean) {
        mostrarActividades = mostrar
        if (mostrar && listaActividades.isEmpty()) {
            cargarActividadesLocal()
        }
    }

    // --- Utilidades Privadas de Refresco ---

    suspend fun refrescarDatosLocal(userId: Long) {
        // 1. Cargamos el perfil
        actualizarPerfilLocal(userId)
        // 2. Cargamos las inscripciones primero para tenerlas en memoria
        actualizarInscripcionesLocal(userId)
        // 3. CRUCIAL: Cargamos las clases usando el métunion
        listaClases = classRepository.obtenerClasesConEstado(userId)
        // 4. Cargamos actividades para los popups
        cargarActividadesLocal()
    }

    private suspend fun actualizarPerfilLocal(userId: Long) {
        datosUsuario = userRepository.obtenerUsuarioLocal(userId)
    }

    private suspend fun actualizarInscripcionesLocal(userId: Long) {
        listaInscripciones = inscriptionRepository.obtenerInscripcionesPorUsuarioLocal(userId)
    }


    private fun cargarActividadesLocal() {
        viewModelScope.launch {
            listaActividades = activityRepository.obtenerActividadesLocal()
        }
    }
}
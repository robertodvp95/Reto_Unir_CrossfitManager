package com.example.myapplication2.ui.user

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.myapplication2.data.dto.ActivityDTO
import com.example.myapplication2.data.dto.ClassDTO
import com.example.myapplication2.ui.components.ActivitiesPopup
import com.example.myapplication2.ui.components.AuthContainer
import com.example.myapplication2.ui.components.ClassCard
import com.example.myapplication2.ui.components.UserBottomBar
import com.example.myapplication2.ui.components.UserMainButtons
import com.example.myapplication2.ui.components.UserTopBar


// Traer las inscripciones a UserPage?


@Composable
fun UserHomeConector(navController: NavHostController, viewModel: UserViewModel, userId: Long) {
    // 1. DISPARADOR DE CARGA: Se ejecuta una sola vez al entrar.
    LaunchedEffect(Unit) {
        viewModel.cargarDatosIniciales(userId)
    }

    UserHomePage(
        nombreUsuario = viewModel.datosUsuario?.nombre ?: "Usuario",
        clases = viewModel.listaClases,
        estaCargando = viewModel.cargandoClases,
        mostrarActividades = viewModel.mostrarActividades,
        listaActividades = viewModel.listaActividades,
        onBookingClick = { navController.navigate("bookingUserPage/$userId") },
        onProfileClick = { navController.navigate("userProfilePage/$userId") },
        onAlternarActividades = { viewModel.alternarVistaActividades(it) },
        onAccionClase = { clase ->
            if (clase.estaReservada) viewModel.cancelarInscripcion(clase.id)
            else viewModel.inscribirAClase(clase.id)
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserHomePage(
    nombreUsuario: String,
    clases: List<ClassDTO>,
    estaCargando: Boolean,
    mostrarActividades: Boolean,
    listaActividades: List<ActivityDTO>,
    onBookingClick: () -> Unit,
    onProfileClick: () -> Unit,
    onAlternarActividades: (Boolean) -> Unit,
    onAccionClase: (ClassDTO) -> Unit
) {
    if (mostrarActividades) {
        ActivitiesPopup(
            actividades = listaActividades,
            onDismiss = { onAlternarActividades(false) }
        )
    }

    AuthContainer {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = { UserTopBar(nombre = nombreUsuario, onProfileClick = onProfileClick) },
            bottomBar = {
                UserBottomBar(
                    onHomeClick = { },
                    onBookingClick = onBookingClick,
                    onProfileClick = onProfileClick
                )
            }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))

                UserMainButtons(
                    onReservarClick = onBookingClick,
                    onActividadesClick = { onAlternarActividades(true) }
                )

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Próximas Clases",
                    style = MaterialTheme.typography.titleMedium.copy(color = Color.White),
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                if (estaCargando) {
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(color = Color.White)
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ) {
                        items(clases, key = { it.id }) { claseDto ->
                            ClassCard(
                                clase = claseDto,
                                // La propiedad estaReservada viene ahora correctamente del ViewModel procesada
                                isReservada = claseDto.estaReservada,
                                onActionClick = { onAccionClase(claseDto) }
                            )
                        }
                    }
                }
            }
        }
    }
}
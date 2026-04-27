package com.example.myapplication2.ui.user

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.myapplication2.data.dto.ClassDTO
import com.example.myapplication2.ui.components.AuthContainer
import com.example.myapplication2.ui.components.ClassCard
import com.example.myapplication2.ui.components.UserBottomBar
import com.example.myapplication2.ui.components.UserTopBar

@Composable
fun UserBookingConnector(navController: NavHostController, viewModel: UserViewModel, userId: Long) {
    // 1. Aseguramos que los datos estén cargados (por si entra directo por link)
    LaunchedEffect(Unit) {
        if (viewModel.datosUsuario == null) {
            viewModel.cargarDatosIniciales(userId)
        }
    }

    val nombreUsuario = viewModel.datosUsuario?.nombre ?: "Usuario"

    // 2. Usamos la propiedad filtrada que acabamos de crear
    val reservadas = viewModel.clasesReservadasUsuario

    BookingUserPage(
        nombreUsuario = nombreUsuario,
        clasesReservadas = reservadas,
        onActionClick = { claseId -> viewModel.cancelarInscripcion(claseId) },
        onHomeClick = {
            navController.navigate("userpage/$userId") {
                popUpTo("home") { inclusive = false }
            }
        },
        onBookingClick = { /* Ya estamos aquí */ },
        onProfileClick = { navController.navigate("userProfilePage/$userId") })
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookingUserPage(
    nombreUsuario: String = "Usuario",
    clasesReservadas: List<ClassDTO> = emptyList(),
    onActionClick: (Long) -> Unit = {},
    onHomeClick: () -> Unit = {},
    onBookingClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    AuthContainer {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                UserTopBar(
                    nombre = nombreUsuario, onProfileClick = onProfileClick
                )
            },
            bottomBar = {
                UserBottomBar(
                    onHomeClick = onHomeClick,
                    onBookingClick = onBookingClick,
                    onProfileClick = onProfileClick
                )
            },
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.Top
            ) {
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Tus Clases Reservadas",
                    style = MaterialTheme.typography.titleMedium.copy(color = Color.White),
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                if (clasesReservadas.isEmpty()) {
                    Text(
                        text = "No tienes clases reservadas actualmente.",
                        color = Color.White.copy(alpha = 0.6f),
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(top = 20.dp)
                    )
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .weight(1f)
                    ) {
                        items(clasesReservadas, key = { it.id }) { clase ->
                            ClassCard(
                                clase = clase,
                                isReservada = true,
                                onActionClick = { onActionClick(clase.id) })
                        }
                    }
                }
            }
        }
    }
}
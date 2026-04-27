package com.example.myapplication2.ui.user

import android.app.Activity
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.myapplication2.ui.components.AuthContainer
import com.example.myapplication2.ui.components.MembershipCard
import com.example.myapplication2.ui.components.ProfileHeaderCard
import com.example.myapplication2.ui.components.ProfileInfoCard
import com.example.myapplication2.ui.components.ProfileTopBar
import com.example.myapplication2.ui.components.UserBottomBar

@Composable
fun UserProfileConector(navController: NavHostController, userId: Long, viewModel: UserViewModel) {
    // EXTRAEMOS LOS DATOS REALES DEL VIEWMODEL
    val context = LocalContext.current
    LaunchedEffect(userId) {
        viewModel.cargarDatosIniciales(userId)
    }

    // EXTRAEMOS LOS DATOS REALES DEL VIEWMODEL
    val usuario = viewModel.datosUsuario


    UserProfilePage(
        nombre = usuario?.nombre ?: "Cargando...",
        email = usuario?.email ?: "Cargando...",
        telefono = usuario?.telefono ?: "No informado",
        sexo = usuario?.sexo?.toString() ?: "No informado",
        rol = usuario?.rol?.name ?: "USER",
        onBackClick = { navController.popBackStack() },
        onHomeClick = {
            navController.navigate("userpage/$userId") {
                popUpTo("home") { inclusive = false }
            }
        },
        onBookingClick = {
            navController.navigate("bookingUserPage/$userId")
        },

        onSuscripcionClick = {
            navController.navigate("MemberShipPage")
        },
        onLogoutClick = { (context as? Activity)?.finish() })
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UserProfilePage(
    nombre: String,
    email: String,
    telefono: String = "No informado",
    sexo: String = "No informado",
    rol: String = "USER",
    onBackClick: () -> Unit,
    onHomeClick: () -> Unit,
    onBookingClick: () -> Unit,
    onSuscripcionClick: () -> Unit,
    onLogoutClick: () -> Unit
) {
    AuthContainer {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                ProfileTopBar(
                    onBackClick = onBackClick, onLogoutClick = onLogoutClick
                )
            },
            bottomBar = {
                UserBottomBar(
                    onHomeClick = onHomeClick,
                    onBookingClick = onBookingClick,
                    onProfileClick = onLogoutClick
                )
            },
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(horizontal = 16.dp)
                    .verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.Top
            ) {
                // Cabecera con datos reales de la DB
                ProfileHeaderCard(
                    nombre = nombre, email = email, onEditClick = onLogoutClick
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Card de información detallada con datos reales de la DB
                ProfileInfoCard(
                    nombre = nombre, email = email, telefono = telefono, sexo = sexo, rol = rol
                )

                Spacer(modifier = Modifier.height(24.dp))

                MembershipCard(onSuscripcionClick = onSuscripcionClick)
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Preview
@Composable
fun PreviewUserProfilePage() {
    UserProfilePage(
        nombre = "Paco Prueba",
        email = "paco@gmail.com",
        onBackClick = {},
        onHomeClick = {},
        onBookingClick = {},
        onLogoutClick = {},
        telefono = TODO(),
        sexo = TODO(),
        rol = TODO(),
        onSuscripcionClick = TODO()
    )
}
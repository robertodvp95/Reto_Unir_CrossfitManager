package com.example.myapplication2.ui.register

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.myapplication2.ui.components.AuthContainer

@Composable
fun RegisterScreenConector(
    navController: NavHostController, viewModel: RegisterViewModel
) {
    // Escuchar el estado de éxito para navegar a "home" tras el registro
    if (viewModel.registroExitoso) {
        LaunchedEffect(Unit) {
            navController.navigate("home") {
                popUpTo("register") { inclusive = true }
            }
        }
    }

    RegisterScreenUI(
        nombre = viewModel.nombre,
        email = viewModel.email,
        password = viewModel.password,
        onNombreChange = { viewModel.modificarNombre(it) },
        onEmailChange = { viewModel.modificarEmail(it) },
        onPasswordChange = { viewModel.modificarPassword(it) },
        // CORREGIDO: Se llama a ejecutarRegistro()
        onRegisterClick = { viewModel.ejecutarRegistro() },
        onBackClick = { navController.popBackStack() },
        formularioValido = viewModel.formularioValido(),
        registroExitoso = viewModel.registroExitoso,
        cargando = viewModel.cargando,
        mensajeError = viewModel.mensajeError
    )
}

@Composable
fun RegisterScreenUI(
    nombre: String,
    email: String,
    password: String,
    onNombreChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onRegisterClick: () -> Unit,
    onBackClick: () -> Unit,
    formularioValido: Boolean,
    registroExitoso: Boolean,
    cargando: Boolean = false,
    mensajeError: String? = null
) {
    AuthContainer {
        Column(
            modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Registrarse",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 26.sp,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(32.dp))

            // Campo Nombre
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(text = "Nombre", color = Color.White, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = nombre,
                    onValueChange = onNombreChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !cargando,
                    colors = commonTextFieldColors()
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Campo Email
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(text = "Correo electrónico", color = Color.White, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = email,
                    onValueChange = onEmailChange,
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    enabled = !cargando,
                    colors = commonTextFieldColors()
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Campo Password
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(text = "Contraseña", color = Color.White, fontSize = 14.sp)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = password,
                    onValueChange = onPasswordChange,
                    modifier = Modifier.fillMaxWidth(),
                    visualTransformation = PasswordVisualTransformation(),
                    singleLine = true,
                    enabled = !cargando,
                    colors = commonTextFieldColors()
                )
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Botón de Registro con indicador de carga
            Button(
                onClick = onRegisterClick,
                enabled = formularioValido && !cargando,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF2563EB),
                    contentColor = Color.White,
                    disabledContainerColor = Color(0xFF2563EB).copy(alpha = 0.5f)
                )
            ) {
                if (cargando) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp), color = Color.White, strokeWidth = 2.dp
                    )
                } else {
                    Text(text = "Registrarse", fontSize = 18.sp)
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Botón Volver
            Button(
                onClick = onBackClick,
                enabled = !cargando,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(18.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.White.copy(alpha = 0.15f), contentColor = Color.White
                ),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f))
            ) {
                Text(text = "Volver atrás", fontSize = 18.sp)
            }

            // Mensaje de Error
            mensajeError?.let {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = it,
                    color = Color(0xFFF87171),
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp
                )
            }

            // Mensaje de éxito
            if (registroExitoso) {
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "Registro completado con éxito",
                    color = Color(0xFF4ADE80),
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
private fun commonTextFieldColors() = TextFieldDefaults.colors(
    focusedContainerColor = Color.White.copy(alpha = 0.08f),
    unfocusedContainerColor = Color.White.copy(alpha = 0.08f),
    disabledContainerColor = Color.White.copy(alpha = 0.04f),
    focusedTextColor = Color.White,
    unfocusedTextColor = Color.White,
    disabledTextColor = Color.White.copy(alpha = 0.5f),
    focusedIndicatorColor = Color.White.copy(alpha = 0.8f),
    unfocusedIndicatorColor = Color.White.copy(alpha = 0.3f),
    cursorColor = Color.White
)

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewRegister() {
    RegisterScreenUI(
        nombre = "Juan Perez",
        email = "juan@example.com",
        password = "password123",
        onNombreChange = {},
        onEmailChange = {},
        onPasswordChange = {},
        onRegisterClick = {},
        onBackClick = {},
        formularioValido = true,
        registroExitoso = false,
        cargando = false,
        mensajeError = null
    )
}

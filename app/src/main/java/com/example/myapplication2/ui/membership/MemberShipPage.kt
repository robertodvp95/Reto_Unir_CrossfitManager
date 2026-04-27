package com.example.myapplication2.ui.membership

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.myapplication2.ui.components.AuthContainer
import com.example.myapplication2.ui.components.BaseTopBar
import com.example.myapplication2.ui.components.PlanCard

@Preview
@Composable
fun PreviewMembershipPage() {
    MembershipPage(onBackClick = {})
}


@Composable
fun MembershipConnector(navController: NavHostController) {
    MembershipPage(
        onBackClick = { navController.popBackStack() }
    )
}

@Composable
fun MembershipPage(onBackClick: () -> Unit) {
    AuthContainer {
        Scaffold(
            containerColor = Color.Transparent,
            topBar = {
                BaseTopBar(
                    title = "",
                    isTransparent = true
                )
            } // Barra vacía para dejar espacio
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize()
                    .padding(horizontal = 8.dp), // Card ancha
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "Planes y Precios",
                    color = Color.White,
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Elige el plan que mejor se adapte a tu\nritmo y objetivos.",
                    color = Color.White.copy(alpha = 0.7f),
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp,
                    modifier = Modifier.padding(vertical = 10.dp)
                )

                // --- TARJETA CONTENEDORA PRINCIPAL ---
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(24.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.05f)),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        // Etiqueta "Más Popular"
                        Surface(
                            color = Color.Black.copy(alpha = 0.3f),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, Color(0xFFEAB308).copy(alpha = 0.5f))
                        ) {
                            Text(
                                "Más Popular",
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                                fontSize = 11.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // FILA DE PLANES
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            PlanCard(
                                titulo = "Plan Básico",
                                subtitulo = "2 clases por semana",
                                precio = "45€/mes",
                                icon = Icons.Default.FavoriteBorder,
                                caracteristicas = listOf("Acceso a clases de prueba"),
                                modifier = Modifier.weight(1f)
                            )
                            PlanCard(
                                titulo = "Plan Intermedio",
                                subtitulo = "3 clases por semana",
                                precio = "69€/mes",
                                icon = Icons.Default.Favorite,
                                esPopular = true,
                                caracteristicas = listOf("Acceso total", "Técnica", "Open Box"),
                                modifier = Modifier.weight(1.05f)
                            )
                            PlanCard(
                                titulo = "Plan Ilimitado",
                                subtitulo = "Clases ilimitadas",
                                precio = "89€/mes",
                                icon = Icons.Default.Star,
                                caracteristicas = listOf("Acceso total", "Open Box", "Progreso"),
                                modifier = Modifier.weight(1f)
                            )
                        }

                        Spacer(modifier = Modifier.height(24.dp))

                        // BOTÓN SUSCRIBIRME
                        Button(
                            onClick = { /* Acción */ },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp),
                            shape = RoundedCornerShape(25.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                            border = BorderStroke(1.5.dp, Color(0xFFEAB308))
                        ) {
                            Icon(
                                Icons.Default.Star,
                                null,
                                tint = Color(0xFFEAB308),
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("SUSCRIBIRME", fontWeight = FontWeight.Bold, color = Color.White)
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // BOTÓN VOLVER ATRÁS
                        OutlinedButton(
                            onClick = onBackClick,
                            modifier = Modifier.height(40.dp),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White)
                        ) {
                            Text("Volver atrás", fontSize = 13.sp)
                        }
                    }
                }
            }
        }
    }
}

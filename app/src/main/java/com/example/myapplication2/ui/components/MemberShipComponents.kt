package com.example.myapplication2.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview
@Composable
fun PreviewPlanCard() {
    PlanCard(
        titulo = "Plan Básico",
        subtitulo = "Ideal para principiantes",
        precio = "45€/mes",
        caracteristicas = listOf("Acceso a clases básicas", "Sin contrato"),
        icon = Icons.Default.Star,
        esPopular = true
    )
}

@Composable
fun PlanCard(
    modifier: Modifier = Modifier,
    titulo: String,
    subtitulo: String,
    precio: String,
    caracteristicas: List<String>,
    icon: ImageVector,
    esPopular: Boolean = false
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .border(
                width = if (esPopular) 1.5.dp else 1.dp,
                brush = if (esPopular) Brush.verticalGradient(
                    listOf(Color(0xFFEAB308), Color(0xFFFACC15))
                )
                else SolidColor(Color.White.copy(alpha = 0.1f)),
                shape = RoundedCornerShape(16.dp)
            )
            .background(Color.White.copy(alpha = 0.05f)) // Transparencia estilo card
            .padding(horizontal = 4.dp, vertical = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Surface(
            modifier = Modifier.size(42.dp),
            shape = CircleShape,
            color = Color.White.copy(alpha = 0.08f),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.15f))
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.White,
                modifier = Modifier.padding(10.dp)
            )
        }

        Spacer(modifier = Modifier.height(10.dp))
        
        Text(
            text = titulo,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            textAlign = TextAlign.Center,
            lineHeight = 14.sp,
            maxLines = 2,
            modifier = Modifier.padding(horizontal = 2.dp)
        )
        
        Text(
            text = subtitulo,
            color = Color.White.copy(alpha = 0.5f),
            fontSize = 9.sp,
            textAlign = TextAlign.Center,
            lineHeight = 11.sp,
            modifier = Modifier.height(24.dp).padding(top = 2.dp)
        )

        Spacer(modifier = Modifier.height(6.dp))
        
        Text(
            text = precio,
            color = if (esPopular) Color(0xFFEAB308) else Color.White,
            fontWeight = FontWeight.ExtraBold,
            fontSize = 15.sp,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(10.dp))
        
        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp)
        ) {
            caracteristicas.take(3).forEach { text ->
                Row(
                    modifier = Modifier.padding(vertical = 1.dp),
                    verticalAlignment = Alignment.Top
                ) {
                    Text(
                        "•",
                        color = if (esPopular) Color(0xFFEAB308) else Color.White.copy(0.4f),
                        fontSize = 8.sp
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = text,
                        color = Color.White.copy(alpha = 0.6f),
                        fontSize = 8.sp,
                        lineHeight = 10.sp,
                        maxLines = 2
                    )
                }
            }
        }
    }
}

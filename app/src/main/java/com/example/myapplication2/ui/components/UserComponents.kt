package com.example.myapplication2.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Attribution
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsGymnastics
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.myapplication2.data.dto.ActivityDTO
import com.example.myapplication2.data.dto.ClassDTO
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Preview(showBackground = true, backgroundColor = 0xFF0F172A)
@Composable
fun PreviewUserComponents() {
    Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("ClassCard - Disponible", color = Color.White)
        ClassCard(
            clase = ClassDTO(
                id = 1,
                aforoMaximo = 20,
                descripcion = "Sesión de mañana",
                fechaHora = System.currentTimeMillis(),
                coachId = 1,
                actividadId = 1,
                nombreCoach = "Roberto",
                nombreActividad = "Crossfit WOD"
            ),
            isReservada = false
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text("ClassCard - Reservada", color = Color.White)
        ClassCard(
            clase = ClassDTO(
                id = 2,
                aforoMaximo = 15,
                descripcion = "Yoga Flow",
                fechaHora = System.currentTimeMillis() + 3600000,
                coachId = 2,
                actividadId = 2,
                nombreCoach = "Lucía",
                nombreActividad = "Yoga Flow"
            ),
            isReservada = true
        )
    }
}

@Preview
@Composable
fun PreviewActivitiesPopup() {
}
// --- TOP BARS ---

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BaseTopBar(
    title: String,
    navigationIcon: @Composable (() -> Unit)? = null,
    actions: @Composable (RowScope.() -> Unit) = {},
    isTransparent: Boolean = true
) {
    // Aplicamos la misma fórmula que la BottomBar: Box centrada con Surface al 90%
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .height(64.dp),
            color = Color(0xFF111111).copy(alpha = 0.9f),
            shape = RoundedCornerShape(32.dp),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f)),
            shadowElevation = 4.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (navigationIcon != null) {
                    navigationIcon()
                    Spacer(modifier = Modifier.width(12.dp))
                }

                Text(
                    text = title,
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End,
                    content = actions
                )
            }
        }
    }
}

@Composable
fun UserTopBar(nombre: String = "", onProfileClick: () -> Unit = {}) {
    BaseTopBar(
        title = "¡Hola, $nombre!",
        isTransparent = false,
        actions = {
            IconButton(onClick = onProfileClick) {
                Icon(
                    imageVector = Icons.Filled.AccountCircle,
                    contentDescription = "Perfil",
                    modifier = Modifier.size(32.dp),
                    tint = Color.White
                )
            }
        }
    )
}

@Composable
fun ProfileTopBar(onBackClick: () -> Unit = {}, onLogoutClick: () -> Unit = {}) {
    BaseTopBar(title = "Mi Perfil", navigationIcon = {
        IconButton(onClick = onBackClick) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Atrás", tint = Color.White)
        }
    }, actions = {
        IconButton(onClick = onLogoutClick) {
            Icon(Icons.Default.Close, "Cerrar sesión", tint = Color.White)
        }
    })
}

// --- BOTTOM BAR ---

@Composable
fun UserBottomBar(
    onHomeClick: () -> Unit = {},
    onBookingClick: () -> Unit = {},
    onProfileClick: () -> Unit = {}
) {
    // Contenedor Box para posicionar la barra flotante sobre el contenido
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 16.dp), // Espaciado inferior para efecto flotante
        contentAlignment = Alignment.Center
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.9f) // Ancho de la cápsula (no llega a los bordes)
                .height(72.dp),
            color = Color(0xFF111111).copy(alpha = 0.95f), // Fondo oscuro casi sólido
            shape = RoundedCornerShape(32.dp), // Bordes redondeados tipo píldora
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f)),
            shadowElevation = 4.dp
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BottomNavItem(
                    icon = Icons.Filled.Home,
                    label = "Inicio",
                    onClick = onHomeClick
                )
                BottomNavItem(
                    icon = Icons.Filled.DateRange,
                    label = "Reservas",
                    onClick = onBookingClick
                )
                BottomNavItem(
                    icon = Icons.Filled.Person,
                    label = "Perfil",
                    onClick = onProfileClick
                )
            }
        }
    }
}

@Composable
private fun RowScope.BottomNavItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit
) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center // Centrado vertical absoluto
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = label,
                color = Color.White,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                maxLines = 1
            )
        }
    }
}

// --- BUTTONS ---

@Composable
fun UserMainButtons(
    onReservarClick: () -> Unit = {}, onActividadesClick: () -> Unit = {}
) {
    Row(
        modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedButton(
            onClick = onReservarClick,
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White.copy(alpha = 0.15f), contentColor = Color.White
            )
        ) {
            Text("Reservar clase", fontSize = MaterialTheme.typography.titleMedium.fontSize)
        }
        Button(
            onClick = onActividadesClick,
            modifier = Modifier.weight(1f),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.outlinedButtonColors(
                containerColor = Color.White.copy(alpha = 0.10f), contentColor = Color.White
            )
        ) {
            Text(
                "Actividades disponibles", fontSize = MaterialTheme.typography.titleSmall.fontSize
            )
        }
    }
}

// --- CLASS CARD ---

@Composable
fun ClassCard(clase: ClassDTO, isReservada: Boolean = false, onActionClick: () -> Unit = {}) {
    val formatterHora = SimpleDateFormat("HH:mm", Locale.getDefault())
    val formatterFecha = SimpleDateFormat("EEE, dd/MM", Locale.getDefault())
    val fecha = Date(clase.fechaHora)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.05f)),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Tiempo
            Column(
                modifier = Modifier.width(80.dp), horizontalAlignment = Alignment.Start
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.SportsGymnastics,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(14.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = formatterHora.format(fecha),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
                Text(
                    text = formatterFecha.format(fecha),
                    color = Color.White.copy(alpha = 0.5f),
                    fontSize = 10.sp,
                    modifier = Modifier.padding(start = 18.dp)
                )
            }

            // Info de la clase
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp)
            ) {
                Text(
                    text = clase.nombreActividad,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "Coach: ${clase.nombreCoach}",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 11.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "Aforo: ${clase.aforoMaximo}",
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 11.sp
                )
            }

            // Acción y Estado
            Column(horizontalAlignment = Alignment.End) {
                Surface(
                    color = if (isReservada) Color(0xFF064E3B).copy(0.3f) else Color(0xFF083344).copy(
                        0.3f
                    ),
                    shape = RoundedCornerShape(6.dp),
                    border = BorderStroke(
                        1.dp,
                        if (isReservada) Color(0xFF10B981).copy(0.5f) else Color(0xFF22D3EE).copy(
                            0.5f
                        )
                    )
                ) {
                    Text(
                        text = if (isReservada) "Reservada" else "Disponible",
                        color = if (isReservada) Color(0xFF34D399) else Color(0xFF22D3EE),
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Button(
                    onClick = onActionClick,
                    modifier = Modifier.height(32.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isReservada) Color.Red.copy(alpha = 0.5f) else Color(
                            0xFF2563EB
                        ),
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(horizontal = 10.dp)
                ) {
                    Text(
                        text = if (isReservada) "Anular" else "Reservar",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun ProfileHeaderCard(nombre: String, email: String, onEditClick: () -> Unit = {}) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.size(130.dp), contentAlignment = Alignment.Center
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                drawCircle(
                    brush = Brush.sweepGradient(
                        colors = listOf(Color(0xFF3B82F6), Color.Transparent, Color(0xFF3B82F6))
                    ), style = Stroke(width = 3.dp.toPx())
                )
            }
            Icon(
                imageVector = Icons.Filled.AccountCircle,
                contentDescription = null,
                modifier = Modifier
                    .size(110.dp)
                    .clip(CircleShape),
                tint = Color.White
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
        Text(text = nombre, color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text(text = email, color = Color.White.copy(alpha = 0.6f), fontSize = 14.sp)

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onEditClick,
            colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.1f)),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
            modifier = Modifier.height(44.dp)
        ) {
            Icon(Icons.Default.Edit, null, modifier = Modifier.size(18.dp), Color.White)
            Spacer(modifier = Modifier.width(8.dp))
            Text("EDITAR PERFIL", color = Color.White, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun ProfileInfoCard(nombre: String, email: String, telefono: String, sexo: String, rol: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.05f)),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = "Estado de Membresía",
                color = Color.White.copy(alpha = 0.7f),
                style = MaterialTheme.typography.titleSmall
            )
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp),
                color = Color.White.copy(alpha = 0.1f)
            )
            ProfileInfoRow("Nombre", nombre)
            ProfileInfoRow("Email", email)
            ProfileInfoRow("Teléfono", telefono)
            ProfileInfoRow("Sexo", sexo)
            ProfileInfoRow("Rol", rol)
        }
    }
}

@Composable
fun ProfileInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, color = Color.White.copy(alpha = 0.6f), fontWeight = FontWeight.Medium)
        Text(text = value, color = Color.White.copy(alpha = 0.9f), fontWeight = FontWeight.Normal)
    }
}

@Composable
fun MembershipCard(onSuscripcionClick: () -> Unit = {}) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.05f)),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Star,
                    null,
                    tint = Color(0xFFEAB308),
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text("Membresía", color = Color.White, style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.weight(1f))
                Icon(Icons.Default.Done, null, tint = Color.White.copy(alpha = 0.5f))
            }
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = onSuscripcionClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(15.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White.copy(alpha = 0.1f)),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
            ) {
                Icon(
                    Icons.Default.Add,
                    null,
                    modifier = Modifier.size(18.dp),
                    tint = Color(0xFFEAB308)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("SUSCRIBIRME", color = Color.White, fontWeight = FontWeight.Bold)
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = "Explora nuestros planes y mejora tus beneficios.",
                color = Color.White.copy(alpha = 0.4f),
                style = MaterialTheme.typography.bodySmall,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

// --- ACTIVITIES POPUP ---

@Composable
fun ActivitiesPopup(
    actividades: List<ActivityDTO>,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 24.dp),
            shape = RoundedCornerShape(24.dp),
            // Estilo Glassmorphism: Fondo oscuro muy traslúcido para legibilidad
            colors = CardDefaults.cardColors(
                containerColor = Color(0xDA1D2333).copy(alpha = 0.95f)
            ),
            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.15f))
        ) {
            Column(
                modifier = Modifier.padding(20.dp)
            ) {
                // Cabecera
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Actividades Disponibles",
                        color = Color.White,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier.size(32.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Cerrar",
                            tint = Color.White.copy(alpha = 0.7f)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Lista de actividades
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp), // Altura fija para scroll interno
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(actividades) { actividad ->
                        ActivityListItem(actividad)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
            }
        }
    }
}


@Composable
fun ActivityListItem(actividad: ActivityDTO) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.05f)
        ),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(40.dp),
                shape = CircleShape,
                color = Color.White.copy(alpha = 0.05f)
            ) {
                Icon(
                    imageVector = Icons.Filled.Attribution,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.padding(10.dp)
                )
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = actividad.nombre,
                    color = Color.White,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = actividad.descripcion ?: "Sin descripción",
                    color = Color.White.copy(alpha = 0.6f),
                    style = MaterialTheme.typography.bodySmall,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
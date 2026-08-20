package persona.com.taller1pvs2.ui.components // paquete de componentes reutilizables de la UI

import androidx.compose.foundation.layout.size // modifier para fijar el tamaño (ancho/alto) del ícono
import androidx.compose.material.icons.Icons // objeto que agrupa todos los íconos estándar de Material Design
import androidx.compose.material.icons.automirrored.filled.ArrowBack // flecha hacia atrás
import androidx.compose.material.icons.automirrored.filled.ArrowForward // flecha hacia adelante
import androidx.compose.material.icons.filled.Email // ícono de sobre (correo)
import androidx.compose.material.icons.filled.Lock // ícono de candado (contraseña)
import androidx.compose.material.icons.filled.MedicalServices // ícono de maletín médico
import androidx.compose.material.icons.filled.Person // ícono de persona
import androidx.compose.material.icons.filled.Pets // ícono de pata de mascota
import androidx.compose.material.icons.filled.Phone // ícono de teléfono
import androidx.compose.material.icons.filled.Visibility // ícono de ojo abierto (contraseña visible)
import androidx.compose.material.icons.filled.VisibilityOff // ícono de ojo cerrado (contraseña oculta)
import androidx.compose.material3.Icon // composable que dibuja un ícono de Material Design
import androidx.compose.runtime.Composable // anotación necesaria para que las funciones sean @Composable
import androidx.compose.ui.Modifier // tipo del parámetro modifier de cada glifo
import androidx.compose.ui.graphics.Color // tipo de color que recibe cada glifo como parámetro
import androidx.compose.ui.unit.Dp // tipo de unidad usado para el tamaño de cada glifo
import androidx.compose.ui.unit.dp // función de extensión para crear valores Dp (ej. 20.dp)

/**
 * Íconos reutilizables de la app, basados en Material Icons.
 *
 * Cada función envuelve un [Icon] estándar con un nombre propio (EmailGlyph,
 * LockGlyph, etc.) para que las pantallas no dependan directamente de
 * `Icons.Default.*` y sea fácil cambiar el ícono en un solo lugar.
 */

@Composable
fun EmailGlyph(color: Color, modifier: Modifier = Modifier, size: Dp = 20.dp) { // ícono de sobre para el campo de correo
    Icon(imageVector = Icons.Default.Email, contentDescription = null, tint = color, modifier = modifier.size(size))
}

@Composable
fun LockGlyph(color: Color, modifier: Modifier = Modifier, size: Dp = 20.dp) { // ícono de candado para el campo de contraseña
    Icon(imageVector = Icons.Default.Lock, contentDescription = null, tint = color, modifier = modifier.size(size))
}

@Composable
fun EyeGlyph(color: Color, open: Boolean, modifier: Modifier = Modifier, size: Dp = 20.dp) { // ícono de ojo para mostrar/ocultar la contraseña
    val icon = if (open) Icons.Default.Visibility else Icons.Default.VisibilityOff // ojo abierto si la contraseña es visible, cerrado si está oculta
    Icon(imageVector = icon, contentDescription = null, tint = color, modifier = modifier.size(size))
}

@Composable
fun ArrowForwardGlyph(color: Color, modifier: Modifier = Modifier, size: Dp = 18.dp) { // flecha hacia la derecha, usada en los botones principales
    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, tint = color, modifier = modifier.size(size))
}

@Composable
fun ArrowBackGlyph(color: Color, modifier: Modifier = Modifier, size: Dp = 20.dp) { // flecha hacia la izquierda, usada para "volver"
    Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = color, modifier = modifier.size(size))
}

@Composable
fun PersonGlyph(color: Color, modifier: Modifier = Modifier, size: Dp = 20.dp) { // ícono de persona para el campo "Nombre Completo"
    Icon(imageVector = Icons.Default.Person, contentDescription = null, tint = color, modifier = modifier.size(size))
}

@Composable
fun PhoneGlyph(color: Color, modifier: Modifier = Modifier, size: Dp = 20.dp) { // ícono de teléfono para el campo "Teléfono"
    Icon(imageVector = Icons.Default.Phone, contentDescription = null, tint = color, modifier = modifier.size(size))
}

@Composable
fun PawGlyph(color: Color, modifier: Modifier = Modifier, size: Dp = 24.dp) { // ícono de pata de mascota, usado en el avatar y en el logo
    Icon(imageVector = Icons.Default.Pets, contentDescription = null, tint = color, modifier = modifier.size(size))
}

@Composable
fun MedicalKitGlyph(color: Color, modifier: Modifier = Modifier, size: Dp = 64.dp) { // ícono decorativo de maletín médico (pantalla de Registro)
    Icon(imageVector = Icons.Default.MedicalServices, contentDescription = null, tint = color, modifier = modifier.size(size))
}

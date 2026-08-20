package persona.com.taller1pvs2.ui.components // paquete de componentes reutilizables de la UI

import androidx.compose.foundation.layout.Spacer // separador entre el texto y el ícono de flecha
import androidx.compose.foundation.layout.fillMaxWidth // modifier para que el botón ocupe todo el ancho disponible
import androidx.compose.foundation.layout.height // modifier para fijar la altura del botón
import androidx.compose.foundation.layout.width // modifier para fijar el ancho del Spacer
import androidx.compose.foundation.shape.RoundedCornerShape // forma redondeada del botón
import androidx.compose.material3.Button // componente base de Material3 sobre el que se arma CatamelPrimaryButton
import androidx.compose.material3.ButtonDefaults // permite personalizar los colores del botón
import androidx.compose.material3.Text // texto mostrado dentro del botón
import androidx.compose.runtime.Composable // anotación necesaria para funciones @Composable
import androidx.compose.ui.Modifier // tipo del parámetro modifier del botón
import androidx.compose.ui.graphics.Color // tipo de color usado en containerColor y en el texto/ícono
import androidx.compose.ui.text.font.FontWeight // grosor de fuente del texto del botón
import androidx.compose.ui.unit.dp // función de extensión para crear valores Dp
import androidx.compose.ui.unit.sp // función de extensión para crear tamaños de fuente
import persona.com.taller1pvs2.ui.theme.CatamelTealDark // color de fondo por defecto del botón

/**
 * Botón principal de Catamel: texto + flecha, usado en login, registro y
 * cualquier otro flujo de confirmación.
 */
@Composable
fun CatamelPrimaryButton( // botón compartido por todas las pantallas del flujo de autenticación
    text: String, // texto a mostrar, ej. "Iniciar sesión"
    onClick: () -> Unit, // callback que se dispara al tocar el botón
    modifier: Modifier = Modifier, // modifier adicional, sin restricciones por defecto
    containerColor: Color = CatamelTealDark, // color de fondo del botón (teal oscuro por defecto)
    showArrowIcon: Boolean = true // controla si se dibuja la flecha a la derecha del texto
) {
    Button(
        onClick = onClick, // se reenvía el callback recibido
        modifier = modifier
            .fillMaxWidth() // el botón ocupa todo el ancho del contenedor
            .height(52.dp), // altura fija del botón
        shape = RoundedCornerShape(14.dp), // esquinas redondeadas
        colors = ButtonDefaults.buttonColors( // personaliza los colores por defecto de Material3
            containerColor = containerColor, // color de fondo recibido por parámetro
            contentColor = Color.White // color de texto/ícono, siempre blanco
        )
    ) {
        Text(text = text, fontSize = 16.sp, fontWeight = FontWeight.SemiBold) // texto del botón
        if (showArrowIcon) { // solo se agrega la flecha si el llamador la pidió (por defecto sí)
            Spacer(modifier = Modifier.width(8.dp)) // separación entre el texto y la flecha
            ArrowForwardGlyph(color = Color.White) // ícono de flecha, dibujado en blanco
        }
    }
}

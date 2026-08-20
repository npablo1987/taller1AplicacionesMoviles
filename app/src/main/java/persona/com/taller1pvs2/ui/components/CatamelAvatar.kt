package persona.com.taller1pvs2.ui.components // paquete de componentes reutilizables de la UI

import androidx.compose.foundation.background // modifier para pintar el fondo circular del avatar
import androidx.compose.foundation.layout.Box // contenedor que superpone el fondo y el glifo de la pata
import androidx.compose.foundation.layout.size // modifier para fijar el tamaño (ancho/alto) del avatar
import androidx.compose.foundation.shape.CircleShape // forma circular usada para recortar el avatar
import androidx.compose.runtime.Composable // anotación necesaria para funciones @Composable
import androidx.compose.ui.Alignment // usado para centrar el glifo de la pata dentro del círculo
import androidx.compose.ui.Modifier // tipo del parámetro modifier del avatar
import androidx.compose.ui.draw.clip // recorta el Box con la forma circular
import androidx.compose.ui.graphics.Color // tipo de color usado en backgroundColor/iconColor
import androidx.compose.ui.unit.Dp // tipo de unidad usado para el tamaño del avatar
import androidx.compose.ui.unit.dp // función de extensión para crear valores Dp

/**
 * Avatar circular con la pata de Catamel, usado como cabecera en las
 * pantallas de login, registro y recuperación de contraseña.
 */
@Composable
fun CatamelPawAvatar( // círculo con la pata, reutilizado por varias pantallas con distintos colores
    backgroundColor: Color, // color de fondo del círculo (varía según la pantalla)
    iconColor: Color, // color de la pata dibujada encima (varía según la pantalla)
    modifier: Modifier = Modifier, // modifier adicional, sin restricciones por defecto
    size: Dp = 72.dp // tamaño por defecto del círculo completo
) {
    Box(
        modifier = modifier
            .size(size) // aplica el tamaño recibido al contenedor
            .clip(CircleShape) // recorta el contenedor en forma de círculo
            .background(backgroundColor), // pinta el fondo del círculo
        contentAlignment = Alignment.Center // centra el glifo de la pata dentro del círculo
    ) {
        PawGlyph(color = iconColor, size = size / 2) // la pata mide la mitad del tamaño total del avatar
    }
}

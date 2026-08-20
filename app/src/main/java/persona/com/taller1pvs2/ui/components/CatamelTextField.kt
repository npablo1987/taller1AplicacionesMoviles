    package persona.com.taller1pvs2.ui.components // paquete de componentes reutilizables de la UI

import androidx.compose.foundation.layout.fillMaxWidth // modifier para que el campo ocupe todo el ancho disponible
import androidx.compose.foundation.shape.RoundedCornerShape // forma redondeada usada en el borde y el recorte del campo
import androidx.compose.foundation.text.KeyboardOptions // configura el tipo de teclado que se muestra al escribir
import androidx.compose.material3.MaterialTheme // acceso a los colores del tema (color de texto de la etiqueta)
import androidx.compose.material3.OutlinedTextField // componente base de Material3 sobre el que se arma CatamelTextField
import androidx.compose.material3.OutlinedTextFieldDefaults // permite personalizar los colores del OutlinedTextField
import androidx.compose.material3.Text // usado para el texto de la etiqueta y del placeholder
import androidx.compose.runtime.Composable // anotación necesaria para funciones @Composable
import androidx.compose.ui.Modifier // tipo del parámetro modifier de ambos composables
import androidx.compose.ui.draw.clip // recorta el campo con la forma redondeada
import androidx.compose.ui.graphics.Color // tipo de color usado en containerColor/borderColor
import androidx.compose.ui.text.font.FontWeight // grosor de fuente de la etiqueta
import androidx.compose.ui.text.input.KeyboardType // tipo de teclado (email, texto, teléfono, contraseña)
import androidx.compose.ui.text.input.VisualTransformation // permite ocultar el texto (usado en contraseñas)
import androidx.compose.ui.unit.dp // función de extensión para crear valores Dp
import androidx.compose.ui.unit.sp // función de extensión para crear tamaños de fuente
import persona.com.taller1pvs2.ui.theme.CatamelFieldBackground // color de relleno por defecto (estilo login)
import persona.com.taller1pvs2.ui.theme.CatamelHintGray // color por defecto del placeholder

/**
 * Etiqueta de texto usada sobre cada [CatamelTextField] en los formularios
 * de la app (login, registro, etc.).
 */
@Composable
fun CatamelFieldLabel(text: String, modifier: Modifier = Modifier) { // etiqueta reutilizable, ej. "Correo electrónico"
    Text(
        text = text, // texto recibido por parámetro
        color = MaterialTheme.colorScheme.onSurface, // color de texto principal del tema (se adapta a claro/oscuro)
        fontSize = 15.sp, // tamaño fijo de la etiqueta
        fontWeight = FontWeight.Medium, // peso intermedio, ni normal ni bold
        modifier = modifier // permite ajustar layout desde quien la usa
    )
}

/**
 * Campo de texto reutilizable de Catamel.
 *
 * Por defecto usa el estilo "relleno" (fondo celeste, sin borde) usado en el
 * login. Pasando [containerColor] y [borderColor] se puede lograr el estilo
 * "contorno" (fondo blanco, borde gris) usado en la pantalla de registro.
 */
@Composable
fun CatamelTextField( // campo de texto compartido por todas las pantallas del flujo de autenticación
    value: String, // texto actual del campo (estado controlado desde afuera)
    onValueChange: (String) -> Unit, // callback que se dispara al escribir
    placeholder: String, // texto de ejemplo que se muestra cuando el campo está vacío
    leadingIcon: @Composable () -> Unit, // ícono a la izquierda (email, candado, persona, teléfono, etc.)
    keyboardType: KeyboardType, // tipo de teclado a mostrar (Email, Password, Phone, Text)
    modifier: Modifier = Modifier, // modifier adicional, sin restricciones por defecto
    visualTransformation: VisualTransformation = VisualTransformation.None, // sin transformación por defecto (texto visible)
    trailingIcon: (@Composable () -> Unit)? = null, // ícono opcional a la derecha (ej. mostrar/ocultar contraseña)
    containerColor: Color = CatamelFieldBackground, // color de fondo del campo (celeste por defecto, estilo login)
    borderColor: Color = Color.Transparent // color de borde (transparente por defecto, sin borde visible)
) {
    OutlinedTextField(
        value = value, // texto mostrado dentro del campo
        onValueChange = onValueChange, // se reenvía el callback recibido
        modifier = modifier
            .fillMaxWidth() // el campo ocupa todo el ancho del contenedor
            .clip(RoundedCornerShape(14.dp)), // recorta las esquinas antes de dibujar el fondo
        placeholder = { Text(text = placeholder, color = CatamelHintGray) }, // texto de ejemplo en gris
        leadingIcon = leadingIcon, // ícono izquierdo recibido por parámetro
        trailingIcon = trailingIcon, // ícono derecho recibido por parámetro (puede ser null)
        singleLine = true, // el campo no permite saltos de línea
        visualTransformation = visualTransformation, // aplica la transformación recibida (ej. ocultar contraseña)
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType), // configura el teclado según el tipo de dato
        shape = RoundedCornerShape(14.dp), // misma forma redondeada usada en el clip
        colors = OutlinedTextFieldDefaults.colors( // personaliza los colores por defecto de Material3
            focusedContainerColor = containerColor, // fondo cuando el campo tiene foco
            unfocusedContainerColor = containerColor, // fondo cuando el campo no tiene foco
            disabledContainerColor = containerColor, // fondo cuando el campo está deshabilitado
            focusedBorderColor = borderColor, // color de borde con foco
            unfocusedBorderColor = borderColor // color de borde sin foco
        )
    )
}

package persona.com.taller1pvs2.ui.screens.login // paquete propio de la pantalla de login

import androidx.compose.foundation.background // modifier para pintar el fondo con degradado
import androidx.compose.foundation.clickable // modifier para hacer clickeables los textos "¿Olvidé mi contraseña?" y "Crear cuenta"
import androidx.compose.foundation.layout.Arrangement // controla el espaciado horizontal de la fila de "Contraseña"
import androidx.compose.foundation.layout.Box // contenedor usado para centrar la tarjeta sobre el fondo
import androidx.compose.foundation.layout.Column // apila verticalmente todo el contenido de la tarjeta
import androidx.compose.foundation.layout.Row // agrupa horizontalmente etiqueta+enlace y los textos finales
import androidx.compose.foundation.layout.Spacer // separación vertical entre elementos
import androidx.compose.foundation.layout.fillMaxSize // hace que el fondo ocupe toda la pantalla
import androidx.compose.foundation.layout.fillMaxWidth // hace que la tarjeta y otros elementos ocupen todo el ancho
import androidx.compose.foundation.layout.height // altura de cada Spacer
import androidx.compose.foundation.layout.padding // márgenes internos de la pantalla y de la tarjeta
import androidx.compose.foundation.shape.RoundedCornerShape // forma redondeada de la tarjeta
import androidx.compose.material3.Card // tarjeta blanca que contiene todo el formulario
import androidx.compose.material3.CardDefaults // permite personalizar color y elevación de la tarjeta
import androidx.compose.material3.HorizontalDivider // línea divisoria a cada lado del texto "o"
import androidx.compose.material3.IconButton // botón circular que envuelve el ícono de mostrar/ocultar contraseña
import androidx.compose.material3.MaterialTheme // acceso al color de texto principal del tema
import androidx.compose.material3.Scaffold // estructura base de la pantalla (respeta barras del sistema)
import androidx.compose.material3.Text // usado para todos los textos de la pantalla
import androidx.compose.runtime.Composable // anotación necesaria para funciones @Composable
import androidx.compose.runtime.getValue // permite leer el valor de los estados "by remember"
import androidx.compose.runtime.mutableStateOf // crea el estado observable de email/password/passwordVisible
import androidx.compose.runtime.remember // conserva el estado entre recomposiciones
import androidx.compose.runtime.setValue // permite reasignar el valor de los estados "by remember"
import androidx.compose.ui.Alignment // alineación centrada del contenido dentro del Box/Column
import androidx.compose.ui.Modifier // tipo usado en todos los modifiers de la pantalla
import androidx.compose.ui.graphics.Brush // degradado usado como fondo de la pantalla
import androidx.compose.ui.graphics.Color // color blanco usado en el ícono del avatar
import androidx.compose.ui.text.font.FontWeight // grosor de fuente de títulos y enlaces
import androidx.compose.ui.text.input.KeyboardType // tipo de teclado de los campos (Email, Password)
import androidx.compose.ui.text.input.PasswordVisualTransformation // oculta el texto de la contraseña con puntos
import androidx.compose.ui.text.input.VisualTransformation // permite alternar entre contraseña oculta/visible
import androidx.compose.ui.text.style.TextAlign // centra el subtítulo de bienvenida
import androidx.compose.ui.text.style.TextDecoration // subraya el texto "Crear cuenta"
import androidx.compose.ui.tooling.preview.Preview // habilita la vista previa de la pantalla en Android Studio
import androidx.compose.ui.unit.dp // función de extensión para crear valores Dp
import androidx.compose.ui.unit.sp // función de extensión para crear tamaños de fuente
import persona.com.taller1pvs2.ui.components.CatamelFieldLabel // etiqueta reutilizable sobre cada campo
import persona.com.taller1pvs2.ui.components.CatamelPawAvatar // avatar circular con la pata, cabecera de la tarjeta
import persona.com.taller1pvs2.ui.components.CatamelPrimaryButton // botón "Iniciar sesión"
import persona.com.taller1pvs2.ui.components.CatamelTextField // campo de texto reutilizable
import persona.com.taller1pvs2.ui.components.EmailGlyph // ícono del campo de correo
import persona.com.taller1pvs2.ui.components.EyeGlyph // ícono de mostrar/ocultar contraseña
import persona.com.taller1pvs2.ui.components.LockGlyph // ícono del campo de contraseña
import persona.com.taller1pvs2.ui.theme.CatamelBackgroundEnd // color final del degradado de fondo
import persona.com.taller1pvs2.ui.theme.CatamelBackgroundStart // color inicial del degradado de fondo
import persona.com.taller1pvs2.ui.theme.CatamelCardWhite // color de fondo de la tarjeta
import persona.com.taller1pvs2.ui.theme.CatamelHintGray // color de íconos y placeholders
import persona.com.taller1pvs2.ui.theme.CatamelTeal // color principal de marca (títulos, avatar, enlaces)
import persona.com.taller1pvs2.ui.theme.CatamelTextGray // color de los textos secundarios
import persona.com.taller1pvs2.ui.theme.Taller1pvs2Theme // tema de la app, usado en el @Preview

@Composable
fun LoginScreen( // pantalla de inicio de sesión; recibe callbacks para no depender de la navegación
    onLoginClick: (String, String) -> Unit = { _, _ -> }, // se dispara al tocar "Iniciar sesión", con email y password
    onForgotPasswordClick: () -> Unit = {}, // se dispara al tocar "¿Olvidé mi contraseña?"
    onCreateAccountClick: () -> Unit = {}, // se dispara al tocar "Crear cuenta"
    modifier: Modifier = Modifier // modifier adicional, sin restricciones por defecto
) {
    var email by remember { mutableStateOf("") } // estado del campo de correo, sobrevive a recomposiciones
    var password by remember { mutableStateOf("") } // estado del campo de contraseña
    var passwordVisible by remember { mutableStateOf(false) } // controla si la contraseña se muestra en texto plano

    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding -> // estructura base que respeta las barras del sistema
        Box(
            modifier = Modifier
                .fillMaxSize() // ocupa toda la pantalla disponible
                .padding(innerPadding) // respeta el padding que entrega el Scaffold
                .background(
                    Brush.linearGradient( // fondo con degradado diagonal
                        colors = listOf(CatamelBackgroundStart, CatamelBackgroundEnd) // de verde claro a casi blanco
                    )
                )
                .padding(24.dp), // margen entre el borde de la pantalla y la tarjeta
            contentAlignment = Alignment.Center // centra la tarjeta vertical y horizontalmente
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(), // la tarjeta ocupa todo el ancho disponible
                shape = RoundedCornerShape(28.dp), // esquinas bien redondeadas
                colors = CardDefaults.cardColors(containerColor = CatamelCardWhite), // fondo blanco
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp) // sombra suave
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth() // el contenido ocupa todo el ancho de la tarjeta
                        .padding(horizontal = 24.dp, vertical = 32.dp), // márgenes internos de la tarjeta
                    horizontalAlignment = Alignment.CenterHorizontally // centra cada elemento horizontalmente
                ) {
                    CatamelPawAvatar(backgroundColor = CatamelTeal, iconColor = Color.White) // avatar: fondo teal, pata blanca

                    Spacer(modifier = Modifier.height(12.dp)) // separación antes del texto "CATAMEL"

                    Text(
                        text = "CATAMEL", // nombre de la marca
                        color = CatamelTeal, // color principal de marca
                        fontSize = 24.sp, // tamaño grande para destacar el logo
                        fontWeight = FontWeight.Bold, // texto en negrita
                        letterSpacing = 1.sp // espaciado entre letras, estilo "logo"
                    )

                    Spacer(modifier = Modifier.height(24.dp)) // separación antes del título "Bienvenido"

                    Text(
                        text = "Bienvenido", // título principal de la pantalla
                        color = MaterialTheme.colorScheme.onSurface, // color de texto principal del tema
                        fontSize = 30.sp, // tamaño grande de título
                        fontWeight = FontWeight.Bold // texto en negrita
                    )

                    Spacer(modifier = Modifier.height(8.dp)) // separación antes del subtítulo

                    Text(
                        text = "Ingresa a tu cuenta para continuar cuidando a tu mascota.", // subtítulo descriptivo
                        color = CatamelTextGray, // color secundario/gris
                        fontSize = 15.sp, // tamaño de texto normal
                        textAlign = TextAlign.Center // centrado, para que se vea bien en varias líneas
                    )

                    Spacer(modifier = Modifier.height(28.dp)) // separación antes del formulario

                    CatamelFieldLabel(text = "Correo electrónico") // etiqueta del campo de correo
                    Spacer(modifier = Modifier.height(8.dp)) // separación entre la etiqueta y el campo
                    CatamelTextField(
                        value = email, // valor actual del campo, ligado al estado
                        onValueChange = { email = it }, // actualiza el estado al escribir
                        placeholder = "ejemplo@correo.com", // texto de ejemplo
                        leadingIcon = { EmailGlyph(color = CatamelHintGray) }, // ícono de sobre a la izquierda
                        keyboardType = KeyboardType.Email // teclado optimizado para correos
                    )

                    Spacer(modifier = Modifier.height(20.dp)) // separación antes de la fila de "Contraseña"

                    Row(
                        modifier = Modifier.fillMaxWidth(), // la fila ocupa todo el ancho
                        horizontalArrangement = Arrangement.SpaceBetween, // etiqueta a la izquierda, enlace a la derecha
                        verticalAlignment = Alignment.CenterVertically // alinea ambos textos verticalmente al centro
                    ) {
                        CatamelFieldLabel(text = "Contraseña") // etiqueta del campo de contraseña
                        Text(
                            text = "¿Olvidé mi contraseña?", // enlace hacia la recuperación de acceso
                            color = CatamelTeal, // color de enlace
                            fontSize = 13.sp, // tamaño pequeño, texto secundario
                            fontWeight = FontWeight.Medium, // peso intermedio
                            modifier = Modifier.clickable(onClick = onForgotPasswordClick) // navega al tocarlo
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp)) // separación entre la fila de etiqueta y el campo

                    CatamelTextField(
                        value = password, // valor actual del campo, ligado al estado
                        onValueChange = { password = it }, // actualiza el estado al escribir
                        placeholder = "••••••••", // texto de ejemplo estilo contraseña
                        leadingIcon = { LockGlyph(color = CatamelHintGray) }, // ícono de candado a la izquierda
                        keyboardType = KeyboardType.Password, // teclado optimizado para contraseñas
                        visualTransformation = if (passwordVisible) { // decide si se oculta o no el texto
                            VisualTransformation.None // contraseña visible en texto plano
                        } else {
                            PasswordVisualTransformation() // contraseña oculta con puntos
                        },
                        trailingIcon = { // ícono a la derecha para alternar la visibilidad
                            IconButton(onClick = { passwordVisible = !passwordVisible }) { // invierte el estado al tocar
                                EyeGlyph(color = CatamelHintGray, open = passwordVisible) // ojo abierto/cerrado según el estado
                            }
                        }
                    )

                    Spacer(modifier = Modifier.height(28.dp)) // separación antes del botón principal

                    CatamelPrimaryButton(
                        text = "Iniciar sesión", // texto del botón principal
                        onClick = { onLoginClick(email, password) } // reenvía email y password al callback
                    )

                    Spacer(modifier = Modifier.height(24.dp)) // separación antes del separador "o"

                    Row(
                        modifier = Modifier.fillMaxWidth(), // la fila del separador ocupa todo el ancho
                        verticalAlignment = Alignment.CenterVertically // alinea las líneas y el texto "o" al centro
                    ) {
                        HorizontalDivider(modifier = Modifier.weight(1f), color = CatamelHintGray.copy(alpha = 0.4f)) // línea izquierda
                        Text(
                            text = "o", // texto central del separador
                            color = CatamelHintGray, // color gris suave
                            fontSize = 13.sp, // tamaño pequeño
                            modifier = Modifier.padding(horizontal = 12.dp) // separa el texto de ambas líneas
                        )
                        HorizontalDivider(modifier = Modifier.weight(1f), color = CatamelHintGray.copy(alpha = 0.4f)) // línea derecha
                    }

                    Spacer(modifier = Modifier.height(20.dp)) // separación antes del texto final

                    Row(verticalAlignment = Alignment.CenterVertically) { // fila con la pregunta y el enlace de registro
                        Text(
                            text = "¿No tienes una cuenta? ", // texto fijo
                            color = CatamelTextGray, // color secundario/gris
                            fontSize = 14.sp // tamaño de texto normal
                        )
                        Text(
                            text = "Crear cuenta", // enlace hacia la pantalla de registro
                            color = CatamelTeal, // color de enlace
                            fontSize = 14.sp, // mismo tamaño que el texto anterior
                            fontWeight = FontWeight.Bold, // texto en negrita para destacar el enlace
                            textDecoration = TextDecoration.Underline, // subrayado, estilo enlace
                            modifier = Modifier.clickable(onClick = onCreateAccountClick) // navega al tocarlo
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 780)
@Composable
private fun LoginScreenPreview() {
    Taller1pvs2Theme {
        LoginScreen()
    }
}

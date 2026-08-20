package persona.com.taller1pvs2.ui.screens.forgotpassword // paquete propio de la pantalla de recuperar contraseña

import androidx.compose.foundation.background // modifier para pintar el fondo, plano fuera de la tarjeta y con degradado dentro
import androidx.compose.foundation.clickable // modifier para hacer clickeables la flecha de volver y "Inicia sesión"
import androidx.compose.foundation.layout.Box // contenedor usado para centrar la tarjeta sobre el fondo
import androidx.compose.foundation.layout.Column // apila verticalmente todo el contenido de la tarjeta
import androidx.compose.foundation.layout.Row // agrupa horizontalmente la flecha de volver y los textos finales
import androidx.compose.foundation.layout.Spacer // separación vertical entre elementos
import androidx.compose.foundation.layout.fillMaxSize // hace que el fondo ocupe toda la pantalla
import androidx.compose.foundation.layout.fillMaxWidth // hace que la tarjeta y otros elementos ocupen todo el ancho
import androidx.compose.foundation.layout.height // altura de cada Spacer
import androidx.compose.foundation.layout.padding // márgenes internos de la pantalla y de la tarjeta
import androidx.compose.foundation.shape.RoundedCornerShape // forma redondeada de la tarjeta
import androidx.compose.material3.Card // tarjeta blanca que contiene todo el formulario
import androidx.compose.material3.CardDefaults // permite personalizar color y elevación de la tarjeta
import androidx.compose.material3.MaterialTheme // acceso al color de texto principal del tema
import androidx.compose.material3.Scaffold // estructura base de la pantalla (respeta barras del sistema)
import androidx.compose.material3.Text // usado para todos los textos de la pantalla
import androidx.compose.runtime.Composable // anotación necesaria para funciones @Composable
import androidx.compose.runtime.getValue // permite leer el valor del estado "by remember"
import androidx.compose.runtime.mutableStateOf // crea el estado observable del campo de correo
import androidx.compose.runtime.remember // conserva el estado entre recomposiciones
import androidx.compose.runtime.setValue // permite reasignar el valor del estado "by remember"
import androidx.compose.ui.Alignment // alineación centrada del contenido dentro del Box/Column
import androidx.compose.ui.Modifier // tipo usado en todos los modifiers de la pantalla
import androidx.compose.ui.graphics.Brush // degradado usado como fondo dentro de la tarjeta
import androidx.compose.ui.text.font.FontWeight // grosor de fuente del título y del enlace final
import androidx.compose.ui.text.input.KeyboardType // tipo de teclado del campo de correo
import androidx.compose.ui.text.style.TextAlign // centra el subtítulo de la pantalla
import androidx.compose.ui.tooling.preview.Preview // habilita la vista previa de la pantalla en Android Studio
import androidx.compose.ui.unit.dp // función de extensión para crear valores Dp
import androidx.compose.ui.unit.sp // función de extensión para crear tamaños de fuente
import persona.com.taller1pvs2.ui.components.ArrowBackGlyph // flecha para volver a la pantalla anterior
import persona.com.taller1pvs2.ui.components.CatamelFieldLabel // etiqueta reutilizable sobre el campo de correo
import persona.com.taller1pvs2.ui.components.CatamelPawAvatar // avatar circular con la pata, cabecera de la tarjeta
import persona.com.taller1pvs2.ui.components.CatamelPrimaryButton // botón "Enviar instrucciones"
import persona.com.taller1pvs2.ui.components.CatamelTextField // campo de texto reutilizable
import persona.com.taller1pvs2.ui.components.EmailGlyph // ícono del campo de correo
import persona.com.taller1pvs2.ui.theme.CatamelAvatarBackground // color de fondo celeste del avatar
import persona.com.taller1pvs2.ui.theme.CatamelCardWhite // color de fondo de la tarjeta
import persona.com.taller1pvs2.ui.theme.CatamelForgotCardEnd // color final del degradado interno de la tarjeta
import persona.com.taller1pvs2.ui.theme.CatamelForgotCardStart // color inicial del degradado interno de la tarjeta
import persona.com.taller1pvs2.ui.theme.CatamelForgotOuterBackground // color de fondo fuera de la tarjeta
import persona.com.taller1pvs2.ui.theme.CatamelHintGray // color de íconos y placeholders
import persona.com.taller1pvs2.ui.theme.CatamelTeal // color principal de marca (título, pata del avatar, enlace)
import persona.com.taller1pvs2.ui.theme.CatamelTextGray // color de los textos secundarios
import persona.com.taller1pvs2.ui.theme.Taller1pvs2Theme // tema de la app, usado en el @Preview

@Composable
fun ForgotPasswordScreen( // pantalla de recuperación de contraseña; recibe callbacks para no depender de la navegación
    onBackClick: () -> Unit = {}, // se dispara al tocar la flecha de volver
    onSendInstructionsClick: (String) -> Unit = {}, // se dispara al tocar "Enviar instrucciones", con el correo ingresado
    onLoginClick: () -> Unit = {}, // se dispara al tocar "Inicia sesión"
    modifier: Modifier = Modifier // modifier adicional, sin restricciones por defecto
) {
    var email by remember { mutableStateOf("") } // estado del campo de correo, sobrevive a recomposiciones

    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding -> // estructura base que respeta las barras del sistema
        Box(
            modifier = Modifier
                .fillMaxSize() // ocupa toda la pantalla disponible
                .padding(innerPadding) // respeta el padding que entrega el Scaffold
                .background(CatamelForgotOuterBackground) // fondo plano, fuera de la tarjeta
                .padding(24.dp), // margen entre el borde de la pantalla y la tarjeta
            contentAlignment = Alignment.Center // centra la tarjeta vertical y horizontalmente
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(), // la tarjeta ocupa todo el ancho disponible
                shape = RoundedCornerShape(28.dp), // esquinas bien redondeadas
                colors = CardDefaults.cardColors(containerColor = CatamelCardWhite), // fondo blanco base
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp) // sombra suave
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth() // el contenido ocupa todo el ancho de la tarjeta
                        .background(
                            Brush.linearGradient( // degradado suave dentro de la tarjeta
                                colors = listOf(CatamelForgotCardStart, CatamelForgotCardEnd) // de rosado a verdoso
                            )
                        )
                        .padding(horizontal = 24.dp, vertical = 24.dp), // márgenes internos de la tarjeta
                    horizontalAlignment = Alignment.CenterHorizontally // centra cada elemento horizontalmente
                ) {
                    Row(modifier = Modifier.fillMaxWidth()) { // fila superior, solo con la flecha de volver
                        ArrowBackGlyph(
                            color = MaterialTheme.colorScheme.onSurface, // color de texto principal del tema
                            size = 22.dp, // tamaño de la flecha
                            modifier = Modifier.clickable(onClick = onBackClick) // navega hacia atrás al tocarla
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp)) // separación antes del avatar

                    CatamelPawAvatar(backgroundColor = CatamelAvatarBackground, iconColor = CatamelTeal) // avatar: fondo celeste, pata teal

                    Spacer(modifier = Modifier.height(16.dp)) // separación antes del título

                    Text(
                        text = "Recuperar Acceso", // título principal de la pantalla
                        color = CatamelTeal, // color principal de marca
                        fontSize = 26.sp, // tamaño grande de título
                        fontWeight = FontWeight.Bold // texto en negrita
                    )

                    Spacer(modifier = Modifier.height(8.dp)) // separación antes del subtítulo

                    Text(
                        text = "Ingresa tu correo para recuperar tu acceso.", // subtítulo descriptivo
                        color = CatamelTextGray, // color secundario/gris
                        fontSize = 15.sp, // tamaño de texto normal
                        textAlign = TextAlign.Center // centrado, para que se vea bien en varias líneas
                    )

                    Spacer(modifier = Modifier.height(28.dp)) // separación antes del formulario

                    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.Start) { // alinea la etiqueta a la izquierda
                        CatamelFieldLabel(text = "Correo Electrónico") // etiqueta del campo de correo
                        Spacer(modifier = Modifier.height(8.dp)) // separación entre la etiqueta y el campo
                        CatamelTextField(
                            value = email, // valor actual del campo, ligado al estado
                            onValueChange = { email = it }, // actualiza el estado al escribir
                            placeholder = "ejemplo@correo.com", // texto de ejemplo
                            leadingIcon = { EmailGlyph(color = CatamelHintGray) }, // ícono de sobre a la izquierda
                            keyboardType = KeyboardType.Email // teclado optimizado para correos
                        )
                    }

                    Spacer(modifier = Modifier.height(24.dp)) // separación antes del botón principal

                    CatamelPrimaryButton(
                        text = "Enviar instrucciones", // texto del botón principal
                        onClick = { onSendInstructionsClick(email) }, // reenvía el correo ingresado al callback
                        showArrowIcon = false // esta pantalla no muestra flecha en el botón, a diferencia de login/registro
                    )

                    Spacer(modifier = Modifier.height(20.dp)) // separación antes del texto final

                    Row(verticalAlignment = Alignment.CenterVertically) { // fila con la pregunta y el enlace de login
                        Text(
                            text = "¿Recordaste tu contraseña? ", // texto fijo
                            color = CatamelTextGray, // color secundario/gris
                            fontSize = 14.sp // tamaño de texto normal
                        )
                        Text(
                            text = "Inicia sesión", // enlace hacia la pantalla de login
                            color = CatamelTeal, // color principal de marca
                            fontSize = 14.sp, // mismo tamaño que el texto anterior
                            fontWeight = FontWeight.Bold, // texto en negrita para destacar el enlace
                            modifier = Modifier.clickable(onClick = onLoginClick) // navega al tocarlo
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 780)
@Composable
private fun ForgotPasswordScreenPreview() {
    Taller1pvs2Theme {
        ForgotPasswordScreen()
    }
}

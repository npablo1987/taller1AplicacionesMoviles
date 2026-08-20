package persona.com.taller1pvs2.ui.screens.register // paquete propio de la pantalla de registro

import androidx.compose.foundation.background // modifier para pintar el fondo con degradado
import androidx.compose.foundation.clickable // modifier para hacer clickeable el enlace "Inicia sesión"
import androidx.compose.foundation.layout.Box // contenedor usado para centrar la tarjeta y para superponer el ícono decorativo
import androidx.compose.foundation.layout.Column // apila verticalmente todo el contenido del formulario
import androidx.compose.foundation.layout.Row // agrupa horizontalmente la pata+"CATAMEL" y el texto final
import androidx.compose.foundation.layout.Spacer // separación vertical entre elementos
import androidx.compose.foundation.layout.fillMaxSize // hace que el fondo ocupe toda la pantalla
import androidx.compose.foundation.layout.fillMaxWidth // hace que la tarjeta y otros elementos ocupen todo el ancho
import androidx.compose.foundation.layout.height // altura de cada Spacer
import androidx.compose.foundation.layout.offset // desplaza el ícono decorativo hacia la esquina de la tarjeta
import androidx.compose.foundation.layout.padding // márgenes internos de la pantalla y de la tarjeta
import androidx.compose.foundation.layout.width // ancho del Spacer entre la pata y el texto "CATAMEL"
import androidx.compose.foundation.shape.RoundedCornerShape // forma redondeada de la tarjeta
import androidx.compose.material3.Card // tarjeta blanca que contiene todo el formulario
import androidx.compose.material3.CardDefaults // permite personalizar color y elevación de la tarjeta
import androidx.compose.material3.IconButton // botón circular que envuelve el ícono de mostrar/ocultar contraseña
import androidx.compose.material3.MaterialTheme // acceso al color de texto principal del tema
import androidx.compose.material3.Scaffold // estructura base de la pantalla (respeta barras del sistema)
import androidx.compose.material3.Text // usado para todos los textos de la pantalla
import androidx.compose.runtime.Composable // anotación necesaria para funciones @Composable
import androidx.compose.runtime.getValue // permite leer el valor de los estados "by remember"
import androidx.compose.runtime.mutableStateOf // crea el estado observable de cada campo
import androidx.compose.runtime.remember // conserva el estado entre recomposiciones
import androidx.compose.runtime.setValue // permite reasignar el valor de los estados "by remember"
import androidx.compose.ui.Alignment // alineación centrada del contenido y del ícono decorativo
import androidx.compose.ui.Modifier // tipo usado en todos los modifiers de la pantalla
import androidx.compose.ui.graphics.Brush // degradado usado como fondo de la pantalla
import androidx.compose.ui.text.font.FontWeight // grosor de fuente de títulos y enlaces
import androidx.compose.ui.text.input.KeyboardType // tipo de teclado de cada campo (Text, Email, Phone, Password)
import androidx.compose.ui.text.input.PasswordVisualTransformation // oculta el texto de la contraseña con puntos
import androidx.compose.ui.text.input.VisualTransformation // permite alternar entre contraseña oculta/visible
import androidx.compose.ui.text.style.TextAlign // centra el subtítulo "Ingresa tus datos para empezar."
import androidx.compose.ui.tooling.preview.Preview // habilita la vista previa de la pantalla en Android Studio
import androidx.compose.ui.unit.dp // función de extensión para crear valores Dp
import androidx.compose.ui.unit.sp // función de extensión para crear tamaños de fuente
import persona.com.taller1pvs2.ui.components.CatamelFieldLabel // etiqueta reutilizable sobre cada campo
import persona.com.taller1pvs2.ui.components.CatamelPrimaryButton // botón "Registrarse"
import persona.com.taller1pvs2.ui.components.CatamelTextField // campo de texto reutilizable
import persona.com.taller1pvs2.ui.components.EmailGlyph // ícono del campo de correo
import persona.com.taller1pvs2.ui.components.EyeGlyph // ícono de mostrar/ocultar contraseña
import persona.com.taller1pvs2.ui.components.LockGlyph // ícono del campo de contraseña
import persona.com.taller1pvs2.ui.components.MedicalKitGlyph // ícono decorativo del maletín médico
import persona.com.taller1pvs2.ui.components.PawGlyph // pata pequeña junto al texto "CATAMEL"
import persona.com.taller1pvs2.ui.components.PersonGlyph // ícono del campo "Nombre Completo"
import persona.com.taller1pvs2.ui.components.PhoneGlyph // ícono del campo "Teléfono"
import persona.com.taller1pvs2.ui.theme.CatamelCardWhite // color de fondo de la tarjeta y de los campos (estilo contorno)
import persona.com.taller1pvs2.ui.theme.CatamelDecorativeGray // color gris muy claro del ícono decorativo
import persona.com.taller1pvs2.ui.theme.CatamelHintGray // color de íconos y placeholders
import persona.com.taller1pvs2.ui.theme.CatamelMaroon // color vino de la pata y del enlace "Inicia sesión"
import persona.com.taller1pvs2.ui.theme.CatamelOutlineGray // color del borde de los campos (estilo contorno)
import persona.com.taller1pvs2.ui.theme.CatamelRegisterBackgroundEnd // color final del degradado de fondo
import persona.com.taller1pvs2.ui.theme.CatamelRegisterBackgroundStart // color inicial del degradado de fondo
import persona.com.taller1pvs2.ui.theme.CatamelTeal // color principal de marca (texto "CATAMEL")
import persona.com.taller1pvs2.ui.theme.CatamelTextGray // color de los textos secundarios
import persona.com.taller1pvs2.ui.theme.Taller1pvs2Theme // tema de la app, usado en el @Preview

@Composable
fun RegisterScreen( // pantalla de registro; recibe callbacks para no depender de la navegación
    onRegisterClick: (fullName: String, email: String, phone: String, password: String) -> Unit = // se dispara al tocar "Registrarse"
        { _, _, _, _ -> }, // por defecto no hace nada (sin backend conectado todavía)
    onLoginClick: () -> Unit = {}, // se dispara al tocar "Inicia sesión"
    modifier: Modifier = Modifier // modifier adicional, sin restricciones por defecto
) {
    var fullName by remember { mutableStateOf("") } // estado del campo "Nombre Completo"
    var email by remember { mutableStateOf("") } // estado del campo "Correo Electrónico"
    var phone by remember { mutableStateOf("") } // estado del campo "Teléfono"
    var password by remember { mutableStateOf("") } // estado del campo "Contraseña"
    var passwordVisible by remember { mutableStateOf(false) } // controla si la contraseña se muestra en texto plano

    Scaffold(modifier = modifier.fillMaxSize()) { innerPadding -> // estructura base que respeta las barras del sistema
        Box(
            modifier = Modifier
                .fillMaxSize() // ocupa toda la pantalla disponible
                .padding(innerPadding) // respeta el padding que entrega el Scaffold
                .background(
                    Brush.linearGradient( // fondo con degradado diagonal
                        colors = listOf(CatamelRegisterBackgroundStart, CatamelRegisterBackgroundEnd) // de rosado a verdoso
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
                Box { // permite superponer el ícono decorativo sobre el formulario
                    MedicalKitGlyph( // maletín médico decorativo en la esquina superior derecha
                        color = CatamelDecorativeGray, // gris muy claro, discreto
                        size = 72.dp, // tamaño del ícono decorativo
                        modifier = Modifier
                            .align(Alignment.TopEnd) // lo posiciona en la esquina superior derecha del Box
                            .offset(x = 8.dp, y = (-8).dp) // lo desplaza un poco fuera del borde, como en el diseño
                    )

                    Column(
                        modifier = Modifier
                            .fillMaxWidth() // el contenido ocupa todo el ancho de la tarjeta
                            .padding(horizontal = 24.dp, vertical = 32.dp), // márgenes internos de la tarjeta
                        horizontalAlignment = Alignment.CenterHorizontally // centra cada elemento horizontalmente
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) { // fila con la pata y el texto "CATAMEL"
                            PawGlyph(color = CatamelMaroon, size = 26.dp) // pata pequeña en color vino
                            Spacer(modifier = Modifier.width(8.dp)) // separación entre la pata y el texto
                            Text(
                                text = "CATAMEL", // nombre de la marca
                                color = CatamelTeal, // color principal de marca
                                fontSize = 24.sp, // tamaño grande para destacar el logo
                                fontWeight = FontWeight.Bold, // texto en negrita
                                letterSpacing = 1.sp // espaciado entre letras, estilo "logo"
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp)) // separación antes del eslogan

                        Text(
                            text = "Cuidado veterinario empático.", // eslogan de la marca
                            color = CatamelTextGray, // color secundario/gris
                            fontSize = 14.sp // tamaño de texto pequeño
                        )

                        Spacer(modifier = Modifier.height(24.dp)) // separación antes del título "Crea tu cuenta"

                        Text(
                            text = "Crea tu cuenta", // título principal de la pantalla
                            color = MaterialTheme.colorScheme.onSurface, // color de texto principal del tema
                            fontSize = 28.sp, // tamaño grande de título
                            fontWeight = FontWeight.Bold // texto en negrita
                        )

                        Spacer(modifier = Modifier.height(8.dp)) // separación antes del subtítulo

                        Text(
                            text = "Ingresa tus datos para empezar.", // subtítulo descriptivo
                            color = CatamelTextGray, // color secundario/gris
                            fontSize = 15.sp, // tamaño de texto normal
                            textAlign = TextAlign.Center // centrado, para que se vea bien en varias líneas
                        )

                        Spacer(modifier = Modifier.height(28.dp)) // separación antes del formulario

                        CatamelFieldLabel(text = "Nombre Completo") // etiqueta del campo de nombre
                        Spacer(modifier = Modifier.height(8.dp)) // separación entre la etiqueta y el campo
                        CatamelTextField(
                            value = fullName, // valor actual del campo, ligado al estado
                            onValueChange = { fullName = it }, // actualiza el estado al escribir
                            placeholder = "Ej. Ana Pérez", // texto de ejemplo
                            leadingIcon = { PersonGlyph(color = CatamelHintGray) }, // ícono de persona a la izquierda
                            keyboardType = KeyboardType.Text, // teclado de texto normal
                            containerColor = CatamelCardWhite, // fondo blanco (estilo contorno)
                            borderColor = CatamelOutlineGray // borde gris visible (estilo contorno)
                        )

                        Spacer(modifier = Modifier.height(20.dp)) // separación antes del siguiente campo

                        CatamelFieldLabel(text = "Correo Electrónico") // etiqueta del campo de correo
                        Spacer(modifier = Modifier.height(8.dp)) // separación entre la etiqueta y el campo
                        CatamelTextField(
                            value = email, // valor actual del campo, ligado al estado
                            onValueChange = { email = it }, // actualiza el estado al escribir
                            placeholder = "ana@ejemplo.com", // texto de ejemplo
                            leadingIcon = { EmailGlyph(color = CatamelHintGray) }, // ícono de sobre a la izquierda
                            keyboardType = KeyboardType.Email, // teclado optimizado para correos
                            containerColor = CatamelCardWhite, // fondo blanco (estilo contorno)
                            borderColor = CatamelOutlineGray // borde gris visible (estilo contorno)
                        )

                        Spacer(modifier = Modifier.height(20.dp)) // separación antes del siguiente campo

                        CatamelFieldLabel(text = "Teléfono") // etiqueta del campo de teléfono
                        Spacer(modifier = Modifier.height(8.dp)) // separación entre la etiqueta y el campo
                        CatamelTextField(
                            value = phone, // valor actual del campo, ligado al estado
                            onValueChange = { phone = it }, // actualiza el estado al escribir
                            placeholder = "+34 600 000 000", // texto de ejemplo
                            leadingIcon = { PhoneGlyph(color = CatamelHintGray) }, // ícono de teléfono a la izquierda
                            keyboardType = KeyboardType.Phone, // teclado optimizado para números telefónicos
                            containerColor = CatamelCardWhite, // fondo blanco (estilo contorno)
                            borderColor = CatamelOutlineGray // borde gris visible (estilo contorno)
                        )

                        Spacer(modifier = Modifier.height(20.dp)) // separación antes del siguiente campo

                        CatamelFieldLabel(text = "Contraseña") // etiqueta del campo de contraseña
                        Spacer(modifier = Modifier.height(8.dp)) // separación entre la etiqueta y el campo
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
                            },
                            containerColor = CatamelCardWhite, // fondo blanco (estilo contorno)
                            borderColor = CatamelOutlineGray // borde gris visible (estilo contorno)
                        )

                        Spacer(modifier = Modifier.height(28.dp)) // separación antes del botón principal

                        CatamelPrimaryButton(
                            text = "Registrarse", // texto del botón principal
                            onClick = { onRegisterClick(fullName, email, phone, password) } // reenvía todos los campos al callback
                        )

                        Spacer(modifier = Modifier.height(20.dp)) // separación antes del texto final

                        Row(verticalAlignment = Alignment.CenterVertically) { // fila con la pregunta y el enlace de login
                            Text(
                                text = "¿Ya tienes una cuenta? ", // texto fijo
                                color = CatamelTextGray, // color secundario/gris
                                fontSize = 14.sp // tamaño de texto normal
                            )
                            Text(
                                text = "Inicia sesión", // enlace hacia la pantalla de login
                                color = CatamelMaroon, // color vino, distinto al teal del resto de la pantalla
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
}

@Preview(showBackground = true, widthDp = 360, heightDp = 900)
@Composable
private fun RegisterScreenPreview() {
    Taller1pvs2Theme {
        RegisterScreen()
    }
}

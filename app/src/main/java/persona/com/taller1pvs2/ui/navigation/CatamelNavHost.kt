package persona.com.taller1pvs2.ui.navigation // paquete de navegación

import androidx.compose.runtime.Composable // permite declarar funciones @Composable
import androidx.compose.ui.Modifier // tipo usado para pasar modificadores de layout al NavHost
import androidx.navigation.NavHostController // controlador que maneja la pila de pantallas (back stack)
import androidx.navigation.compose.NavHost // contenedor que dibuja la pantalla asociada a la ruta actual
import androidx.navigation.compose.composable // función para declarar cada pantalla dentro del NavHost
import androidx.navigation.compose.rememberNavController // crea y recuerda el NavHostController entre recomposiciones
import persona.com.taller1pvs2.ui.screens.forgotpassword.ForgotPasswordScreen // pantalla de recuperar contraseña
import persona.com.taller1pvs2.ui.screens.login.LoginScreen // pantalla de inicio de sesión
import persona.com.taller1pvs2.ui.screens.register.RegisterScreen // pantalla de registro

@Composable
fun CatamelNavHost( // composable raíz que arma el grafo de navegación de la app
    navController: NavHostController = rememberNavController(), // controlador por defecto, reutilizable si se pasa uno externo
    modifier: Modifier = Modifier // modifier por defecto, sin restricciones extra
) {
    NavHost( // declara el grafo: qué pantalla mostrar según la ruta activa
        navController = navController, // le pasamos el controlador que gobierna la pila de pantallas
        startDestination = CatamelDestinations.LOGIN, // la app arranca siempre en el login
        modifier = modifier // se propaga el modifier recibido
    ) {
        composable(CatamelDestinations.LOGIN) { // registra la ruta "login" dentro del grafo
            LoginScreen( // se muestra la pantalla de login
                onLoginClick = { _, _ -> }, // por ahora no navega a ningún lado al iniciar sesión (falta backend)
                onForgotPasswordClick = { // se ejecuta al tocar "¿Olvidé mi contraseña?"
                    navController.navigate(CatamelDestinations.FORGOT_PASSWORD) // navega a la pantalla de recuperar contraseña
                },
                onCreateAccountClick = { // se ejecuta al tocar "Crear cuenta"
                    navController.navigate(CatamelDestinations.REGISTER) // navega a la pantalla de registro
                }
            )
        }

        composable(CatamelDestinations.REGISTER) { // registra la ruta "register" dentro del grafo
            RegisterScreen( // se muestra la pantalla de registro
                onRegisterClick = { _, _, _, _ -> // se ejecuta al tocar "Registrarse"
                    navController.popBackStack() // vuelve a la pantalla anterior (login) tras registrarse
                },
                onLoginClick = { // se ejecuta al tocar "Inicia sesión"
                    navController.popBackStack() // vuelve a la pantalla anterior (login)
                }
            )
        }

        composable(CatamelDestinations.FORGOT_PASSWORD) { // registra la ruta "forgot_password" dentro del grafo
            ForgotPasswordScreen( // se muestra la pantalla de recuperar contraseña
                onBackClick = { // se ejecuta al tocar la flecha de volver
                    navController.popBackStack() // vuelve a la pantalla anterior (login)
                },
                onSendInstructionsClick = { // se ejecuta al tocar "Enviar instrucciones"
                    navController.popBackStack() // vuelve a la pantalla anterior (login) tras enviar el correo
                },
                onLoginClick = { // se ejecuta al tocar "Inicia sesión"
                    navController.popBackStack() // vuelve a la pantalla anterior (login)
                }
            )
        }
    }
}

package persona.com.taller1pvs2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import persona.com.taller1pvs2.ui.navigation.CatamelNavHost // added: NavHost con el grafo de navegación (login, registro, recuperar contraseña)
import persona.com.taller1pvs2.ui.theme.Taller1pvs2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Taller1pvs2Theme {
                CatamelNavHost() // added: reemplaza la pantalla de saludo por el grafo de navegación real
            }
        }
    }
}
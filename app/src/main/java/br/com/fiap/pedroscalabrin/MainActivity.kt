package br.com.fiap.pedroscalabrin

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import br.com.fiap.pedroscalabrin.screens.*
import br.com.fiap.pedroscalabrin.ui.theme.GS_PedroScalabrinTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GS_PedroScalabrinTheme {
                AppNavigation()
            }
        }
    }
}

@Composable
fun AppNavigation() {
    var currentScreen by remember { mutableStateOf("login") }

    when (currentScreen) {
        "login" -> LoginScreen(
            onLoginSuccess = { currentScreen = "menu" }
        )
        "menu" -> MenuScreen(
            onCalcularIMC = { currentScreen = "imc" },
            onCalcularRMC = { currentScreen = "rmc" },
            onEquipe = { currentScreen = "equipe" }
        )
        "imc" -> IMCScreen(
            onVoltar = { currentScreen = "menu" }
        )
        "rmc" -> RMCScreen(
            onVoltar = { currentScreen = "menu" }
        )
        "equipe" -> EquipeScreen(
            onVoltar = { currentScreen = "menu" }
        )
    }
}
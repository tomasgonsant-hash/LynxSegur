package com.example.lynxsegur

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.navigation.compose.rememberNavController
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.view.LynxSegurNav

// Classe principal da aplicação que serve de ponto de entrada
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Ativa o design de ecrã inteiro (edge-to-edge)
        enableEdgeToEdge()
        setContent {
            LynxSegurTheme {
                // Controlador de navegação para gerir as trocas de ecrã
                val navController = rememberNavController()
                Box(modifier = Modifier.fillMaxSize()) {
                    // Imagem de fundo presente em toda a aplicação
                    Image(
                        painter = painterResource(id = R.drawable.background),
                        contentDescription = null,
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier.fillMaxSize(),
                    )
                    // Chama o componente centralizador da navegação
                    LynxSegurNav(navController, this@MainActivity)
                }
            }
        }
    }
}

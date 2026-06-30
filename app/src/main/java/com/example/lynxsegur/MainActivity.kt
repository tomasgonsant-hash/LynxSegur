package com.example.lynxsegur

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import kotlinx.serialization.Serializable
import com.example.lynxsegur.view.LynxSegur
import com.example.lynxsegur.view.Login
import com.example.lynxsegur.view.Register
import com.example.lynxsegur.view.ResetPassword
import com.example.lynxsegur.view.MainApp
import com.example.lynxsegur.view.CamerasApp
import com.example.lynxsegur.view.CameraApp
import com.example.lynxsegur.view.AlertsApp
import com.example.lynxsegur.AlertApp
import com.example.lynxsegur.view.AlertApp


@Serializable object LynxSegur
@Serializable object Login
@Serializable object Register
@Serializable object ResetPassword
@Serializable object MainApp
@Serializable object CamerasApp
@Serializable data class CameraApp(val id: Int)
@Serializable object AlertsApp
@Serializable object AlertApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LynxSegurTheme {
                val navController = rememberNavController()
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.background),
                        contentDescription = null,
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier.fillMaxSize()
                    )
                    NavHost(navController = navController, startDestination = LynxSegur) {
                        composable<LynxSegur> { LynxSegur(navController) }
                        composable<Login> { Login(navController) }
                        composable<Register> { Register(navController) }
                        composable<MainApp> { MainApp(navController)}
                        composable<ResetPassword> {ResetPassword(navController)}
                        composable<CamerasApp> {CamerasApp(navController)}
                        composable<CameraApp> { backStackEntry ->
                            val data: CameraApp = backStackEntry.toRoute()
                            CameraApp(
                                navController,
                                data
                            )
                        }
                        composable<AlertsApp> {AlertsApp(navController)}
                        composable<AlertApp> { AlertApp(navController) }
                    }
                }
            }
        }
    }
}


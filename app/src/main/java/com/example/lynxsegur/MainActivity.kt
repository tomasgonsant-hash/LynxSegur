package com.example.lynxsegur

import android.os.Bundle
import android.service.controls.Control
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import kotlinx.serialization.Serializable
import androidx.compose.material3.ButtonDefaults


@Serializable object LynxSegur

@Serializable object Login

@Serializable object Register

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
                    }
                }
            }
        }
    }
}

@Composable
fun LynxSegur(navController: NavHostController){
    val icon = painterResource(R.drawable.lynxsegur)


    Column(
        modifier = Modifier.fillMaxSize().padding(56.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = icon,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.height(416.dp)
        )

        Spacer(modifier = Modifier.height(56.dp))

        Button(
            onClick = {navController.navigate(Login)},
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE6AA05)
            )
        ) {
            Text("Login", fontSize = 20.sp, color = Color.Black)
        }

        Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {navController.navigate(Register)},
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE6AA05)
            )
        ) {
            Text("Sign In", fontSize = 20.sp, color = Color.Black)
        }
    }
}

@Composable
fun Login(navController: NavHostController){

}

@Composable
fun Register(navController: NavController){

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LynxSegurPreview(){
    val navController = rememberNavController()
    LynxSegurTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            LynxSegur(navController)
        }
    }
}
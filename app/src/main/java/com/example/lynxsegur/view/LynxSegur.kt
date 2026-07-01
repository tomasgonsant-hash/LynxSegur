package com.example.lynxsegur.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.lynxsegur.R
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.ui.theme.aldrich

// Ecrã inicial de boas-vindas da aplicação LynxSegur
@Composable
fun LynxSegur(navController: NavHostController){
    val icon = painterResource(R.drawable.icon_logo_novo)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 40.dp, vertical = 60.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Logótipo central da aplicação
        Image(
            painter = icon,
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.height(250.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        // Nome da aplicação com fonte personalizada
        Text(
            text = "LynxSegur",
            color = Color(0xFFE6AA05),
            fontSize = 48.sp,
            fontFamily = aldrich
        )
        Spacer(modifier = Modifier.height(60.dp))

        // Botão para navegar para o ecrã de login
        Button(
            onClick = {navController.navigate(LoginRoute)},
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE6AA05)
            ),
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text(
                text = "Login",
                fontSize = 20.sp,
                color = Color.Black,
                fontFamily = aldrich
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Botão para navegar para o ecrã de registo (Sign In)
        Button(
            onClick = {navController.navigate(RegisterRoute)},
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE6AA05)
            ),
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text(
                text = "Sign In",
                fontSize = 20.sp,
                color = Color.Black,
                fontFamily = aldrich
            )
        }
    }
}

// Visualização prévia do ecrã de boas-vindas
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

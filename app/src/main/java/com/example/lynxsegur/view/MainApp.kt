package com.example.lynxsegur.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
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
import com.example.lynxsegur.AlertsApp
import com.example.lynxsegur.CamerasApp
import com.example.lynxsegur.R
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.ui.theme.aldrich

@Composable
fun MainApp(navController: NavHostController){
    val acc = painterResource(R.drawable.person)
    val notif = painterResource(R.drawable.notifications)
    val hamb = painterResource(R.drawable.hamburg)
    val cam = painterResource(R.drawable.camera)
    val contCam = painterResource(R.drawable.test1)
    val alert = painterResource(R.drawable.alert)

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Row(
            modifier = Modifier
                .background(Color(0xFFE6AA05))
                .height(120.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Spacer(modifier = Modifier.width(24.dp))
            Image(
                painter = acc,
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .height(70.dp)
                    .width(40.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
            Image(
                painter = notif,
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .height(70.dp)
                    .width(40.dp)
            )
            Spacer(modifier = Modifier.weight(1f))
            Image(
                painter = hamb,
                contentDescription = "Menu Hamburguer",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .height(70.dp)
                    .width(40.dp)
            )
            Spacer(modifier = Modifier.width(24.dp))
        }

        Column(
            modifier = Modifier
                .padding(32.dp)

        ) {
            Spacer(modifier = Modifier.height(120.dp))

            Button(
                onClick = { navController.navigate(CamerasApp) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE6AA05)
                ),
                modifier = Modifier
                    .height(160.dp)
                    .fillMaxWidth()
            ) {
                Image(
                    painter = cam,
                    contentDescription = "Icon Camara",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .height(60.dp)
                        .width(50.dp)
                )

                Spacer(modifier = Modifier.width(48.dp))

                Image(
                    painter = contCam,
                    contentDescription = "Conteudo Camara",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .height(100.dp)
                        .width(200.dp)
                )
            }
            Spacer(modifier = Modifier.height(80.dp))

            Button(
                onClick = { navController.navigate(AlertsApp) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE6AA05)
                ),
                modifier = Modifier
                    .height(80.dp)
                    .fillMaxWidth(),

                ) {
                Box(
                    modifier = Modifier.fillMaxWidth()
                ){
                    Image(
                        painter = alert,
                        contentDescription = "Icon Alertas",
                        modifier = Modifier
                            .size(50.dp)
                            .align(Alignment.CenterStart)
                    )

                    Text(
                        text = "Alerts",
                        fontSize = 32.sp,
                        color = Color.Black,
                        fontFamily = aldrich,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier
                .background(Color(0xFFE6AA05))
                .height(80.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.End
        ) {

        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun MainAppPreview(){
    val navController = rememberNavController()
    LynxSegurTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            MainApp(navController)
        }
    }
}
package com.example.lynxsegur.view

import android.net.Uri
import android.widget.VideoView
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.lynxsegur.AlertsApp
import com.example.lynxsegur.CamerasApp
import com.example.lynxsegur.MainApp
import com.example.lynxsegur.R
import com.example.lynxsegur.ui.theme.aldrich
import com.example.lynxsegur.viewmodel.AlertsViewModel


@Composable
fun AlertApp(
    navController: NavHostController,
    viewModel: AlertsViewModel = viewModel(LocalActivity.current as ComponentActivity)
) {
    val alert = viewModel.activeAlert

    val icon = painterResource(R.drawable.icon_logo_novo)
    val hamb = painterResource(R.drawable.hamburg)
    val alertIcon = painterResource(R.drawable.alert)
    val cam = painterResource(R.drawable.camera)
    val profl = painterResource(R.drawable.person)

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
                painter = icon,
                contentDescription = "Icon App",
                modifier = Modifier
                    .height(70.dp)
                    .width(40.dp)
                    .clickable { navController.navigate(MainApp) }
            )
            Spacer(modifier = Modifier.weight(1f))
            Image(
                painter = hamb,
                contentDescription = "Menu",
                modifier = Modifier
                    .height(70.dp)
                    .width(40.dp)
            )
            Spacer(modifier = Modifier.width(24.dp))
        }

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.Top
        ) {
            Spacer(modifier = Modifier.height(40.dp))

            if(alert != null) {
                Text(
                    text = "Alert: ${alert.cameraName}",
                    fontFamily = aldrich,
                    fontSize = 24.sp,
                    color = Color(0xFFE6AA05)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Box(
                    modifier = Modifier
                        .height(350.dp)
                        .fillMaxSize()
                        .background(Color.Black),
                    contentAlignment = Alignment.Center
                ) {
                    AndroidView(
                        factory = { context ->
                            VideoView(context).apply {
                                setVideoURI(Uri.parse("android.resource://${context.packageName}/${alert.videoRes}"))
                                setOnPreparedListener { it.isLooping = true }
                                start()
                            }
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.height(40.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    Button(
                        onClick = {
                            viewModel.resolveAlert(alert.id, false)
                            navController.popBackStack()
                        },
                        modifier = Modifier.size(80.dp),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Green)
                    ) {
                        Text(
                            text = "F",
                            color = Color.Black,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = aldrich
                        )
                    }

                    Button(
                        onClick = {
                            viewModel.resolveAlert(alert.id, true)
                            navController.popBackStack() // Volta para a lista
                        },
                        modifier = Modifier.size(80.dp),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                    ) {
                        Text(
                            text = "V",
                            color = Color.White,
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = aldrich
                        )
                    }
                }
            } else {
                Text(
                    text = "No alert found!!!",
                    color = Color.White,
                    fontFamily = aldrich
                )
            }
        }

        Row(
            modifier = Modifier.background(Color(0xFFE6AA05)).height(120.dp).fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Box(
                modifier = Modifier.size(60.dp).offset(y = (-15).dp)
                    .background(Color(0xFF936C00), shape = RoundedCornerShape(12.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(painter = alertIcon, contentDescription = null, modifier = Modifier.size(40.dp))
            }

            Image(
                painter = cam,
                contentDescription = null,
                modifier = Modifier.height(70.dp).width(40.dp).offset(y = (-15).dp)
                    .clickable { navController.navigate(CamerasApp) }
            )

            Image(
                painter = profl,
                contentDescription = null,
                modifier = Modifier.height(70.dp).width(40.dp).offset(y = (-15).dp)
            )
        }

    }
}
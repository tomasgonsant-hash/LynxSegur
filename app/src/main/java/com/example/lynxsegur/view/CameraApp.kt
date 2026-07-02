package com.example.lynxsegur.view

import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.lynxsegur.view.CameraAppRoute
import com.example.lynxsegur.view.AlertsAppRoute
import com.example.lynxsegur.view.MainAppRoute
import com.example.lynxsegur.view.SettingsAppRoute
import com.example.lynxsegur.viewmodel.AlertsViewModel
import com.example.lynxsegur.R
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.ui.theme.aldrich
import com.example.lynxsegur.viewmodel.CamerasViewModel
import android.net.Uri
import android.widget.VideoView
import androidx.compose.ui.viewinterop.AndroidView

// Ecrã de visualização individual de uma câmara
@Composable
fun CameraApp(
    navController: NavHostController,
    cameraData: CameraAppRoute,
    viewModel: CamerasViewModel = viewModel(LocalActivity.current as ComponentActivity),
    alertsViewModel: AlertsViewModel = viewModel(LocalActivity.current as ComponentActivity)
){
    // Recursos gráficos do ecrã
    val ico = painterResource(R.drawable.icon_logo_novo)
    val hamb = painterResource(R.drawable.hamburg)
    val back = painterResource(R.drawable.back)
    val warning = painterResource(R.drawable.warning)
    val next = painterResource(R.drawable.next)
    val alert = painterResource(R.drawable.alert)
    val cam = painterResource(R.drawable.camera)
    val profl = painterResource(R.drawable.person)

    // Estado para controlar a visibilidade do menu lateral
    var showMenu by remember { mutableStateOf(false) }

    // Lógica para simular diferentes cenários de vídeo (Normal, Falso ou Alerta)
    val videoType = remember(cameraData.id) {
        val random = (0..100).random()
        when {
            random < 70 -> 0 // Cenário Normal
            random < 90 -> 1 // Cenário Falso (Suspeito mas inofensivo)
            else -> 2        // Cenário de Alerta Real
        }
    }

    // Procura a câmara atual e a sua posição na lista
    val camera = viewModel.list.find { it.id == cameraData.id }
    val currentIndex = viewModel.list.indexOfFirst { it.id == cameraData.id }
    val totalCameras = viewModel.list.size

    // Determina qual recurso de vídeo exibir com base no tipo sorteado
    val videoRes = when(videoType){
        1 -> camera?.videoFake ?: R.raw.front
        2 -> camera?.videoAlert ?: R.raw.front
        else -> camera?.videoNormal ?: R.raw.front
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Barra superior de navegação
            Row(
                modifier = Modifier
                    .background(Color(0xFFE6AA05))
                    .height(120.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(modifier = Modifier.width(24.dp))
                Image(
                    painter = ico,
                    contentDescription = "App Icon",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .height(70.dp)
                        .width(40.dp)
                        .clickable { navController.navigate(MainAppRoute) }
                )

                Spacer(modifier = Modifier.weight(1f))

                Image(
                    painter = hamb,
                    contentDescription = "Hamburger Menu",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .height(70.dp)
                        .width(40.dp)
                        .clickable { showMenu = true }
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

                // Exibe informações da câmara se encontrada
                if (camera != null) {
                    Text(
                        text = "Name: ${camera.name}",
                        fontFamily = aldrich,
                        fontSize = 20.sp,
                        color = Color(0xFFE6AA05)
                    )
                    Text(
                        text = "Location: ${camera.local}",
                        fontFamily = aldrich,
                        fontSize = 20.sp,
                        color = Color(0xFFE6AA05)
                    )
                } else {
                    Text(
                        text = "Camera not found",
                        color = Color(0xFFE6AA05),
                        fontFamily = aldrich,
                        fontSize = 20.sp
                    )
                }

                // Reprodutor de vídeo integrado via AndroidView
                Box(
                    modifier = Modifier
                        .height(350.dp)
                        .fillMaxWidth()
                        .background(Color.Black),
                    contentAlignment = Alignment.Center
                ) {
                    AndroidView(
                        factory = { context ->
                            VideoView(context).apply {
                                setVideoURI(Uri.parse("android.resource://${context.packageName}/$videoRes"))
                                setOnPreparedListener { it.isLooping = true }
                                start()
                            }
                        },
                        update = { videoView ->
                            videoView.setVideoURI(Uri.parse("android.resource://${videoView.context.packageName}/$videoRes"))
                            videoView.start()
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Spacer(modifier = Modifier.height(40.dp))

                // Controlos de navegação entre câmaras e botão de pânico
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    // Navega para a câmara anterior
                    Button(
                        onClick = {
                            if (totalCameras > 0) {
                                val prevIndex =
                                    if (currentIndex > 0) currentIndex - 1 else totalCameras - 1
                                val prevId = viewModel.list[prevIndex].id
                                navController.navigate(CameraAppRoute(prevId))
                            }
                        },
                        modifier = Modifier.size(60.dp),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFE6AA05)
                        ),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Image(
                            painter = back,
                            contentDescription = "Back button",
                            modifier = Modifier.size(30.dp)
                        )
                    }

                    // Botão para disparar um alerta manualmente
                    Button(
                        onClick = {
                            if (camera != null) {
                                viewModel.triggerAlarm(camera, videoRes)
                                navController.navigate(AlertsAppRoute)
                            }
                        },
                        modifier = Modifier.size(60.dp),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFFF3131)
                        ),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Image(
                            painter = warning,
                            contentDescription = "Warning button",
                            modifier = Modifier.size(30.dp)
                        )
                    }

                    // Navega para a próxima câmara
                    Button(
                        onClick = {
                            if (totalCameras > 0) {
                                val nextIndex = (currentIndex + 1) % totalCameras
                                val nextId = viewModel.list[nextIndex].id
                                navController.navigate(CameraAppRoute(nextId))
                            }
                        },
                        modifier = Modifier.size(60.dp),
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFFE6AA05)
                        ),
                        contentPadding = PaddingValues(0.dp)
                    ) {
                        Image(
                            painter = next,
                            contentDescription = "Next button",
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }
            }

            // Barra inferior de navegação global
            Row(
                modifier = Modifier
                    .background(Color(0xFFE6AA05))
                    .height(120.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                Image(
                    painter = alert,
                    contentDescription = "Alerts",
                    modifier = Modifier
                        .height(70.dp)
                        .width(40.dp)
                        .offset(y = (-15).dp)
                        .clickable { navController.navigate(AlertsAppRoute) }
                )

                // Destaque visual da secção de câmaras ativa
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .offset(y = (-15).dp)
                        .background(
                            Color(0xFF936C00),
                            shape = RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = cam,
                        contentDescription = null,
                        modifier = Modifier
                            .size(40.dp)
                    )
                }

                Image(
                    painter = profl,
                    contentDescription = null,
                    modifier = Modifier
                        .height(70.dp)
                        .width(40.dp)
                        .offset(y = (-15).dp)
                        .clickable { navController.navigate(SettingsAppRoute) }
                )
            }
        }

        // Componente do menu lateral
        SideMenu(
            visible = showMenu,
            onClose = { showMenu = false },
            navController = navController,
            userRole = alertsViewModel.userRole
        )
    }
}

// Pré-visualização do ecrã individual de câmara
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CameraAppPreview(){
    val navController = rememberNavController()

    LynxSegurTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            CameraApp(
                navController,
                cameraData = CameraAppRoute(1),
                viewModel = viewModel()
            )
        }
    }
}

package com.example.lynxsegur.view

import android.net.Uri
import android.widget.VideoView
import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.lynxsegur.R
import com.example.lynxsegur.model.UserRole
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.ui.theme.aldrich
import com.example.lynxsegur.viewmodel.CamerasViewModel

// Ecrã principal da aplicação após login bem-sucedido
@Composable
fun MainApp(
    navController: NavHostController,
    viewModel: CamerasViewModel = viewModel(LocalActivity.current as ComponentActivity)
){
    // Carregamento dos recursos gráficos necessários
    val acc = painterResource(R.drawable.person)
    val notif = painterResource(R.drawable.notifications)
    val hamb = painterResource(R.drawable.hamburg)
    val cam = painterResource(R.drawable.camera)
    val alert = painterResource(R.drawable.alert)

    // Obtém a primeira câmara da lista para pré-visualização no botão
    val firstCamera = viewModel.list.firstOrNull()

    // Estado para controlar a visibilidade do menu lateral
    var showMenu by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Barra superior personalizada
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
                // Ícone para abrir o menu lateral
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
                    .padding(32.dp)

            ) {
                Spacer(modifier = Modifier.height(120.dp))

                // Botão de acesso rápido à lista de câmaras
                Button(
                    onClick = { navController.navigate(CamerasAppRoute) },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFE6AA05)
                    ),
                    modifier = Modifier
                        .height(160.dp)
                        .fillMaxWidth()
                ) {
                    Image(
                        painter = cam,
                        contentDescription = "Camera Icon",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .height(60.dp)
                            .width(50.dp)
                    )

                    Spacer(modifier = Modifier.width(48.dp))

                    // Exibe a pré-visualização em vídeo se existir pelo menos uma câmara
                    if (firstCamera != null) {
                        Box(
                            modifier = Modifier
                                .height(100.dp)
                                .width(200.dp)
                                .background(Color.Black),
                            contentAlignment = Alignment.Center
                        ) {
                            AndroidView(
                                factory = { context ->
                                    VideoView(context).apply {
                                        setVideoURI(Uri.parse("android.resource://${context.packageName}/${firstCamera.videoNormal}"))
                                        setOnPreparedListener { it.isLooping = true }
                                        start()
                                    }
                                },
                                update = { videoView ->
                                    videoView.setVideoURI(Uri.parse("android.resource://${videoView.context.packageName}/${firstCamera.videoNormal}"))
                                    videoView.start()
                                },
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    } else {
                        // Espaço reservado se não houver câmaras
                        Spacer(modifier = Modifier.width(200.dp))
                    }
                }
                Spacer(modifier = Modifier.height(80.dp))

                // Botão de acesso rápido à lista de alertas
                Button(
                    onClick = { navController.navigate(AlertsAppRoute) },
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
                            contentDescription = "Alerts Icon",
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

            // Barra de navegação inferior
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
                    contentDescription = null,
                    modifier = Modifier
                        .height(70.dp)
                        .width(40.dp)
                        .offset(y = (-15).dp)
                        .clickable { navController.navigate(AlertsAppRoute) }
                )

                Image(
                    painter = cam,
                    contentDescription = null,
                    modifier = Modifier
                        .height(70.dp)
                        .width(40.dp)
                        .offset(y = (-15).dp)
                        .clickable { navController.navigate(CamerasAppRoute) }
                )

                Image(
                    painter = acc,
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
            userRole = UserRole.USER
        )
    }
}

// Pré-visualização do ecrã principal no editor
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

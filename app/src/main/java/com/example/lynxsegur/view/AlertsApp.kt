package com.example.lynxsegur.view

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.lynxsegur.R
import com.example.lynxsegur.model.UserRole
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.ui.theme.aldrich
import com.example.lynxsegur.viewmodel.AlertsViewModel
import com.example.lynxsegur.view.MainAppRoute
import com.example.lynxsegur.view.AlertAppRoute
import com.example.lynxsegur.view.CamerasAppRoute
import com.example.lynxsegur.view.SettingsAppRoute
import java.text.SimpleDateFormat
import java.util.*

// Função auxiliar para formatar carimbos de data/hora
fun formatTimeStamp(timestamp: Long, pattern: String): String {
    val date = Date(timestamp)
    val sdf = SimpleDateFormat(pattern, Locale.getDefault())
    return sdf.format(date)
}

// Ecrã de listagem de alertas de segurança
@Composable
fun AlertsApp(
    navController: NavHostController,
    viewModel: AlertsViewModel = viewModel(LocalActivity.current as ComponentActivity)
){
    // Recursos de imagem
    val icon = painterResource(R.drawable.icon_logo_novo)
    val hamb = painterResource(R.drawable.hamburg)
    val alert = painterResource(R.drawable.alert)
    val cam = painterResource(R.drawable.camera)
    val profl = painterResource(R.drawable.person)

    // Observação da lista de alertas em tempo real
    val alerts by viewModel.alertsList.collectAsState()

    // Estado do menu lateral
    var showMenu by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Barra superior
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

            Spacer(modifier = Modifier.height(16.dp))

            // Título centrado do ecrã
            Text(
                text = "Alerts",
                color = Color(0xFFE6AA05),
                fontSize = 40.sp,
                fontFamily = aldrich,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Botão para limpar alertas falsos da lista
            Button(
                onClick = { viewModel.clearFalseAlerts() },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 32.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE6AA05)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text(
                    text = "Clear False Alerts",
                    fontFamily = aldrich,
                    color = Color.Black
                )
            }

            // Lista rolável de alertas registados
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(alerts) { alert ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                viewModel.selectAlert(alert.id)
                                navController.navigate(AlertAppRoute)
                            },
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = alert.cameraName,
                            color = Color.White,
                            fontFamily = aldrich,
                            fontSize = 18.sp,
                            modifier = Modifier.width(80.dp)
                        )

                        Text(text = "|", color = Color.White)

                        Text(
                            text = formatTimeStamp(alert.timestamp, "dd/MM/yyyy"),
                            color = Color.White,
                            fontFamily = aldrich,
                            fontSize = 18.sp
                        )

                        // Indicador visual do estado do alerta (V=Verdadeiro, F=Falso, O=Pendente)
                        val (letra, cor) = when (alert.status) {
                            "TRUE" -> "V" to Color.Red
                            "FALSE" -> "F" to Color.Green
                            else -> "O" to Color.Gray
                        }

                        Text(
                            text = letra,
                            color = cor,
                            fontFamily = aldrich,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Barra de navegação inferior
            Row(
                modifier = Modifier
                    .background(Color(0xFFE6AA05))
                    .height(120.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                // Destaque para o ecrã de alertas ativo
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
                        painter = alert,
                        contentDescription = null,
                        modifier = Modifier
                            .size(40.dp)
                    )
                }

                // Opção de câmaras oculta para administradores
                if (viewModel.userRole != UserRole.ADMIN) {
                    Image(
                        painter = cam,
                        contentDescription = null,
                        modifier = Modifier
                            .height(70.dp)
                            .width(40.dp)
                            .offset(y = (-15).dp)
                        .clickable { navController.navigate(CamerasAppRoute) }
                    )
                } else {
                    Spacer(modifier = Modifier.width(40.dp))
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
            userRole = viewModel.userRole
        )
    }
}

// Pré-visualização do ecrã de alertas
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun AlertsAppPreview(){
    val navController = rememberNavController()
    LynxSegurTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            AlertsApp(navController)
        }
    }
}

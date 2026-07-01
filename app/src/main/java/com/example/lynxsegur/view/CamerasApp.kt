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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import com.example.lynxsegur.R
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.ui.theme.aldrich
import com.example.lynxsegur.viewmodel.CamerasViewModel
import com.example.lynxsegur.model.UserRole

// Ecrã que lista todas as câmaras associadas ao utilizador
@Composable
fun CamerasApp(
    navController: NavHostController,
    viewModel: CamerasViewModel = viewModel(LocalActivity.current as ComponentActivity)
) {
    // Carregamento dos ícones do ecrã
    val ico = painterResource(R.drawable.icon_logo_novo)
    val hamb = painterResource(R.drawable.hamburg)
    val alert = painterResource(R.drawable.alert)
    val cam = painterResource(R.drawable.camera)
    val profl = painterResource(R.drawable.person)

    // Estados para o formulário de adição de novas câmaras
    var showForm by remember { mutableStateOf(false) }
    var newName by remember { mutableStateOf("") }
    var newLocal by remember { mutableStateOf("") }

    // Estado para o menu lateral
    var showMenu by remember { mutableStateOf(false) }

    // Garante que o ID do utilizador está definido para carregar os dados corretos
    LaunchedEffect(Unit) {
    }

    // Lista de câmaras obtida do ViewModel
    val camList = viewModel.list

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            // Barra superior com navegação para a home e abertura do menu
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

            Spacer(modifier = Modifier.height(64.dp))

            // Lista rolável de câmaras
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally,

                ) {
                item {
                    Text(
                        text = "Cameras",
                        fontSize = 32.sp,
                        color = Color(0xFFE6AA05),
                        fontFamily = aldrich
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                }

                // Renderização de cada câmara na lista
                items(camList) { camera ->
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Botão principal da câmara
                        Button(
                            onClick = {
                                navController.navigate(CameraAppRoute(id = camera.id))
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(100.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (camera.isOnline) Color(0xFFE6AA05) else Color.Gray
                            )
                        ) {
                            Box(
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Image(
                                    painter = cam,
                                    contentDescription = "Camera Icon",
                                    modifier = Modifier
                                        .size(40.dp)
                                        .align(Alignment.CenterStart)
                                )
                                Column(
                                    modifier = Modifier.align(Alignment.Center),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {

                                    Text(
                                        text = camera.name,
                                        fontSize = 20.sp,
                                        color = Color.Black,
                                        fontFamily = aldrich
                                    )
                                    Text(
                                        text = camera.local,
                                        fontSize = 20.sp,
                                        color = Color.Black,
                                        fontFamily = aldrich
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        // Botão para remover a câmara
                        Image(
                            painter = painterResource(R.drawable.trash),
                            contentDescription = "Delete Camera",
                            modifier = Modifier
                                .size(32.dp)
                                .clickable { viewModel.removeCamera(camera) }
                        )
                    }
                }
                
                // Secção para adicionar nova câmara
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = {
                            showForm = !showForm
                        },
                        colors = ButtonDefaults
                            .buttonColors(Color(0xFFE6AA05))
                    ) {
                        Text(
                            if (showForm) "Cancel" else "Add Camera",
                            color = Color.Black,
                            fontSize = 24.sp,
                            fontFamily = aldrich
                        )
                    }

                    // Formulário de registo de nova câmara
                    if (showForm) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            TextField(
                                value = newName,
                                onValueChange = { newName = it },
                                label = {
                                    Text(
                                        text = "Name of Camera",
                                        color = Color.Black,
                                        fontFamily = aldrich
                                    )
                                },
                                colors = TextFieldDefaults.colors(
                                    focusedTextColor = Color.Black,
                                    unfocusedTextColor = Color.Black,
                                    focusedContainerColor = Color(0xFFE6AA05),
                                    unfocusedContainerColor = Color(0xFFE6AA05),
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent
                                )
                            )
                            Spacer(modifier = Modifier.height(24.dp))
                            Text(
                                text = "Select Location:",
                                fontFamily = aldrich,
                                color = Color(0xFFE6AA05)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            // Botões de seleção de localização pré-definida
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceEvenly
                            ) {
                                listOf("Entrance door", "Living Room", "Backyard").forEach { option ->
                                    Button(
                                        onClick = { newLocal = option },
                                        colors = ButtonDefaults.buttonColors(
                                            containerColor = if (newLocal == option) Color(0xFF936C00) else Color(
                                                0xFFE6AA05
                                            )
                                        ),
                                        contentPadding = PaddingValues(horizontal = 8.dp)
                                    ) {
                                        Text(
                                            text = option,
                                            fontFamily = aldrich,
                                            fontSize = 12.sp,
                                            color = Color.Black
                                        )
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(24.dp))
                            // Guarda a nova câmara na base de dados
                            Button(
                                onClick = {
                                    if (newName.isNotBlank() && newLocal.isNotBlank()) {
                                        viewModel.addCamera(newName, newLocal)
                                        newName = ""
                                        newLocal = ""
                                        showForm = false
                                    }
                                },
                                colors = ButtonDefaults
                                    .buttonColors(Color(0xFFE6AA05))
                            ) {
                                Text(
                                    text = "Save",
                                    color = Color.Black,
                                    fontSize = 24.sp,
                                    fontFamily = aldrich
                                )
                            }
                        }
                    }
                }
            }

            // Barra inferior de navegação rápida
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

                // Indicação visual de ecrã ativo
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

        // Menu lateral deslizante
        SideMenu(
            visible = showMenu,
            onClose = { showMenu = false },
            navController = navController,
            userRole = UserRole.USER
        )
    }
}

// Pré-visualização do ecrã de câmaras
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun CamerasAppPreview(){
    val navController = rememberNavController()
    LynxSegurTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            CamerasApp(navController)
        }
    }
}

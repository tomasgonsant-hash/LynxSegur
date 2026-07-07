package com.example.lynxsegur.view

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.lynxsegur.view.AlertsAppRoute
import com.example.lynxsegur.view.CamerasAppRoute
import com.example.lynxsegur.view.LoginRoute
import com.example.lynxsegur.view.SettingsAppRoute
import com.example.lynxsegur.R
import com.example.lynxsegur.model.UserRole
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.ui.theme.aldrich
import com.example.lynxsegur.viewmodel.AuthViewModel

// Ecrã de definições do perfil do utilizador
@Composable
fun SettingsApp(navController: NavHostController, viewModel: AuthViewModel) {
    // Dados do utilizador autenticado
    val user = viewModel.currentUser
    val emailPrefix = user?.email?.substringBefore("@") ?: "User"
    
    // Estados para controlo de menus e janelas de diálogo
    var showMenu by remember { mutableStateOf(false) }
    var showEmailDialog by remember { mutableStateOf(false) }
    var showPasswordDialog by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    
    // Estados para edição de dados
    var newEmail by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    var dialogError by remember { mutableStateOf("") }

    // Lançador de atividade para selecionar imagem da galeria
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri ->
        // Guarda a imagem selecionada permanentemente
        uri?.let { viewModel.updateProfileImage(it.toString()) }
    }

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Cabeçalho com ícone de menu
            Row(
                modifier = Modifier
                    .height(120.dp)
                    .fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End
            ) {
                Image(
                    painter = painterResource(R.drawable.hamb_white),
                    contentDescription = "Menu",
                    modifier = Modifier.size(40.dp).clickable { showMenu = true }
                )
                Spacer(modifier = Modifier.width(24.dp))
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Secção de Perfil (Foto e Nome)
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(contentAlignment = Alignment.BottomEnd) {
                    // Exibe foto de perfil ou ícone padrão
                    if (user?.profileImageUri != null) {
                        AsyncImage(
                            model = user.profileImageUri,
                            contentDescription = "Profile Picture",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.size(120.dp).clip(CircleShape).border(2.dp, Color(0xFFE6AA05), CircleShape)
                        )
                    } else {
                        Box(
                            modifier = Modifier.size(120.dp).clip(CircleShape).background(Color(0xFFE6AA05)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                painter = painterResource(R.drawable.person),
                                contentDescription = null,
                                modifier = Modifier.size(60.dp),
                                tint = Color.Black
                            )
                        }
                    }
                    
                    // Botão para editar a foto de perfil
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .background(Color.Black, CircleShape)
                            .border(1.dp, Color(0xFFE6AA05), CircleShape)
                            .clickable { launcher.launch("image/*") }
                            .padding(4.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            painter = painterResource(id = android.R.drawable.ic_menu_edit),
                            contentDescription = "Edit Profile Pic",
                            tint = Color(0xFFE6AA05)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
                
                // Exibe o prefixo do e-mail como nome de utilizador
                Text(
                    text = emailPrefix,
                    color = Color.White,
                    fontSize = 24.sp,
                    fontFamily = aldrich
                )
            }

            Spacer(modifier = Modifier.height(40.dp))

            // Opções de configuração da conta
            Column(modifier = Modifier.padding(horizontal = 32.dp)) {
                Text(
                    text = "User Settings",
                    color = Color(0xFFE6AA05),
                    fontFamily = aldrich,
                    fontSize = 18.sp
                )
                
                Spacer(modifier = Modifier.height(24.dp))

                // Opção para mudar e-mail
                SettingsOption("Change Email") {
                    newEmail = ""
                    dialogError = ""
                    showEmailDialog = true
                }
                
                // Opção para mudar palavra-passe
                SettingsOption("Change Password") {
                    newPassword = ""
                    confirmPassword = ""
                    passwordVisible = false
                    confirmPasswordVisible = false
                    dialogError = ""
                    showPasswordDialog = true
                }
                
                Spacer(modifier = Modifier.height(60.dp))

                // Opção para eliminar conta com confirmação
                Text(
                    text = "Delete account",
                    color = Color.White,
                    fontFamily = aldrich,
                    fontSize = 18.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally).clickable {
                        showDeleteDialog = true
                    }
                )
            }

            Spacer(modifier = Modifier.weight(1f))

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
                    painter = painterResource(R.drawable.alert),
                    contentDescription = "Alerts",
                    modifier = Modifier
                        .height(70.dp)
                        .width(40.dp)
                        .offset(y = (-15).dp)
                        .clickable { navController.navigate(AlertsAppRoute) }
                )
                if (user?.role != UserRole.ADMIN) {
                    Image(
                        painter = painterResource(R.drawable.camera),
                        contentDescription = "Cameras",
                        modifier = Modifier
                            .height(70.dp)
                            .width(40.dp)
                            .offset(y = (-15).dp)
                            .clickable { navController.navigate(CamerasAppRoute) }
                    )
                } else {
                    Spacer(modifier = Modifier.width(40.dp))
                }
                
                // Destaque visual para o ecrã de perfil ativo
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
                        painter = painterResource(R.drawable.person),
                        contentDescription = "Profile",
                        modifier = Modifier
                            .size(40.dp)
                    )
                }
            }
        }

        // Componente do menu lateral
        SideMenu(
            visible = showMenu,
            onClose = { showMenu = false },
            navController = navController,
            userRole = user?.role ?: UserRole.USER
        )

        // Janela de diálogo para alteração de e-mail
        if (showEmailDialog) {
            AlertDialog(
                onDismissRequest = { showEmailDialog = false },
                title = { Text("Change Email", fontFamily = aldrich) },
                text = {
                    Column {
                        TextField(
                            value = newEmail,
                            onValueChange = { newEmail = it },
                            label = { Text("New Email") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (dialogError.isNotEmpty()) {
                            Text(dialogError, color = Color.Red, fontSize = 12.sp)
                        }
                    }
                },
                confirmButton = {
                    Button(onClick = {
                        if (newEmail.endsWith("@gmail.com")) {
                            viewModel.updateEmail(newEmail) { success ->
                                if (success) showEmailDialog = false
                                else dialogError = "Error updating email"
                            }
                        } else {
                            dialogError = "Invalid email"
                        }
                    }) { Text("Save") }
                },
                dismissButton = {
                    TextButton(onClick = { showEmailDialog = false }) { Text("Cancel") }
                }
            )
        }

        // Janela de diálogo para alteração de password
        if (showPasswordDialog) {
            AlertDialog(
                onDismissRequest = { showPasswordDialog = false },
                title = { Text("Change Password", fontFamily = aldrich) },
                text = {
                    Column {
                        TextField(
                            value = newPassword,
                            onValueChange = { newPassword = it },
                            label = { Text("New Password") },
                            modifier = Modifier.fillMaxWidth(),
                            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            trailingIcon = {
                                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                    Icon(
                                        painter = painterResource(id = if (passwordVisible) R.drawable.eye_off else R.drawable.eye),
                                        contentDescription = if (passwordVisible) "Hide password" else "Show password",
                                        tint = Color.Black,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        TextField(
                            value = confirmPassword,
                            onValueChange = { confirmPassword = it },
                            label = { Text("Confirm New Password") },
                            modifier = Modifier.fillMaxWidth(),
                            visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                            trailingIcon = {
                                IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                                    Icon(
                                        painter = painterResource(id = if (confirmPasswordVisible) R.drawable.eye_off else R.drawable.eye),
                                        contentDescription = if (confirmPasswordVisible) "Hide password" else "Show password",
                                        tint = Color.Black,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                            }
                        )
                        if (dialogError.isNotEmpty()) {
                            Text(dialogError, color = Color.Red, fontSize = 12.sp)
                        }
                    }
                },
                confirmButton = {
                    Button(onClick = {
                        if (newPassword.isNotEmpty() && newPassword == confirmPassword) {
                            viewModel.changePassword(newPassword) { success ->
                                if (success) showPasswordDialog = false
                                else dialogError = "Error updating password"
                            }
                        } else {
                            dialogError = "Passwords do not match or empty"
                        }
                    }) { Text("Save") }
                },
                dismissButton = {
                    TextButton(onClick = { showPasswordDialog = false }) { Text("Cancel") }
                }
            )
        }

        // Janela de confirmação para eliminar a conta
        if (showDeleteDialog) {
            AlertDialog(
                onDismissRequest = { showDeleteDialog = false },
                title = { Text("Delete Account", fontFamily = aldrich) },
                text = {
                    Text(
                        "Are you sure you want to delete your account? This action cannot be undone.",
                        fontFamily = aldrich
                    )
                },
                confirmButton = {
                    Button(
                        onClick = {
                            viewModel.deleteAccount {
                                showDeleteDialog = false
                                // Redireciona para o login e limpa o histórico de ecrãs
                                navController.navigate(LoginRoute) {
                                    popUpTo(0) { inclusive = true }
                                }
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                    ) {
                        Text("Delete")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showDeleteDialog = false }) { Text("Cancel") }
                }
            )
        }
    }
}

// Componente para exibir uma opção clicável nas definições
@Composable
fun SettingsOption(text: String, onClick: () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
            .clickable { onClick() },
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = text, color = Color.White, fontFamily = aldrich, fontSize = 18.sp)
        Icon(
            painter = painterResource(id = android.R.drawable.ic_media_play),
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(16.dp)
        )
    }
}

// Visualização prévia do ecrã de definições
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SettingsAppPreview() {
    val navController = rememberNavController()
    LynxSegurTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            SettingsApp(navController, viewModel())
        }
    }
}

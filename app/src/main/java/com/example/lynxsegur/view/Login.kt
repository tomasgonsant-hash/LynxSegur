package com.example.lynxsegur.view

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.IconButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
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
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.lynxsegur.view.AlertsAppRoute
import com.example.lynxsegur.view.MainAppRoute
import com.example.lynxsegur.view.RegisterRoute
import com.example.lynxsegur.view.LynxSegurRoute
import com.example.lynxsegur.view.ResetPasswordRoute
import com.example.lynxsegur.R
import com.example.lynxsegur.model.UserInfo
import com.example.lynxsegur.model.UserRole
import com.example.lynxsegur.viewmodel.AlertsViewModel
import com.example.lynxsegur.viewmodel.CamerasViewModel
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.ui.theme.aldrich
import com.example.lynxsegur.viewmodel.AuthViewModel

// Ecrã de autenticação da aplicação
@Composable
fun Login(navController: NavHostController) {
    // Inicialização dos ViewModels necessários com o contexto da atividade
    val activity = LocalActivity.current as androidx.activity.ComponentActivity
    val authViewModel: AuthViewModel = viewModel(activity)
    val alertsViewModel: AlertsViewModel = viewModel(activity)
    val camerasViewModel: CamerasViewModel = viewModel(activity)
    
    LoginContent(
        onLoginClick = { email, pass, onResult ->
            // Tenta efetuar o login e sincroniza os dados do utilizador se for bem-sucedido
            authViewModel.login(email, pass, { user ->
                if (user != null) {
                    alertsViewModel.currentUserId = user.id
                    alertsViewModel.userRole = user.role
                    camerasViewModel.currentUserId = user.id
                }
                onResult(user)
            })
        },
        onNavigate = { route ->
            navController.navigate(route)
        }
    )
}

// Componente que define a interface visual do login
@Composable
fun LoginContent(
    onLoginClick: (String, String, (UserInfo?) -> Unit) -> Unit,
    onNavigate: (Any) -> Unit
) {
    val icon = painterResource(R.drawable.icon_logo_novo)
    
    // Estados locais para os campos do formulário
    var userName by remember { mutableStateOf("") }
    var passUser by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var errorText by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Barra superior decorativa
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
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .height(70.dp)
                    .width(40.dp)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 56.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(40.dp))

            Text(
                text = "Login",
                color = Color(0xFFE6AA05),
                fontSize = 40.sp,
                fontFamily = aldrich
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Campo de entrada do e-mail
            Text(
                text = "Email",
                color = Color(0xFFE6AA05),
                fontFamily = aldrich
            )
            TextField(
                value = userName,
                onValueChange = { userName = it },
                shape = RoundedCornerShape(24.dp),
                label = { Text("Email", color = Color.Black, fontFamily = aldrich) },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.account_circle),
                        contentDescription = "User Icon",
                        tint = Color.Black,
                        modifier = Modifier.size(32.dp)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                singleLine = true,
                colors = TextFieldDefaults.colors(
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedContainerColor = Color(0xFFE6AA05),
                    unfocusedContainerColor = Color(0xFFE6AA05),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            Spacer(modifier = Modifier.height(48.dp))

            // Campo de entrada da palavra-passe com alternância de visibilidade
            Text(
                text = "Password",
                color = Color(0xFFE6AA05),
                fontFamily = aldrich
            )
            TextField(
                value = passUser,
                onValueChange = { passUser = it },
                shape = RoundedCornerShape(24.dp),
                label = { Text("Password", color = Color.Black, fontFamily = aldrich) },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.lock),
                        contentDescription = "Pass Lock",
                        tint = Color.Black,
                        modifier = Modifier.size(32.dp)
                    )
                },
                trailingIcon = {
                    // Botão para mostrar/esconder o texto da password
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            painter = painterResource(id = if (passwordVisible) R.drawable.eye_off else R.drawable.eye),
                            contentDescription = if (passwordVisible) "Hide password" else "Show password",
                            tint = Color.Black,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                singleLine = true,
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                colors = TextFieldDefaults.colors(
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black,
                    focusedContainerColor = Color(0xFFE6AA05),
                    unfocusedContainerColor = Color(0xFFE6AA05),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent
                )
            )

            // Link para recuperação de palavra-passe
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Forgot your password?",
                    color = Color(0xFFE6AA05),
                    fontFamily = aldrich
                )
                Text(
                    text = "Reset It!",
                    color = Color(0xFFE6AA05),
                    fontFamily = aldrich,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier.clickable {
                        onNavigate(ResetPasswordRoute)
                    }
                )
            }

            // Exibição de mensagens de erro se existirem
            if (errorText.isNotEmpty()) {
                Text(
                    text = errorText,
                    color = Color.Red,
                    fontFamily = aldrich,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Botão de submissão do login
            Button(
                onClick = {
                    if (userName.isEmpty()) {
                        errorText = "Insert an email"
                    } else if (!userName.endsWith("@gmail.com")) {
                        errorText = "Use a valid email"
                    } else if (passUser.isEmpty()) {
                        errorText = "Password cannot be empty"
                    } else {
                        onLoginClick(userName, passUser) { user ->
                            if (user != null) {
                                // Redirecionamento com base no cargo do utilizador
                                if (user.role == UserRole.ADMIN) {
                                    onNavigate(AlertsAppRoute)
                                } else {
                                    onNavigate(MainAppRoute)
                                }
                            } else {
                                errorText = "Incorrect Email or Password!"
                            }
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE6AA05)
                )
            ) {
                Text(
                    text = "Login",
                    fontSize = 24.sp,
                    color = Color.Black,
                    fontFamily = aldrich
                )
            }
            
            // Link para o ecrã de registo
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Don't have an account? ",
                    color = Color(0xFFE6AA05),
                    fontFamily = aldrich
                )
                Text(
                    text = "Sign In",
                    color = Color(0xFFE6AA05),
                    fontFamily = aldrich,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier.clickable {
                        onNavigate(RegisterRoute)
                    }
                )
            }


            Spacer(modifier = Modifier.height(48.dp))

            // Botão para voltar ao ecrã inicial
            Button(
                onClick = { onNavigate(LynxSegurRoute) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE6AA05)
                )
            ) {
                Text(text = "Back",
                    fontSize = 24.sp,
                    color = Color.Black,
                    fontFamily = aldrich
                )
            }
        }
    }
}

// Pré-visualização do ecrã de login
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginPreview() {
    LynxSegurTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            LoginContent(
                onLoginClick = { _, _, _ -> },
                onNavigate = {}
            )
        }
    }
}

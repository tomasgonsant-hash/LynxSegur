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
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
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
import androidx.compose.material3.IconButton
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.lynxsegur.view.MainAppRoute
import com.example.lynxsegur.view.LoginRoute
import com.example.lynxsegur.R
import com.example.lynxsegur.model.UserInfo
import com.example.lynxsegur.model.UserRole
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.ui.theme.aldrich
import com.example.lynxsegur.viewmodel.AlertsViewModel
import com.example.lynxsegur.viewmodel.CamerasViewModel
import com.example.lynxsegur.viewmodel.AuthViewModel

// Ecrã de registo de novos utilizadores
@Composable
fun Register(navController: NavHostController) {
    // Inicialização dos ViewModels partilhados
    val activity = LocalActivity.current as androidx.activity.ComponentActivity
    val authViewModel: AuthViewModel = viewModel(activity)
    val alertsViewModel: AlertsViewModel = viewModel(activity)
    val camerasViewModel: CamerasViewModel = viewModel(activity)
    
    RegisterContent(
        onRegisterClick = { newUser, onSuccess ->
            // Efetua o registo e inicializa a sessão para os outros ecrãs
            authViewModel.register(newUser) { registeredUser ->
                alertsViewModel.currentUserId = registeredUser.id
                alertsViewModel.userRole = registeredUser.role
                camerasViewModel.currentUserId = registeredUser.id
                onSuccess()
            }
        },
        onNavigate = { route ->
            navController.navigate(route)
        }
    )
}

// Interface do formulário de registo
@Composable
fun RegisterContent(
    onRegisterClick: (UserInfo, () -> Unit) -> Unit,
    onNavigate: (Any) -> Unit
) {
    val icon = painterResource(R.drawable.icon_logo_novo)
    
    // Estados locais do formulário
    var userName by remember { mutableStateOf("") }
    var passUser by remember { mutableStateOf("") }
    var confirmPass by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    var isAdmin by remember { mutableStateOf(false) }
    var errorText by remember { mutableStateOf("") }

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
                text = "Sign In",
                color = Color(0xFFE6AA05),
                fontSize = 40.sp,
                fontFamily = aldrich
            )

            Spacer(modifier = Modifier.height(48.dp))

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
                    // Controla a visibilidade da palavra-passe principal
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

            Spacer(modifier = Modifier.height(48.dp))

            Text(
                text = "Confirm Password",
                color = Color(0xFFE6AA05),
                fontFamily = aldrich
            )
            TextField(
                value = confirmPass,
                onValueChange = { confirmPass = it },
                shape = RoundedCornerShape(24.dp),
                label = { Text("Confirm Password", color = Color.Black, fontFamily = aldrich) },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.lock),
                        contentDescription = "Pass Lock",
                        tint = Color.Black,
                        modifier = Modifier.size(32.dp)
                    )
                },
                trailingIcon = {
                    // Controla a visibilidade da confirmação da palavra-passe
                    IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                        Icon(
                            painter = painterResource(id = if (confirmPasswordVisible) R.drawable.eye_off else R.drawable.eye),
                            contentDescription = if (confirmPasswordVisible) "Hide password" else "Show password",
                            tint = Color.Black,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                singleLine = true,
                visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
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

            // Opção para criar conta de administrador (apenas para testes)
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
            ) {
                Checkbox(
                    checked = isAdmin,
                    onCheckedChange = { isAdmin = it },
                    colors = CheckboxDefaults.colors(
                        checkedColor = Color(0xFFE6AA05),
                        uncheckedColor = Color(0xFFE6AA05)
                    )
                )
                Text(
                    text = "Register as Admin",
                    color = Color(0xFFE6AA05),
                    fontFamily = aldrich
                )
            }

            if (errorText.isNotEmpty()) {
                Text(
                    text = errorText,
                    color = Color.Red,
                    fontFamily = aldrich,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Submete o registo do utilizador
            Button(
                onClick = {
                    if (userName.isEmpty()) {
                        errorText = "Email cannot be empty"
                    } else if (!userName.endsWith("@gmail.com")) {
                        errorText = "Invalid email"
                    } else if (passUser != confirmPass) {
                        errorText = "Passwords do not match"
                    } else {
                        val newUser = UserInfo(
                            email = userName,
                            password = passUser,
                            role = if (isAdmin) UserRole.ADMIN else UserRole.USER
                        )
                        onRegisterClick(newUser) {
                            if (isAdmin) {
                                onNavigate(LoginRoute)
                            } else {
                                onNavigate(MainAppRoute)
                            }
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE6AA05)
                )
            ) {
                Text(
                    text = "Register",
                    fontSize = 24.sp,
                    color = Color.Black,
                    fontFamily = aldrich
                )
            }
            
            // Link de regresso para quem já tem conta
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Already have an account?",
                    color = Color(0xFFE6AA05),
                    fontFamily = aldrich
                )
                Text(
                    text = "Login",
                    color = Color(0xFFE6AA05),
                    fontFamily = aldrich,
                    textDecoration = TextDecoration.Underline,
                    modifier = Modifier.clickable {
                        onNavigate(LoginRoute)
                    }
                )
            }

            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}

// Pré-visualização do ecrã de registo
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RegisterPreview() {
    LynxSegurTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            RegisterContent(
                onRegisterClick = { _, _ -> },
                onNavigate = {}
            )
        }
    }
}

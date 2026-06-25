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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.lynxsegur.Login
import com.example.lynxsegur.R
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.ui.theme.aldrich
import com.example.lynxsegur.viewmodel.AuthViewModel

@Composable
fun ResetPassword(navController: NavHostController) {
    val authViewModel: AuthViewModel = viewModel()
    ResetPasswordContent(
        onResetClick = { email, newPass, onResult ->
            authViewModel.resetPassword(email, newPass, onResult)
        },
        onNavigate = { route ->
            navController.navigate(route)
        }
    )
}

@Composable
fun ResetPasswordContent(
    onResetClick: (String, String, (Boolean) -> Unit) -> Unit,
    onNavigate: (Any) -> Unit
) {
    val icon = painterResource(R.drawable.icon_logo_novo)
    var user by remember { mutableStateOf("") }
    var newPass by remember { mutableStateOf("") }
    var confirmPass by remember { mutableStateOf("") }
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
                .padding(56.dp),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "New Password",
                color = Color(0xFFE6AA05),
                fontSize = 32.sp,
                fontFamily = aldrich
            )

            Spacer(modifier = Modifier.height(48.dp))

            Text(
                text = "Email",
                color = Color(0xFFE6AA05),
                fontFamily = aldrich
            )
            TextField(
                value = user,
                onValueChange = { user = it },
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
                text = "New Password",
                color = Color(0xFFE6AA05),
                fontFamily = aldrich
            )
            TextField(
                value = newPass,
                onValueChange = { newPass = it },
                shape = RoundedCornerShape(24.dp),
                label = { Text("New Password", color = Color.Black, fontFamily = aldrich) },
                leadingIcon = {
                    Icon(
                        painter = painterResource(id = R.drawable.lock),
                        contentDescription = "Pass Lock",
                        tint = Color.Black,
                        modifier = Modifier.size(32.dp)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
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
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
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

            if (errorText.isNotEmpty()) {
                Text(
                    text = errorText,
                    color = Color.Red,
                    fontFamily = aldrich,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            Spacer(modifier = Modifier.height(88.dp))

            Button(
                onClick = {
                    if (user.isEmpty()) {
                        errorText = "Email cannot be empty"
                    } else if (newPass.isEmpty()) {
                        errorText = "Password cannot be empty"
                    } else if (newPass != confirmPass) {
                        errorText = "Passwords do not match"
                    } else {
                        onResetClick(user, newPass) { ok ->
                            if (ok) {
                                onNavigate(Login)
                            } else {
                                errorText = "Incorrect data!"
                            }
                        }
                    }
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE6AA05)
                ) 
            ) {
                Text(
                    text = "Reset",
                    fontSize = 24.sp,
                    color = Color.Black,
                    fontFamily = aldrich
                )
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ResetPasswordPreview() {
    LynxSegurTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            ResetPasswordContent(
                onResetClick = { _, _, _ -> },
                onNavigate = {}
            )
        }
    }
}

package com.example.lynxsegur

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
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
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.ui.theme.aldrich
import kotlinx.serialization.Serializable
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextDecoration


@Serializable object LynxSegur

@Serializable object Login

@Serializable object Register
@Serializable object ResetPassword
@Serializable object MainApp
@Serializable object cameraApp
@Serializable object alertsApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LynxSegurTheme {
                val navController = rememberNavController()
                Box(modifier = Modifier.fillMaxSize()) {
                    Image(
                        painter = painterResource(id = R.drawable.background),
                        contentDescription = null,
                        contentScale = ContentScale.FillBounds,
                        modifier = Modifier.fillMaxSize()
                    )
                    NavHost(navController = navController, startDestination = LynxSegur) {
                        composable<LynxSegur> { LynxSegur(navController) }
                        composable<Login> { Login(navController) }
                        composable<Register> { Register(navController) }
                        composable<MainApp> { MainApp(navController)}
                        composable<ResetPassword> {ResetPassword(navController)}
                        composable<cameraApp> {cameraApp(navController)}
                        composable<alertsApp> {alertsApp(navController)}
                    }
                }
            }
        }
    }
}


@Composable
fun LynxSegur(navController: NavHostController){
    val icon = painterResource(R.drawable.icon_logo_novo)


    Column(
        modifier = Modifier.fillMaxSize().padding(horizontal = 40.dp, vertical = 60.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = icon,
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier.height(250.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "LynxSegur",
            color = Color(0xFFE6AA05),
            fontSize = 48.sp,
            fontFamily = aldrich
        )
        Spacer(modifier = Modifier.height(60.dp))

        Button(
            onClick = {navController.navigate(Login)},
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE6AA05)
            ),
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text(
                text = "Login",
                fontSize = 20.sp,
                color = Color.Black,
                fontFamily = aldrich
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {navController.navigate(Register)},
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFE6AA05)
            ),
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text(
                text = "Sign In",
                fontSize = 20.sp,
                color = Color.Black,
                fontFamily = aldrich
            )
        }
    }
}

@Composable
fun Login(navController: NavHostController) {
    val icon = painterResource(R.drawable.icon_logo_novo)
    var userName by remember { mutableStateOf("") }
    var passUser by remember { mutableStateOf("") }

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
                text = "Login",
                color = Color(0xFFE6AA05),
                fontSize = 40.sp,
                fontFamily = aldrich
            )

            Spacer(modifier = Modifier.height(48.dp))

            Text(
                text = "User/Email",
                color = Color(0xFFE6AA05),
                fontFamily = aldrich
            )
            TextField(
                value = userName,
                onValueChange = { userName = it },
                shape = RoundedCornerShape(24.dp),
                label = { Text("Username/Email", color = Color.Black, fontFamily = aldrich) },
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
                        navController.navigate(ResetPassword)
                    }
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = { navController.navigate(MainApp) },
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
                        navController.navigate(Register)
                    }
                )
            }


            Spacer(modifier = Modifier.height(48.dp))

            Button(
                onClick = { navController.navigate(LynxSegur) },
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

@Composable
fun Register(navController: NavHostController) {
    val icon = painterResource(R.drawable.icon_logo_novo)
    var userName by remember { mutableStateOf("") }
    var passUser by remember { mutableStateOf("") }
    var confirmPass by remember { mutableStateOf("") }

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
                text = "Username/Email",
                color = Color(0xFFE6AA05),
                fontFamily = aldrich
            )
            TextField(
                value = userName,
                onValueChange = { userName = it },
                shape = RoundedCornerShape(24.dp),
                label = { Text("Username/Email", color = Color.Black, fontFamily = aldrich) },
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

            Spacer(modifier = Modifier.height(48.dp))
            Button(
                onClick = { navController.navigate(MainApp) },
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
                        navController.navigate(Login)
                    }
                )
            }

            Spacer(modifier = Modifier.height(48.dp))
        }
    }
}

@Composable
fun ResetPassword(navController: NavHostController) {
    val icon = painterResource(R.drawable.icon_logo_novo)
    var newPass by remember { mutableStateOf("") }
    var confirmPass by remember { mutableStateOf("") }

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

            Spacer(modifier = Modifier.height(96.dp))

            Button(
                onClick = { navController.navigate(Login) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE6AA05)
                )
            ) {
                Text(
                    text = "Back to Login",
                    fontSize = 24.sp,
                    color = Color.Black,
                    fontFamily = aldrich
                )
            }
        }
    }
}

@Composable
fun MainApp(navController: NavController){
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
                onClick = { navController.navigate(cameraApp) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE6AA05)
                ),
                modifier = Modifier.height(160.dp)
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
                onClick = { navController.navigate(alertsApp) },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE6AA05)
                ),
                modifier = Modifier
                    .height(80.dp)
                    .fillMaxWidth(),
                
            ) {
                Image(
                    painter = alert,
                    contentDescription = "Icon Alertas",
                    modifier = Modifier.size(50.dp)
                )
                Spacer(modifier = Modifier.weight(1f))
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

@Composable
fun cameraApp(navController: NavController) {

}

@Composable
fun alertsApp(navController: NavController){

}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LynxSegurPreview(){
    val navController = rememberNavController()
    LynxSegurTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            LynxSegur(navController)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginPreview() {
    val navController = rememberNavController()
    LynxSegurTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            Login(navController)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RegisterPreview() {
    val navController = rememberNavController()
    LynxSegurTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            Register(navController)
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun ResetPasswordPreview() {
    val navController = rememberNavController()
    LynxSegurTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            Image(
                painter = painterResource(id = R.drawable.background),
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier.fillMaxSize()
            )
            ResetPassword(navController)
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

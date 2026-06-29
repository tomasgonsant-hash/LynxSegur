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
import com.example.lynxsegur.AlertsApp
import com.example.lynxsegur.CameraApp
import com.example.lynxsegur.MainApp
import com.example.lynxsegur.R
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.ui.theme.aldrich
import com.example.lynxsegur.viewmodel.CamerasViewModel


@Composable
fun CameraApp(
    navController: NavHostController,
    cameraData: CameraApp,
    viewModel: CamerasViewModel = viewModel(LocalActivity.current as ComponentActivity)
){
    val ico = painterResource(R.drawable.icon_logo_novo)
    val hamb = painterResource(R.drawable.hamburg)
    val contCam = painterResource(R.drawable.test1)
    val contCam2 = painterResource(R.drawable.test2)
    val back = painterResource(R.drawable.back)
    val warning = painterResource(R.drawable.warning)
    val next = painterResource(R.drawable.next)
    val alert = painterResource(R.drawable.alert)
    val cam = painterResource(R.drawable.camera)
    val profl = painterResource(R.drawable.person)

    var showNextImage by remember { mutableStateOf(false) }
    val currentImage = if (showNextImage) contCam2 else contCam

    val camera = viewModel.list.find { it.id == cameraData.id }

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
                painter = ico,
                contentDescription = "Icon App",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .height(70.dp)
                    .width(40.dp)
                    .clickable { navController.navigate(MainApp) }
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
                .weight(1f)
                .padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.Top
        ){
            Spacer(modifier = Modifier.height(40.dp))

            if (camera != null){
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

            Image(
                painter = currentImage,
                contentDescription = "Content of Camera",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .height(350.dp)
                    .fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(40.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(
                    onClick = {showNextImage = false},
                    modifier = Modifier.size(60.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (showNextImage) Color(0xFFE6AA05) else Color(0xFF6B4E00)
                    ),
                    contentPadding = PaddingValues(0.dp)
                ) {
                    Image(
                        painter = back,
                        contentDescription = "Back button",
                        modifier = Modifier.size(30.dp)
                    )
                }

                Button(
                    onClick = { /*To be Implemented*/ },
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

                Button(
                    onClick = {showNextImage = true},
                    modifier = Modifier.size(60.dp),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (showNextImage) Color(0xFF6B4E00) else Color(0xFFE6AA05)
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
                    .clickable{ navController.navigate(AlertsApp) }
            )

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
            )
        }
    }
}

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
                cameraData = CameraApp(1),
                viewModel = viewModel()
            )
        }
    }
}
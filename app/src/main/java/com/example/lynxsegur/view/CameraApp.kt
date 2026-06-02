package com.example.lynxsegur.view

import androidx.activity.ComponentActivity
import androidx.activity.compose.LocalActivity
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
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.lynxsegur.CameraApp
import com.example.lynxsegur.R
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.ui.theme.aldrich
import com.example.lynxsegur.viewmodel.CamerasViewModel


@Composable
fun CameraApp(
    cameraData: CameraApp,
    viewModel: CamerasViewModel = viewModel(LocalActivity.current as ComponentActivity)
){
    val ico = painterResource(R.drawable.icon_logo_novo)
    val hamb = painterResource(R.drawable.hamburg)
    val cam = painterResource(R.drawable.camera)
    val contCam = painterResource(R.drawable.test1)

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
                .fillMaxSize()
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
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
//@Composable
//fun CameraAppPreview(){
//    val navController = rememberNavController()
//    LynxSegurTheme {
//        Box(modifier = Modifier.fillMaxSize()) {
//            Image(
//                painter = painterResource(id = R.drawable.background),
//                contentDescription = null,
//                contentScale = ContentScale.FillBounds,
//                modifier = Modifier.fillMaxSize()
//            )
//            CameraApp(navController, 1)
//        }
//    }
//}
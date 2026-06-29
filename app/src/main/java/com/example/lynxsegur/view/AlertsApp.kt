package com.example.lynxsegur.view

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.lynxsegur.CamerasApp
import com.example.lynxsegur.R
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.MainApp

@Composable
fun AlertsApp(navController: NavHostController){
    val icon = painterResource(R.drawable.icon_logo_novo)
    val hamb = painterResource(R.drawable.hamburg)
    val alert = painterResource(R.drawable.alert)
    val cam = painterResource(R.drawable.camera)
    val profl = painterResource(R.drawable.person)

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
                contentDescription = "Icon App",
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .height(70.dp)
                    .width(40.dp)
                    .clickable{ navController.navigate(MainApp) }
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

        LazyColumn(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {

        }

        Row(
            modifier = Modifier
                .background(Color(0xFFE6AA05))
                .height(120.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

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

            Image(
                painter = cam,
                contentDescription = null,
                modifier = Modifier
                    .height(70.dp)
                    .width(40.dp)
                    .offset(y = (-15).dp)
                    .clickable { navController.navigate(CamerasApp) }
            )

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
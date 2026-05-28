package com.example.lynxsegur.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.lynxsegur.R
import com.example.lynxsegur.ui.theme.LynxSegurTheme

@Composable
fun AlertsApp(navController: NavHostController){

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
package com.example.lynxsegur.view

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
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
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.lynxsegur.R
import com.example.lynxsegur.model.UserRole
import com.example.lynxsegur.ui.theme.LynxSegurTheme
import com.example.lynxsegur.ui.theme.aldrich

// Menu lateral deslizante para navegação rápida entre as secções principais
@Composable
fun SideMenu(
    visible: Boolean,
    onClose: () -> Unit,
    navController: NavHostController,
    userRole: UserRole
) {
    val hamb = painterResource(R.drawable.hamb_white)

    // Animação de entrada e saída horizontal (direita para esquerda)
    AnimatedVisibility(
        visible = visible,
        enter = slideInHorizontally(initialOffsetX = { it }),
        exit = slideOutHorizontally(targetOffsetX = { it })
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.3f)) // Fundo escurecido para destaque do menu
                .clickable { onClose() },
            contentAlignment = Alignment.CenterEnd
        ) {
            Column(
                modifier = Modifier
                    .fillMaxHeight()
                    .width(280.dp)
                    .background(Color(0xFFE6AA05))
                    // Impede o fecho do menu ao clicar no conteúdo interno
                    .clickable(enabled = false) { } 
                    .padding(vertical = 40.dp, horizontal = 20.dp),
                horizontalAlignment = Alignment.End
            ) {
                // Ícone no topo direito para fechar o menu
                Image(
                    painter = hamb,
                    contentDescription = "Close Menu",
                    contentScale = ContentScale.Fit,
                    modifier = Modifier
                        .height(70.dp)
                        .width(40.dp)
                        .clickable { onClose() }
                )

                Spacer(modifier = Modifier.height(60.dp))

                // Lista de opções do menu principal
                if (userRole != UserRole.ADMIN) {
                    // Opção visível apenas para utilizadores comuns
                    MenuEntry("Cameras") {
                        navController.navigate(CamerasAppRoute)
                        onClose()
                    }
                }

                // Atalho para a lista de alertas
                MenuEntry("Alerts") {
                    navController.navigate(AlertsAppRoute)
                    onClose()
                }

                // Atalho para o ecrã de definições/perfil
                MenuEntry("Settings") {
                    navController.navigate(SettingsAppRoute)
                    onClose()
                }

                Spacer(modifier = Modifier.weight(1f))

                // Opção de Logout/Troca de conta no fundo do menu
                MenuEntry("Change Account") {
                    navController.navigate(LoginRoute) {
                        // Limpa o histórico de navegação até ao ecrã inicial
                        popUpTo(LynxSegurRoute) { inclusive = true }
                    }
                    onClose()
                }
            }
        }
    }
}

// Componente para exibir cada item do menu lateral
@Composable
fun MenuEntry(text: String, onClick: () -> Unit) {
    Text(
        text = text,
        fontSize = 24.sp,
        color = Color.Black,
        fontFamily = aldrich,
        modifier = Modifier
            .padding(vertical = 20.dp)
            .clickable { onClick() }
    )
}

// Visualização prévia do menu lateral
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun SideMenuPreview() {
    val navController = rememberNavController()
    LynxSegurTheme {
        Box(modifier = Modifier.fillMaxSize()) {
            SideMenu(
                visible = true,
                onClose = {},
                navController = navController,
                userRole = UserRole.USER
            )
        }
    }
}

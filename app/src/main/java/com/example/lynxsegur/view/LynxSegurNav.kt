package com.example.lynxsegur.view

import androidx.activity.ComponentActivity
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.example.lynxsegur.model.UserRole
import com.example.lynxsegur.viewmodel.AlertsViewModel
import com.example.lynxsegur.viewmodel.AuthViewModel
import com.example.lynxsegur.viewmodel.CamerasViewModel
import com.example.lynxsegur.view.CamerasApp as CamerasAppView
import com.example.lynxsegur.view.AlertsApp as AlertsAppView
import com.example.lynxsegur.view.AlertApp as AlertAppView
import com.example.lynxsegur.view.SettingsApp as SettingsAppView
import com.example.lynxsegur.view.CameraApp as CameraAppView
import kotlinx.serialization.Serializable

// Definição das rotas da aplicação para navegação segura entre ecrãs
@Serializable object LynxSegurRoute
@Serializable object LoginRoute
@Serializable object RegisterRoute
@Serializable object ResetPasswordRoute
@Serializable object MainAppRoute
@Serializable object CamerasAppRoute
@Serializable data class CameraAppRoute(val id: Int)
@Serializable object AlertsAppRoute
@Serializable object AlertAppRoute
@Serializable object SettingsAppRoute

// Componente central de navegação que gere todos os destinos da aplicação
@Composable
fun LynxSegurNav(navController: NavHostController, activity: ComponentActivity) {
    NavHost(navController = navController, startDestination = LynxSegurRoute) {
        // Ecrã inicial de boas-vindas
        composable<LynxSegurRoute> { LynxSegur(navController) }
        
        // Ecrã de autenticação
        composable<LoginRoute> { Login(navController) }
        
        // Ecrã de registo de novos utilizadores
        composable<RegisterRoute> { Register(navController) }
        
        // Ecrã principal após o login
        composable<MainAppRoute> { MainApp(navController) }
        
        // Ecrã de recuperação de palavra-passe
        composable<ResetPasswordRoute> { ResetPassword(navController) }
        
        // Gestão da lista de câmaras com proteção para administradores
        composable<CamerasAppRoute> {
            val alertsViewModel: AlertsViewModel = viewModel(activity)
            val camerasViewModel: CamerasViewModel = viewModel(activity)
            
            // Administradores são redirecionados para os alertas
            if (alertsViewModel.userRole == UserRole.ADMIN) {
                AlertsAppView(navController, alertsViewModel)
            } else {
                CamerasAppView(navController, camerasViewModel)
            }
        }
        
        // Visualização individual de uma câmara
        composable<CameraAppRoute> { backStackEntry ->
            val data: CameraAppRoute = backStackEntry.toRoute()
            CameraAppView(navController, data)
        }
        
        // Listagem de alertas registados
        composable<AlertsAppRoute> {
            val alertsViewModel: AlertsViewModel = viewModel(activity)
            AlertsAppView(navController, alertsViewModel)
        }
        
        // Detalhe e resolução de um alerta específico
        composable<AlertAppRoute> {
            val alertsViewModel: AlertsViewModel = viewModel(activity)
            AlertAppView(navController, alertsViewModel)
        }
        
        // Definições de conta do utilizador
        composable<SettingsAppRoute> {
            val authViewModel: AuthViewModel = viewModel(activity)
            SettingsAppView(navController, authViewModel)
        }
    }
}

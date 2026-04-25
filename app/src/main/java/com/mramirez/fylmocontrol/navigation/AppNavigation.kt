package com.mramirez.fylmocontrol.navigation

import android.content.Context
import androidx.compose.runtime.*
import com.mramirez.fylmocontrol.session.SessionManager
import com.mramirez.fylmocontrol.ui.dashboard.VisionDashboardScreen
import com.mramirez.fylmocontrol.ui.login.LoginScreen

@Composable
fun AppNavigation(context: Context){
    val token = SessionManager(context).getToken()
    var logged by remember { mutableStateOf(token != null) }

    if(logged){
        VisionDashboardScreen(onLogout = {
            SessionManager(context).clear()
            logged = false
        })
    } else {
        LoginScreen(context = context, onLoginSuccess = {
            logged = true
        })
    }
}
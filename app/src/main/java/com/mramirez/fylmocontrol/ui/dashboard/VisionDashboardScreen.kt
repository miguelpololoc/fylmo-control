package com.mramirez.fylmocontrol.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun VisionDashboardScreen(onLogout: () -> Unit){

    Column(modifier = Modifier.padding(20.dp)) {
        Text("Dashboard PRO - Usuario autenticado")
        Spacer(modifier = Modifier.height(20.dp))
        Button(onClick = { onLogout() }) {
            Text("Logout")
        }
    }
}
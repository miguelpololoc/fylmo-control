package com.mramirez.fylmocontrol.ui.login

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch
import com.mramirez.fylmocontrol.network.ApiClient
import com.mramirez.fylmocontrol.session.SessionManager

@Composable
fun LoginScreen(context: Context, onLoginSuccess: () -> Unit){

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var loading by remember { mutableStateOf(false) }
    var error by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()

    Column(modifier = Modifier.padding(20.dp)) {

        TextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
        Spacer(modifier = Modifier.height(10.dp))

        TextField(value = password, onValueChange = { password = it }, label = { Text("Password") })
        Spacer(modifier = Modifier.height(20.dp))

        Button(onClick = {
            scope.launch {
                loading = true
                try{
                    val response = ApiClient.api.login(
                        mapOf("email" to email, "password" to password)
                    )
                    SessionManager(context).saveToken(response.token)
                    onLoginSuccess()
                }catch (e: Exception){
                    error = e.message ?: "Error login"
                }
                loading = false
            }
        }) {
            Text(if(loading) "Loading..." else "Login")
        }

        if(error.isNotEmpty()){
            Spacer(modifier = Modifier.height(10.dp))
            Text(error)
        }
    }
}
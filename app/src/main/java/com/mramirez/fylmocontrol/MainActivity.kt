package com.mramirez.fylmocontrol

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.mramirez.fylmocontrol.navigation.AppNavigation

class MainActivity: ComponentActivity(){
    override fun onCreate(savedInstanceState: Bundle?){
        super.onCreate(savedInstanceState)
        setContent { AppNavigation(this) }
    }
}
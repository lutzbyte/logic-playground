package com.logicplayground.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.logicplayground.app.ui.LogicPlaygroundAppRoot

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val container = (application as LogicPlaygroundApp).container
        setContent {
            LogicPlaygroundAppRoot(container = container)
        }
    }
}
package com.example.btl

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.example.btl.ui.theme.BTLTheme
import com.example.btl.ui.theme.StudySyncNavGraph

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BTLTheme {
                val navController = rememberNavController()
                StudySyncNavGraph(navController = navController)
            }
        }
    }
}

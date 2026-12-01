package com.example.gastosconsu

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.gastosconsu.navigatio.AppNavigation
import com.example.gastosconsu.ui.theme.GastosConsuTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GastosConsuTheme(){
                AppNavigation()
            }
        }
    }
}
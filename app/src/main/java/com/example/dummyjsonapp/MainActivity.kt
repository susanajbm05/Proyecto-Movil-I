package com.example.dummyjsonapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.dummyjsonapp.navigation.AppNavigation
import com.example.dummyjsonapp.ui.theme.CreamBackground
import com.example.dummyjsonapp.ui.theme.DummyJSONAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DummyJSONAppTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = CreamBackground
                ) { innerPadding ->
                    AppNavigation(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}
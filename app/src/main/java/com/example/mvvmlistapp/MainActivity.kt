package com.example.mvvmlistapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.mvvmlistapp.ui.screen.ProductScreen
import com.example.mvvmlistapp.ui.theme.MVVMListAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MVVMListAppTheme {
                ProductScreen()
            }
        }
    }
}

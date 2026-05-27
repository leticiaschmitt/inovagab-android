package com.fiap.inovagab

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.fiap.inovagab.ui.navigation.AppNavigation
import com.fiap.inovagab.ui.theme.INOVAGABTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            INOVAGABTheme {
                Surface(
                    modifier = Modifier
                ) {
                    AppNavigation()
                }
            }
        }
    }
}
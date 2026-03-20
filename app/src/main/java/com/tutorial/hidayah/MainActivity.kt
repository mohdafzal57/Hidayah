package com.tutorial.hidayah

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.tutorial.hidayah.quran_db.halwaKhalo
import com.tutorial.hidayah.ui.theme.HidayahTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
//            val navController = rememberNavController()
            HidayahTheme {
//                HidayahAppScaffold(navController)
                halwaKhalo()
            }
        }
    }
}

package com.example.dvtandroidassessment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.dvtandroidassessment.navigation.RootNavigation
import com.example.dvtandroidassessment.ui.theme.DVTAndroidAssessmentTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DVTAndroidAssessmentTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    RootNavigation(
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }
}
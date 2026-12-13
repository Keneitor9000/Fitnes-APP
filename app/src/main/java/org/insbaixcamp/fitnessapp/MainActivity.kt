package org.insbaixcamp.fitnessapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.ui.tooling.preview.Preview
import org.insbaixcamp.fitnessapp.ui.screen.EditProfileScreen
import org.insbaixcamp.fitnessapp.ui.screen.ProfileScreen
import org.insbaixcamp.fitnessapp.ui.screen.WeightTrackingScreen
import org.insbaixcamp.fitnessapp.ui.theme.FitnessAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FitnessAppTheme {
                var currentScreen by remember { mutableStateOf("profile") }

                when (currentScreen) {
                    "edit" -> EditProfileScreen(
                        onBackClick = { currentScreen = "profile" }
                    )
                    "weight" -> WeightTrackingScreen(
                        onBackClick = { currentScreen = "profile" }
                    )
                    else -> ProfileScreen(
                        onEditClick = { currentScreen = "edit" },
                        onWeightClick = { currentScreen = "weight" }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProfileScreenPreview() {
    FitnessAppTheme {
        ProfileScreen()
    }
}

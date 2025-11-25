package id.antasari.myminda.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.myminda.viewmodel.DiaryViewModel

@Composable
fun OnboardingScreen(navController: NavController, viewModel: DiaryViewModel) {
    var step by remember { mutableIntStateOf(1) }
    var nameInput by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        when (step) {
            1 -> {
                Text("Welcome to", style = MaterialTheme.typography.headlineSmall)
                Text("My Minda!", style = MaterialTheme.typography.displayMedium, color = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.height(32.dp))
                Button(onClick = { step = 2 }, modifier = Modifier.fillMaxWidth()) {
                    Text("Get Started")
                }
            }
            2 -> {
                Text("What's your name?", style = MaterialTheme.typography.headlineMedium)
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { nameInput = it },
                    label = { Text("Your Name") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(32.dp))
                Button(
                    onClick = {
                        if (nameInput.isNotBlank()) {
                            viewModel.saveName(nameInput)
                            step = 3
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = nameInput.isNotBlank()
                ) {
                    Text("Next")
                }
            }
            3 -> {
                // ... UI Hello Screen ...

                Spacer(modifier = Modifier.height(32.dp))
                Button(onClick = {
                    viewModel.completeOnboarding()

                    // PERBAIKAN DI SINI:
                    // Ganti "home" menjadi "main_app" sesuai route di MainActivity
                    navController.navigate("main_app") {
                        popUpTo("onboarding") { inclusive = true }
                    }

                }, modifier = Modifier.fillMaxWidth()) {
                    Text("Start Journaling")
                }
            }
        }
    }
}
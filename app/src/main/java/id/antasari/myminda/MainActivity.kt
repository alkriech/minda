package id.antasari.myminda

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import id.antasari.myminda.ui.screens.*
import id.antasari.myminda.ui.theme.MyMindaTheme // Otomatis dibuat saat create project
import id.antasari.myminda.viewmodel.DiaryViewModel

// ... imports ...

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val viewModel: DiaryViewModel by viewModels()

        setContent {
            MyMindaTheme {
                val navController = rememberNavController()
                val isOnboardingCompleted by viewModel.isOnboardingCompleted.collectAsState()

                // Tunggu data loading sebentar agar tidak flicker
                if (isOnboardingCompleted == null) return@MyMindaTheme

                NavHost(
                    navController = navController,
                    // Jika sudah selesai onboarding, masuk ke "main_app", bukan "home"
                    startDestination = if (isOnboardingCompleted == true) "main_app" else "onboarding"
                ) {
                    // 1. Rute Onboarding
                    composable("onboarding") {
                        OnboardingScreen(navController, viewModel)
                    }

                    // 2. Rute Utama Aplikasi (INI KUNCINYA)
                    // Kita memanggil MainScreen yang punya Bottom Bar
                    composable("main_app") {
                        MainScreen(
                            viewModel = viewModel,
                            onLogOut = {
                                // Reset navigasi jika data dihapus (opsional)
                                navController.navigate("onboarding") {
                                    popUpTo(0)
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
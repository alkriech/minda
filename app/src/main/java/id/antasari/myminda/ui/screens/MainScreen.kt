package id.antasari.myminda.ui.screens

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import id.antasari.myminda.ui.screens.*
import id.antasari.myminda.viewmodel.DiaryViewModel
import androidx.compose.foundation.layout.Box

// Definisi Menu Bawah
sealed class BottomNavItem(val route: String, val icon: ImageVector, val label: String) {
    object Home : BottomNavItem("home", Icons.Default.Home, "Home")
    object Calendar : BottomNavItem("calendar", Icons.Default.DateRange, "Calendar")
    object Insights : BottomNavItem("insights", Icons.Default.PieChart, "Insights")
    object Settings : BottomNavItem("settings", Icons.Default.Settings, "Settings")
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MainScreen(viewModel: DiaryViewModel, onLogOut: () -> Unit) { // onLogOut nanti untuk reset data
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    // List menu
    val bottomItems = listOf(
        BottomNavItem.Home,
        BottomNavItem.Calendar,
        BottomNavItem.Insights,
        BottomNavItem.Settings
    )

    Scaffold(
        bottomBar = {
            // Tampilkan BottomBar HANYA jika bukan di layar Entry atau Onboarding
            if (currentRoute !in listOf("onboarding", "entry/{entryId}")) {
                NavigationBar {
                    bottomItems.forEach { item ->
                        NavigationBarItem(
                            icon = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) },
                            selected = currentRoute == item.route,
                            onClick = {
                                navController.navigate(item.route) {
                                    // Agar tidak menumpuk stack saat pindah-pindah tab
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home", // Default tab
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") { HomeScreen(navController, viewModel) }
            composable("calendar") { CalendarScreen() }
            composable("insights") { InsightsScreen() }
            composable("settings") {
                SettingsScreen(viewModel = viewModel)
            }

            // Route Detail Entry (create/edit)
            composable("entry/{entryId}") { backStackEntry ->
                val id = backStackEntry.arguments?.getString("entryId")?.toIntOrNull() ?: 0
                EntryScreen(navController, viewModel, id)
            }
        }
    }
}
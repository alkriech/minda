package id.antasari.myminda.ui.screens

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import id.antasari.myminda.viewmodel.DiaryViewModel

@Composable
fun SettingsScreen(viewModel: DiaryViewModel) {
    val context = LocalContext.current
    var showDeleteDialog by remember { mutableStateOf(false) }

    // Dialog Konfirmasi Hapus Data
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete all data?") },
            text = { Text("This action cannot be undone. All your entries and preferences will be permanently deleted from this device.") },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.resetApp()
                        showDeleteDialog = false
                        Toast.makeText(context, "App data reset successfully", Toast.LENGTH_SHORT).show()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Settings",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- SECTION 1: GENERAL ---
        SettingsItem(icon = Icons.Default.Lock, title = "Password (PIN)") {
            Toast.makeText(context, "Premium Feature", Toast.LENGTH_SHORT).show()
        }
        SettingsItem(icon = Icons.Default.Palette, title = "Themes") {
            Toast.makeText(context, "Premium Feature", Toast.LENGTH_SHORT).show()
        }

        SettingsSectionTitle("MY DATA")

        SettingsItem(icon = Icons.Default.CloudUpload, title = "Backup & Restore") {
            // Di aplikasi nyata, ini membuka FilePicker
            Toast.makeText(context, "Backup feature coming soon!", Toast.LENGTH_SHORT).show()
        }
        SettingsItem(
            icon = Icons.Default.Delete,
            title = "Delete app data",
            textColor = MaterialTheme.colorScheme.error
        ) {
            showDeleteDialog = true
        }

        SettingsSectionTitle("REMINDERS")

        SettingsItem(icon = Icons.Default.Notifications, title = "Daily logging reminder") {
            Toast.makeText(context, "Reminder set!", Toast.LENGTH_SHORT).show()
        }

        SettingsSectionTitle("OTHER")

        SettingsItem(icon = Icons.Default.Share, title = "Share with friends")
        SettingsItem(icon = Icons.Default.Help, title = "Help and Feedback")
        SettingsItem(icon = Icons.Default.Star, title = "Rate app")

        Spacer(modifier = Modifier.height(32.dp))

        // Version info footer
        Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            Text(
                text = "Version 1.0.0",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

// --- Komponen Reusable untuk Judul Section (MY DATA, REMINDERS, dll) ---
@Composable
fun SettingsSectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelLarge,
        color = MaterialTheme.colorScheme.primary,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
    )
}

// --- Komponen Reusable untuk Item List ---
@Composable
fun SettingsItem(
    icon: ImageVector,
    title: String,
    textColor: androidx.compose.ui.graphics.Color = MaterialTheme.colorScheme.onSurface,
    onClick: () -> Unit = {}
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface, // Background putih/gelap bersih
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.bodyLarge,
                    color = textColor
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = null,
                modifier = Modifier.size(16.dp),
                tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
            )
        }
    }
}
package id.antasari.myminda.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import id.antasari.myminda.viewmodel.DiaryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntryScreen(navController: NavController, viewModel: DiaryViewModel, entryId: Int) {
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var mood by remember { mutableStateOf("Happy") }

    // Load data jika Edit Mode
    LaunchedEffect(entryId) {
        if (entryId != 0) {
            val entry = viewModel.getEntryById(entryId)
            entry?.let {
                title = it.title
                content = it.content
                mood = it.mood
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (entryId == 0) "New Entry" else "Edit Entry") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    Button(onClick = {
                        if (entryId == 0) {
                            viewModel.addEntry(title, content, mood)
                        } else {
                            // Logic Update butuh ID, disini disederhanakan
                            // Sebaiknya ambil full object lalu update
                        }
                        navController.popBackStack()
                    }) {
                        Text("Save")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Title") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = content,
                onValueChange = { content = it },
                label = { Text("What's on your mind?") },
                modifier = Modifier.fillMaxWidth().weight(1f), // Isi sisa layar
                maxLines = 20
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text("Mood: $mood") // Bisa diganti dengan Row of Buttons/Chips
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("Happy", "Sad", "Calm").forEach { m ->
                    FilterChip(
                        selected = mood == m,
                        onClick = { mood = m },
                        label = { Text(m) }
                    )
                }
            }
        }
    }
}
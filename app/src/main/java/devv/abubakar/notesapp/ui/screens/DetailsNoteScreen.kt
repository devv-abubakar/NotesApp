package devv.abubakar.notesapp.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.padding
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailsNoteScreen(navController: NavController) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Details Note Screen") }) }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        )
        {
            Button(
                onClick = { navController.navigate("home") },
                modifier = Modifier.padding(padding)
            ) {
                Text("Go to Home Screen")
            }
        }
    }
}
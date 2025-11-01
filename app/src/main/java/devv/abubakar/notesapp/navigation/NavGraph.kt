package devv.abubakar.notesapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavGraph
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import devv.abubakar.notesapp.ui.screens.AddNoteScreen
import devv.abubakar.notesapp.ui.screens.DetailsNoteScreen
import devv.abubakar.notesapp.ui.screens.HomeScreen

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("add_note") { AddNoteScreen(navController) }
        composable("details_note") { DetailsNoteScreen(navController) }
    }
}
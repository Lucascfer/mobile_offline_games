package games.offline.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import games.offline.ui.home.GamesHomeScreen
import games.offline.ui.tictactoe.TicTacToeScreen
import games.offline.ui.rockpaperscissors.RockPaperScissorsScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            GamesHomeScreen(navController = navController)
        }
        composable(Screen.TicTacToe.route) {
            TicTacToeScreen(navController = navController)
        }
        composable(Screen.RockPaperScissors.route) {
            RockPaperScissorsScreen(navController = navController)
        }
    }
}

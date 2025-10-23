package games.offline.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.Color
import games.offline.navigation.Screen

// Dados de exemplo
fun getGamesList(): List<Game> = listOf(
    Game(
        id = 1,
        name = "Jogo da Velha",
        description = "Clássico jogo de estratégia",
        icon = Icons.Default.Clear,
        color = Color(0xFF2196F3),
        route = Screen.TicTacToe.route,
        bestScore = 15,
        difficulty = GameDifficulty.EASY
    ),
    Game(
        id = 2,
        name = "Pedra, Papel, Tesoura",
        description = "Decida na sorte!",
        icon = Icons.Default.Face,
        color = Color(0xFF4CAF50),
        route = Screen.RockPaperScissors.route,
        bestScore = 127,
        difficulty = GameDifficulty.MEDIUM
    ),
    Game(
        id = 3,
        name = "Tetris",
        description = "Encaixe as peças perfeitamente",
        icon = Icons.Default.ViewModule,
        color = Color(0xFF9C27B0),
        route = "#",
        bestScore = 2450,
        difficulty = GameDifficulty.HARD
    ),
    Game(
        id = 4,
        name = "Memory",
        description = "Teste sua memória",
        icon = Icons.Default.Psychology,
        color = Color(0xFFFF9800),
        route = "#",
        bestScore = 0,
        difficulty = GameDifficulty.MEDIUM
    ),
    Game(
        id = 5,
        name = "Puzzle",
        description = "Monte a imagem",
        icon = Icons.Default.Extension,
        color = Color(0xFFF44336),
        route = "#",
        isLocked = true,
        difficulty = GameDifficulty.HARD
    ),
    Game(
        id = 6,
        name = "Quiz",
        description = "Teste seus conhecimentos",
        icon = Icons.Default.Quiz,
        color = Color(0xFF607D8B),
        route = "#",
        bestScore = 8,
        difficulty = GameDifficulty.EASY
    )
)

fun getStatsCards(): List<StatCard> = listOf(
    StatCard("Jogos", "6", Icons.Default.SportsEsports, Color(0xFF2196F3)),
    StatCard("Vitórias", "23", Icons.Default.EmojiEvents, Color(0xFFFFD700)),
    StatCard("Tempo", "2h 15m", Icons.Default.Schedule, Color(0xFF4CAF50)),
    StatCard("Nível", "12", Icons.Default.TrendingUp, Color(0xFF9C27B0))
)

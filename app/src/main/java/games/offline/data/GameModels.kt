package games.offline.data

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

// Modelo de dados para os jogos
data class Game(
    val id: Int,
    val name: String,
    val description: String,
    val icon: ImageVector,
    val color: Color,
    val route: String, // Rota para navegação
    val isLocked: Boolean = false,
    val bestScore: Int = 0,
    val difficulty: GameDifficulty = GameDifficulty.EASY
)

enum class GameDifficulty(val displayName: String, val color: Color) {
    EASY("Fácil", Color(0xFF4CAF50)),
    MEDIUM("Médio", Color(0xFFFF9800)),
    HARD("Difícil", Color(0xFFF44336))
}

data class StatCard(
    val title: String,
    val value: String,
    val icon: ImageVector,
    val color: Color
)

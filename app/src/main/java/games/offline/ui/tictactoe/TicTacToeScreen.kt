package games.offline.ui.tictactoe

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack

import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

enum class Player { X, O }
data class Cell(val player: Player? = null)
sealed class GameState {
    object Playing : GameState()
    data class Win(val winner: Player) : GameState()
    object Draw : GameState()
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TicTacToeScreen(navController: NavController) {
    var board by remember { mutableStateOf(List(9) { Cell() }) }
    var currentPlayer by remember { mutableStateOf(Player.X) }
    var gameState by remember { mutableStateOf<GameState>(GameState.Playing) }

    fun checkWin(): GameState {
        val lines = listOf(
            listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8), // Rows
            listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8), // Columns
            listOf(0, 4, 8), listOf(2, 4, 6)             // Diagonals
        )
        for (line in lines) {
            val (a, b, c) = line
            if (board[a].player != null && board[a].player == board[b].player && board[a].player == board[c].player) {
                return GameState.Win(board[a].player!!)
            }
        }
        if (board.all { it.player != null }) {
            return GameState.Draw
        }
        return GameState.Playing
    }

    fun onCellClick(index: Int) {
        if (board[index].player != null || gameState !is GameState.Playing) return

        board = board.toMutableList().also {
            it[index] = Cell(currentPlayer)
        }
        gameState = checkWin()
        if (gameState is GameState.Playing) {
            currentPlayer = if (currentPlayer == Player.X) Player.O else Player.X
        }
    }

    fun resetGame() {
        board = List(9) { Cell() }
        currentPlayer = Player.X
        gameState = GameState.Playing
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Jogo da Velha") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            GameStatus(gameState, currentPlayer)
            Spacer(modifier = Modifier.height(32.dp))
            Board(board, ::onCellClick)
            Spacer(modifier = Modifier.height(32.dp))
            if (gameState !is GameState.Playing) {
                Button(onClick = ::resetGame) {
                    Text("Jogar Novamente")
                }
            }
        }
    }
}

@Composable
fun GameStatus(gameState: GameState, currentPlayer: Player) {
    val text = when (gameState) {
        is GameState.Playing -> "Vez do Jogador ${currentPlayer.name}"
        is GameState.Win -> "Jogador ${gameState.winner.name} Venceu!"
        is GameState.Draw -> "Empate!"
    }
    Text(text = text, fontSize = 24.sp, fontWeight = FontWeight.Bold)
}

@Composable
fun Board(board: List<Cell>, onCellClick: (Int) -> Unit) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
    ) {
        itemsIndexed(board) { index, cell ->
            CellView(cell = cell, onClick = { onCellClick(index) })
        }
    }
}

@Composable
fun CellView(cell: Cell, onClick: () -> Unit) {
    val scale by animateFloatAsState(targetValue = if (cell.player != null) 1f else 0f, label = "")

    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .padding(4.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.background)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        if (cell.player != null) {
            val icon: ImageVector = if (cell.player == Player.X) Icons.Default.Close else Icons.Default.RadioButtonUnchecked
            val color: Color = if (cell.player == Player.X) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.secondary
            Icon(
                imageVector = icon,
                contentDescription = "Player ${cell.player.name}",
                tint = color,
                modifier = Modifier.fillMaxSize(0.7f).scale(scale)
            )
        }
    }
}
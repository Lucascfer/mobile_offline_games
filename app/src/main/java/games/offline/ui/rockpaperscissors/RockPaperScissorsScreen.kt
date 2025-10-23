package games.offline.ui.rockpaperscissors

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack

import androidx.compose.material.icons.filled.Computer
import androidx.compose.material.icons.filled.ContentCut
import androidx.compose.material.icons.filled.Note
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SportsBaseball
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlinx.coroutines.delay

enum class Move(val icon: ImageVector, val color: Color) {
    ROCK(Icons.Filled.SportsBaseball, Color(0xFFB0BEC5)),
    PAPER(Icons.Filled.Note, Color(0xFF81D4FA)),
    SCISSORS(Icons.Filled.ContentCut, Color(0xFFFFB74D));

    fun beats(other: Move): Boolean = (this == ROCK && other == SCISSORS) ||
            (this == SCISSORS && other == PAPER) ||
            (this == PAPER && other == ROCK)
}

sealed class GameResult {
    object Playing : GameResult()
    object Draw : GameResult()
    data class Win(val winner: String) : GameResult()
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalAnimationApi::class)
@Composable
fun RockPaperScissorsScreen(navController: NavController) {
    var playerScore by remember { mutableStateOf(0) }
    var computerScore by remember { mutableStateOf(0) }
    var playerMove by remember { mutableStateOf<Move?>(null) }
    var computerMove by remember { mutableStateOf<Move?>(null) }
    var result by remember { mutableStateOf<GameResult>(GameResult.Playing) }

    fun playGame(move: Move) {
        if (result !is GameResult.Playing) return

        playerMove = move
        computerMove = Move.values().random()

        result = when {
            playerMove!!.beats(computerMove!!) -> {
                playerScore++
                GameResult.Win("Você")
            }
            computerMove!!.beats(playerMove!!) -> {
                computerScore++
                GameResult.Win("Computador")
            }
            else -> GameResult.Draw
        }
    }

    fun resetRound() {
        playerMove = null
        computerMove = null
        result = GameResult.Playing
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Pedra, Papel e Tesoura") },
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
            verticalArrangement = Arrangement.SpaceAround
        ) {
            Scoreboard(playerScore, computerScore)
            MoveDisplay(playerMove, computerMove)
            ResultDisplay(result)

            if (result is GameResult.Playing) {
                MoveSelection(onMoveSelected = { playGame(it) })
            } else {
                Button(onClick = { resetRound() }) {
                    Text("Próxima Rodada")
                }
            }
        }
    }
}

@Composable
fun Scoreboard(playerScore: Int, computerScore: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.Person, contentDescription = "Player", modifier = Modifier.size(40.dp))
            Text(text = "Você", fontSize = 20.sp)
            Text(text = playerScore.toString(), fontSize = 32.sp, fontWeight = FontWeight.Bold)
        }
        Text(text = "X", fontSize = 24.sp)
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(Icons.Default.Computer, contentDescription = "Computer", modifier = Modifier.size(40.dp))
            Text(text = "PC", fontSize = 20.sp)
            Text(text = computerScore.toString(), fontSize = 32.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun MoveDisplay(playerMove: Move?, computerMove: Move?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceAround,
        verticalAlignment = Alignment.CenterVertically
    ) {
        AnimatedContent(targetState = playerMove, transitionSpec = { fadeIn(animationSpec = tween(500)) with fadeOut(animationSpec = tween(500)) }) {
            MoveIcon(it, "Sua Jogada")
        }
        AnimatedContent(targetState = computerMove, transitionSpec = { fadeIn(animationSpec = tween(500, delayMillis = 300)) with fadeOut(animationSpec = tween(500)) }) {
            MoveIcon(it, "Jogada do Computador")
        }
    }
}

@Composable
fun MoveIcon(move: Move?, contentDescription: String) {
    Box(
        modifier = Modifier
            .size(120.dp)
            .clip(CircleShape)
            .background(move?.color?.copy(alpha = 0.2f) ?: Color.LightGray.copy(alpha = 0.2f)),
        contentAlignment = Alignment.Center
    ) {
        if (move != null) {
            Icon(move.icon, contentDescription = contentDescription, modifier = Modifier.size(60.dp), tint = move.color)
        } else {
            Text("?", fontSize = 48.sp, color = Color.Gray)
        }
    }
}

@Composable
fun ResultDisplay(result: GameResult) {
    val text = when (result) {
        is GameResult.Playing -> "Faça sua jogada!"
        is GameResult.Draw -> "Empatou!"
        is GameResult.Win -> "${result.winner} venceu a rodada!"
    }
    Text(text = text, fontSize = 24.sp, fontWeight = FontWeight.Bold)
}

@Composable
fun MoveSelection(onMoveSelected: (Move) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        Move.values().forEach { move ->
            IconButton(onClick = { onMoveSelected(move) }, modifier = Modifier.size(80.dp)) {
                Icon(move.icon, contentDescription = move.name, modifier = Modifier.fillMaxSize(), tint = move.color)
            }
        }
    }
}
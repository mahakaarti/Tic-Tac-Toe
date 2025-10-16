package com.paperback.tictactoe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.paperback.tictactoe.ui.theme.TicTacToeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {


            TicTacToeGame()

        }
        }
    }




@Composable
fun TicTacToeGame() {
    // Each cell is a MutableState for immediate recomposition
    val board = remember {
        List(3) { row ->
            List(3) { col -> mutableStateOf("") }
        }
    }

    var currentPlayer by remember { mutableStateOf("X") }
    var winner by remember { mutableStateOf<String?>(null) }
    var showWinnerPopup by remember { mutableStateOf(false) }

    // Win / Draw detection
    fun checkWinner(): String? {
        for (i in 0..2) {
            if (board[i][0].value != "" &&
                board[i][0].value == board[i][1].value &&
                board[i][1].value == board[i][2].value
            ) return board[i][0].value
            if (board[0][i].value != "" &&
                board[0][i].value == board[1][i].value &&
                board[1][i].value == board[2][i].value
            ) return board[0][i].value
        }
        if (board[0][0].value != "" &&
            board[0][0].value == board[1][1].value &&
            board[1][1].value == board[2][2].value
        ) return board[0][0].value
        if (board[0][2].value != "" &&
            board[0][2].value == board[1][1].value &&
            board[1][1].value == board[2][0].value
        ) return board[0][2].value
        if (board.all { row -> row.all { it.value != "" } }) return "Draw"
        return null
    }

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("Tic Tac Toe", fontSize = 32.sp)
            Spacer(modifier = Modifier.height(8.dp))

            // Winner popup just below title
            if (showWinnerPopup) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.6f)
                        .background(Color(0xFFFFF176), RoundedCornerShape(12.dp))
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = if (winner == "Draw") "It's a Draw!" else "Winner: $winner 🏆",
                        fontSize = 20.sp,
                        color = Color.Black
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            } else {
                Spacer(modifier = Modifier.height(24.dp)) // spacing when no winner yet
            }

            // 3x3 Board
            for (i in 0..2) {
                Row {
                    for (j in 0..2) {
                        Box(
                            modifier = Modifier
                                .size(100.dp)
                                .background(Color.LightGray, RoundedCornerShape(8.dp))
                                .clickable(enabled = board[i][j].value == "" && winner == null) {
                                    board[i][j].value = currentPlayer
                                    winner = checkWinner()
                                    if (winner != null) showWinnerPopup = true
                                    else currentPlayer = if (currentPlayer == "X") "O" else "X"
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = board[i][j].value,
                                fontSize = 36.sp,
                                color = when (board[i][j].value) {
                                    "X" -> Color.Blue
                                    "O" -> Color.Red
                                    else -> Color.Black
                                }
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Reset button
            Button(onClick = {
                board.forEach { row -> row.forEach { it.value = "" } }
                currentPlayer = "X"
                winner = null
                showWinnerPopup = false
            }) {
                Text("Reset Game")
            }
        }
    }
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TicTacToeGame()
}
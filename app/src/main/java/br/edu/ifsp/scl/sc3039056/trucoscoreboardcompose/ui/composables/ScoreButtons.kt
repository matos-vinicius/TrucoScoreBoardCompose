package br.edu.ifsp.scl.sc3039056.trucoscoreboardcompose.ui.composables

import android.content.Context
import android.widget.Toast
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha

@Composable
fun ScoreButtons(
    context: Context,
    score: Int,
    onScoreChange: (Int) -> Unit,
    team: String,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = {
            if (score < 12) {
                val newScore = score + 1
                onScoreChange(newScore)
                if (newScore == 11) {
                    Toast.makeText(
                        context, ("$team chegou na mão de onze!"), Toast.LENGTH_SHORT
                    ).show()
                }
                if (newScore == 12) {
                    Toast.makeText(
                        context, "$team ganhou a rodada!", Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }, modifier = modifier
    ) {
        Text(text = "+1")
    }
    Button(
        onClick = {
            if ((score < 12) && ((score + 3) <= 12)) {
                val newScore = score + 3
                onScoreChange(newScore)
                if (newScore == 11) {
                    Toast.makeText(
                        context, "$team chegou na mão de onze!", Toast.LENGTH_SHORT
                    ).show()
                }
                if (newScore == 12) {
                    Toast.makeText(
                        context, "$team ganhou a rodada!", Toast.LENGTH_SHORT
                    ).show()
                }
            } else {
                val newScore = 12
                onScoreChange(newScore)
                Toast.makeText(
                    context, "$team ganhou a rodada!", Toast.LENGTH_SHORT
                ).show()
            }
        }, modifier = modifier.alpha(if (score < 11) 1f else 0f)
    ) {
        Text(text = "+3")
    }
}
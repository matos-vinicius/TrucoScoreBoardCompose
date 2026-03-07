package br.edu.ifsp.scl.sc3039056.trucoscoreboardcompose

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifsp.scl.sc3039056.trucoscoreboardcompose.ui.theme.TrucoScoreBoardComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TrucoScoreBoardComposeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    TrucoScoreBoard()
                }
            }
        }
    }
}

@Composable
fun TrucoScoreBoard() {
    var scoreA by remember { mutableIntStateOf(0) }
    var scoreB by remember { mutableIntStateOf(0) }
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {

            Column(
                modifier = Modifier.weight(1f)
            ) {
                val modifier = Modifier
                    .padding(horizontal = 5.dp)
                    .fillMaxWidth()
                Text(
                    text = "Score A",
                    modifier = modifier,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = scoreA.toString(),
                    modifier = modifier,
                    fontSize = 40.sp,
                    textAlign = TextAlign.Center,
                )
                val context = LocalContext.current
                Button(
                    onClick = {
                        if (scoreA < 12) {
                            scoreA++
                            if (scoreA == 11) {
                                Toast.makeText(
                                    context, "Time A chegou na mão de onze!", Toast.LENGTH_SHORT
                                ).show()
                            }
                            if (scoreA == 12) {
                                Toast.makeText(
                                    context, "Time A ganhou a rodada!", Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    }, modifier = modifier
                ) {
                    Text(text = "+1")
                }
                Button(
                    onClick = {
                        if ((scoreA < 12) && ((scoreA + 3) < 12)) {
                            scoreA += 3

                            if (scoreA == 11) {
                                Toast.makeText(
                                    context, "Time A chegou na mão de onze!", Toast.LENGTH_SHORT
                                ).show()
                            }
                            if (scoreA == 12) {
                                Toast.makeText(
                                    context, "Time A ganhou a rodada!", Toast.LENGTH_SHORT
                                ).show()
                            }
                        } else {
                            scoreA = 12
                            Toast.makeText(
                                context, "Time A ganhou a rodada!", Toast.LENGTH_SHORT
                            ).show()
                        }
                    }, modifier = modifier.alpha(if (scoreA < 11) 1f else 0f)
                ) {
                    Text(text = "+3")
                }
            }
            Column(
                modifier = Modifier.weight(1f)
            ) {
                val modifier = Modifier
                    .padding(horizontal = 5.dp)
                    .fillMaxWidth()
                Text(
                    text = "Score B",
                    modifier = modifier,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = scoreB.toString(),
                    modifier = modifier,
                    fontSize = 40.sp,
                    textAlign = TextAlign.Center,
                )
                val context = LocalContext.current
                Button(
                    onClick = {
                        if (scoreB < 12) {
                            scoreB++
                            if (scoreB == 11) {
                                Toast.makeText(
                                    context, "Time B chegou na mão de onze!", Toast.LENGTH_SHORT
                                ).show()
                            }
                            if (scoreB == 12) {
                                Toast.makeText(
                                    context, "Time B ganhou a rodada!", Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    }, modifier = modifier
                ) {
                    Text(text = "+1")
                }
                Button(
                    onClick = {
                        if ((scoreB < 12) && ((scoreB + 3) < 12)) {
                            scoreB += 3
                            if (scoreB == 11) {
                                Toast.makeText(
                                    context, "Time B chegou na mão de onze!", Toast.LENGTH_SHORT
                                ).show()
                            }
                            if (scoreB == 12) {
                                Toast.makeText(
                                    context, "Time B ganhou a rodada!", Toast.LENGTH_SHORT
                                ).show()
                            }
                        } else {
                            scoreB = 12
                            Toast.makeText(
                                context, "Time B ganhou a rodada!", Toast.LENGTH_SHORT
                            ).show()
                        }
                    }, modifier = modifier.alpha(if (scoreB < 11) 1f else 0f)
                ) {
                    Text(text = "+3")
                }
            }

        }
        Button(
            onClick = {
                scoreA = 0
                scoreB = 0
            }, modifier = Modifier.fillMaxWidth().padding(horizontal = 5.dp)
        ) {
            Text(text = "Reset")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TrucoScoreBoardPreview() {
    TrucoScoreBoard()
}
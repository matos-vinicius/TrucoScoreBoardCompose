package br.edu.ifsp.scl.sc3039056.trucoscoreboardcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifsp.scl.sc3039056.trucoscoreboardcompose.ui.composables.BottomButtons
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
    Row(
        modifier = Modifier.fillMaxWidth()
    ){
        Column (
            modifier = Modifier.weight(1f)
        ){
            val modifier = Modifier
                .padding(horizontal = 5.dp)
                .fillMaxWidth()
            val target = 10
            var current by remember { mutableIntStateOf(0) }
            Text(
                text = "Target",
                modifier = modifier,
                textAlign = TextAlign.Center,
            )
            Text(
                text = target.toString(),
                modifier = modifier,
                fontSize = 40.sp,
                textAlign = TextAlign.Center,
            )
            Text(
                text = "Current",
                modifier = modifier,
                textAlign = TextAlign.Center,
            )
            Text(
                text = current.toString(),
                modifier = modifier,
                fontSize = 40.sp,
                textAlign = TextAlign.Center,
            )
            LinearProgressIndicator(
                progress = { current / target.toFloat() },
                modifier = Modifier.height(20.dp),
                color = Color.Yellow,
                trackColor = Color.Gray
            )
            val context = LocalContext.current
            BottomButtons(
                modifier = modifier,
                current = current,
                onCurrentChange = { increment: Boolean ->
                    if (increment) {
                        current++
                    } else {
                        current = 0
                    }
                },
                target = target,
                context = context
            )
        }
        Column (
            modifier = Modifier.weight(1f)
        ){
            val modifier = Modifier
                .padding(horizontal = 5.dp)
                .fillMaxWidth()
            val target = 10
            var current by remember { mutableIntStateOf(0) }
            Text(
                text = "Target",
                modifier = modifier,
                textAlign = TextAlign.Center,
            )
            Text(
                text = target.toString(),
                modifier = modifier,
                fontSize = 40.sp,
                textAlign = TextAlign.Center,
            )
            Text(
                text = "Current",
                modifier = modifier,
                textAlign = TextAlign.Center,
            )
            Text(
                text = current.toString(),
                modifier = modifier,
                fontSize = 40.sp,
                textAlign = TextAlign.Center,
            )
            LinearProgressIndicator(
                progress = { current / target.toFloat() },
                modifier = Modifier.height(20.dp),
                color = Color.Yellow,
                trackColor = Color.Gray
            )
            val context = LocalContext.current
            BottomButtons(
                modifier = modifier,
                current = current,
                onCurrentChange = { increment: Boolean ->
                    if (increment) {
                        current++
                    } else {
                        current = 0
                    }
                },
                target = target,
                context = context
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TrucoScoreBoardPreview() {
    TrucoScoreBoard()
}
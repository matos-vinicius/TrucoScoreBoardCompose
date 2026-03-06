package br.edu.ifsp.scl.sc3039056.trucoscoreboardcompose.ui.composables

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun BottomButtons(
    modifier: Modifier = Modifier,
    current: Int,
    onCurrentChange: (Boolean) -> Unit,
    target: Int,
    context: Context
) {
    Button(
        onClick = {
            if (current < target) {
                onCurrentChange(true)
            } else {
                Toast.makeText(context, "You got the target today!", Toast.LENGTH_SHORT).show()
            }
        }, modifier = modifier
    ) {
        Text(text = "+1 cup")
    }
    Button(
        onClick = {
            onCurrentChange(false)
        }, modifier = modifier
    ) {
        Text(
            text = "Reset"
        )
    }
}

@Preview
@Composable
fun BottomButtonsPreview() {
    Column() {
        BottomButtons(
            current = 5,
            onCurrentChange = {},
            target = 10,
            context = LocalContext.current,
            modifier = Modifier.fillMaxWidth()
        )
    }
}
package com.neccodes.myfirstapp
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowColumn
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyUi()
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MyUi() {
    FlowColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            modifier = Modifier
                .width(100.dp)
                .height(300.dp)
                .background(Color.Blue)
        )

        Box(
            modifier = Modifier
                .width(100.dp)
                .height(200.dp)
                .background(Color.Blue)
        )

        Box(
            modifier = Modifier
                .width(100.dp)
                .height(300.dp)
                .background(Color.Blue)
        )

        Box(
            modifier = Modifier
                .width(100.dp)
                .height(250.dp)
                .background(Color.Blue)
        )

        Box(
            modifier = Modifier
                .width(100.dp)
                .height(300.dp)
                .background(Color.Blue)
        )

        Box(
            modifier = Modifier
                .width(100.dp)
                .height(210.dp)
                .background(Color.Blue)
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun MyUiPreview() {
    MyUi()
}


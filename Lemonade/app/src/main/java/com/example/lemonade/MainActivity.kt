package com.example.lemonade

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            LemonadeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    LemonadeApp()
                }
            }
        }
    }
}

@Composable
fun LemonadeApp() {

    var step by remember { mutableStateOf(1) }
    var squeezeCount by remember { mutableStateOf(0) }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxSize()
    ) {

        val imageResource = when (step) {
            1 -> R.drawable.lemon_tree
            2 -> R.drawable.lemon_squeeze
            3 -> R.drawable.lemon_drink
            else -> R.drawable.lemon_restart
        }

        val textResource = when (step) {
            1 -> "Toca el árbol para recoger un limón"
            2 -> "Exprime el limón"
            3 -> "Bebe la limonada"
            else -> "Toca para empezar de nuevo"
        }

        Image(
            painter = painterResource(id = imageResource),
            contentDescription = textResource,
            modifier = Modifier
                .size(200.dp)
                .clickable {

                    when (step) {

                        1 -> {
                            step = 2
                            squeezeCount = Random.nextInt(2, 5)
                        }

                        2 -> {
                            if (squeezeCount > 0) {
                                squeezeCount--
                            }

                            if (squeezeCount == 0) {
                                step = 3
                            }
                        }

                        3 -> {
                            step = 4
                        }

                        4 -> {
                            step = 1
                        }
                    }
                }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = textResource,
            fontSize = 18.sp
        )
    }
}


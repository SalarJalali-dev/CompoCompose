package ir.salarjalali.compocompose

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.salarjalali.compo_compose.CompoBottomNav
import ir.salarjalali.compo_compose.Orientation
import ir.salarjalali.compo_compose.model.CompoMenuItem
import ir.salarjalali.compocompose.ui.theme.CompoComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CompoComposeTheme {
                var page by remember {
                    mutableIntStateOf(0)
                }

                val menu = listOf(
                    CompoMenuItem("Home", R.drawable.ic_home, R.drawable.ic_home_fill),
                    CompoMenuItem("Meditation", R.drawable.ic_bubble, R.drawable.ic_bubble_fill),
                    CompoMenuItem("Sleep", R.drawable.ic_moon, R.drawable.ic_moon_fill),
                )
                CompoBottomNav(menu = menu, selectedItemIndex = page) {
                    page = it
                    Toast.makeText(this, "$page", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CompoComposeTheme {
        var page by remember {
            mutableIntStateOf(0)
        }

        val menu = listOf(
            CompoMenuItem("Home", R.drawable.ic_home, R.drawable.ic_home_fill),
            CompoMenuItem("Meditation", R.drawable.ic_bubble, R.drawable.ic_bubble_fill),
            CompoMenuItem("Sleep", R.drawable.ic_moon, R.drawable.ic_moon_fill),
        )
        CompoBottomNav(
            menu = menu,
            selectedItemIndex = page,
            selectedItemHaveBackground = true,
            selectedIconColor = Color.White,
            selectedTextColor = Color.White,
            orientation = Orientation.HORIZONTAL,
            height = 48.dp
        ) {
            page = it
        }
    }
}
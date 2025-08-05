package com.example.graphrearrangecanvasapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.graphrearrangecanvasapp.graphs.BarGraph
import com.example.graphrearrangecanvasapp.graphs.ColumnGraph
import com.example.graphrearrangecanvasapp.graphs.LinearGraph
import com.example.graphrearrangecanvasapp.graphs.PieGraph
import com.example.graphrearrangecanvasapp.ui.theme.GraphRearrangeCanvasAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GraphRearrangeCanvasAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)

                    )

                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GraphRearrangeCanvasAppTheme {
       LinearGraph()
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview2()
{
    GraphRearrangeCanvasAppTheme {
        PieGraph()
    }}

@Preview(showBackground = true)
@Composable
fun GreetingPreview3()
{
    GraphRearrangeCanvasAppTheme {
        BarGraph()
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview4()
{
    GraphRearrangeCanvasAppTheme {
        ColumnGraph()
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview5()
{
    GraphRearrangeCanvasAppTheme {
       MainScreen(modifier = Modifier.fillMaxSize())
    }
}
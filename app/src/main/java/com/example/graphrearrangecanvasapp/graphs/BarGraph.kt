package com.example.graphrearrangecanvasapp.graphs

import androidx.compose.runtime.Composable
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp


@Composable
fun BarGraph()
{
    val values = listOf(15,2,9,4,7)
    Box(modifier = Modifier.size(150.dp))
    {
        Canvas(modifier = Modifier.size(150.dp))
        {
            drawRect(
                color = Color(0xFFE84D8A),
                topLeft = Offset.Zero,
                size = size
            )
            val interval = (size.width/values.size)-10

            val borderPath = Path().let {
                it.moveTo(6.0f, 0f)
                it.lineTo(6.0f, size.height-6.0f)
                it.lineTo(size.width, size.height-6.0f)
                it
            }
            val pointsPath = Path().let {
                values.forEachIndexed { index, value ->
                    it.moveTo((interval*(index+1)-6.0f), size.height-6.0f)
                    it.lineTo((interval*(index+1)-6.0f), size.height-(value*20f))

                }
                it
            }

            drawPath(pointsPath, color = Color(0xFF27391D), style = Stroke(width = 25.0f))
            drawPath(borderPath, color = Color.White, style = Stroke(width = 2.0f))


        }
    }

}
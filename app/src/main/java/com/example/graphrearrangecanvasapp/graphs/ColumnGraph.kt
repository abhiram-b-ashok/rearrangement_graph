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
fun ColumnGraph()
{
    val values = listOf(5,2,9,4,7,5, 8,6, 12)
    Box(modifier = Modifier.size(150.dp))
    {

        Canvas(modifier = Modifier.size(150.dp)){
            drawRect(
                size = size,
                color = Color(0xFFFEB326),
                topLeft = Offset.Zero
            )

            val borderPath = Path().let {
                it.moveTo(6.0f, 0f)
                it.lineTo(6.0f, size.height-6.0f)
                it.lineTo(size.width, size.height-6.0f)
                it
            }
            val interval = size.width/values.size
            val pointsPath = Path().let {
                values.forEachIndexed { index, value ->
                    it.moveTo(6.0f, size.height-(interval*(index+1))+6.0f)
                    it.lineTo(6.0f+(value*20f), size.height-(interval*(index+1))+6.0f)
                }
                it
            }

            drawPath(pointsPath, color = Color.Blue, style = Stroke(width = 2.0f))
            drawPath(borderPath, color = Color(0xFF185355), style = Stroke(width = 2.0f))

        }
    }

}
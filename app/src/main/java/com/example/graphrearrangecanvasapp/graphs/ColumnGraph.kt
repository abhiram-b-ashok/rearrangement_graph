package com.example.graphrearrangecanvasapp.graphs

import androidx.compose.animation.animateContentSize
import androidx.compose.runtime.Composable
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun ColumnGraph(expanded: Boolean, onClick: () -> Unit)
{

    val values = listOf(5,2,9,4,7,5, 8,6, 12)
    Box(modifier = Modifier.animateContentSize().size(if(expanded) 300.dp else 150.dp)
        .clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null
        ) {
            onClick()
        })
    {

        Canvas(modifier = Modifier.fillMaxSize()){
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
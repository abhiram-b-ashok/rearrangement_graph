package com.example.graphrearrangecanvasapp.graphs

import androidx.compose.animation.SharedTransitionScope.PlaceHolderSize.Companion.animatedSize
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.runtime.Composable
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun PieGraph(expanded: Boolean, onClick: () -> Unit)
{
    val values = listOf(10f, 20f, 30f, 40f)
    val colors = listOf(Color(0xFFF8E9A1), Color(0xFFFF8A5B), Color(0xFF0077B6), Color(0xFF03045E))
    val total = values.sum()
    var startAngle = -90f

    Box(modifier = Modifier.animateContentSize().size(if(expanded) 300.dp else 150.dp)
        .clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null
        ) {
            onClick()
        }) {
        Canvas(modifier = Modifier.fillMaxSize())
        {
            drawRect(
                color = Color(0xFF64C5EB),
                topLeft = Offset.Zero,
                size = size
            )

            values.forEachIndexed { index, value ->
                val sweepAngle = value/total * 360f
                drawArc(
                    color = colors[index],
                    startAngle = startAngle,
                    sweepAngle = sweepAngle,
                    useCenter = true,
                    size = Size(width = size.width*0.8f, height = size.height*0.8f),
                    topLeft = Offset(x = (size.width - size.width*0.8f)/2f, y = (size.height - size.height*0.8f)/2f)
                )
                startAngle += sweepAngle
            }


            drawCircle(
                color = Color.White,
                radius = size.width*0.4f,
                center = Offset(x = size.width*0.5f, y = size.height*0.5f),
                style = Stroke(width = 1.dp.toPx())
            )


        }
    }

}
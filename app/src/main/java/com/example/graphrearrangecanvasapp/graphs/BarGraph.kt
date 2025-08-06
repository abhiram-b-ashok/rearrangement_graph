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
fun BarGraph(expanded: Boolean, onClick: () -> Unit) {
    val values = listOf(15, 2, 9, 4, 7)

    Box(
        modifier = Modifier
            .animateContentSize()
            .size(if (expanded) 300.dp else 150.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                onClick()
            }
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRect(
                color = Color(0xFFE84D8A),
                topLeft = Offset.Zero,
                size = size
            )

            val interval = (size.width / values.size) - 10

            val borderPath = Path().apply {
                moveTo(6.0f, 0f)
                lineTo(6.0f, size.height - 6.0f)
                lineTo(size.width, size.height - 6.0f)
            }

            val pointsPath = Path().apply {
                values.forEachIndexed { index, value ->
                    moveTo((interval * (index + 1) - 6.0f), size.height - 6.0f)
                    lineTo((interval * (index + 1) - 6.0f), size.height - (value * 20f))
                }
            }

            drawPath(pointsPath, color = Color(0xFF27391D), style = Stroke(width = 25.0f))
            drawPath(borderPath, color = Color.White, style = Stroke(width = 2.0f))
        }
    }
}

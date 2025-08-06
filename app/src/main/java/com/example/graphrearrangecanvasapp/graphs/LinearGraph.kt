package com.example.graphrearrangecanvasapp.graphs

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp

@Composable
fun LinearGraph(expanded: Boolean, onClick: () -> Unit)
{

    Box(modifier = Modifier.animateContentSize()
        .size(if(expanded) 300.dp else 150.dp)
        .background(color = Color.Magenta)
        .clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null
        ) {
            onClick()
        }){
        Canvas(
            modifier = Modifier.fillMaxSize()
        )
        {
            drawRect(
                color = Color(0xFF7F58AF),
                topLeft = Offset.Zero,
                size = size
            )
            val borderPath = Path().let {
                it.moveTo(6.0f, 0f)
                it.lineTo(6.0f, size.height-6.0f)
                it.lineTo(size.width, size.height-6.0f)
                it
            }

            val linearGraphPath = Path().let {
                it.moveTo(6.0f, size.height-6.0f)
                it.lineTo(26.0f, size.height*0.3f)
                it.lineTo(35.2f, size.height*0.5f)
                it.lineTo(47.2f, size.height*0.7f)
                it.lineTo(69.2f, size.height*0.5f)
                it.lineTo(81.2f, size.height*0.3f)
                it.lineTo(96.0f, size.height*0.2f)
                it.lineTo(105.2f, size.height*0.1f)
                it.lineTo(117.2f, size.height*0.2f)
                it.lineTo(129.2f, size.height*0.3f)
                it.lineTo(141.2f, size.height*0.4f)
                it.lineTo(156.0f, size.height*0.5f)
                it.lineTo(165.2f, size.height*0.6f)
                it.lineTo(177.2f, size.height*0.7f)
                it.lineTo(189.2f, size.height*0.8f)
                it.lineTo(201.2f, size.height*0.9f)
                it.lineTo(216.0f, size.height*0.5f)
                it.lineTo(225.2f, size.height*0.4f)
                it.lineTo(237.2f, size.height*0.3f)
                it.lineTo(size.width, size.height-6.0f)

                it

            }
            drawPath(path = linearGraphPath, color = Color(0xFFA8DACD), style = Stroke(width = 1.dp.toPx()))
            drawPath(path = borderPath, color = Color(0xFFEB68A0), style = Stroke(width = 1.dp.toPx()))


        }
    }

}
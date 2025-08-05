package com.example.graphrearrangecanvasapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.graphrearrangecanvasapp.graphs.BarGraph
import com.example.graphrearrangecanvasapp.graphs.ColumnGraph
import com.example.graphrearrangecanvasapp.graphs.LinearGraph
import com.example.graphrearrangecanvasapp.graphs.PieGraph

@Composable
fun MainScreen(modifier: Modifier = Modifier)
{
    val list: List<@Composable ()-> Unit> = listOf({ LinearGraph() }, { PieGraph() }, { BarGraph() }, { ColumnGraph() })
    Box(modifier.background(color = Color.Yellow).fillMaxWidth().padding(25.dp) )
    {
        LazyVerticalGrid(columns = GridCells.Fixed(2), verticalArrangement = Arrangement.spacedBy(10.dp), horizontalArrangement = Arrangement.Center)
        {
            items(list)
            {
                it.invoke()
            }
        }
    }
}

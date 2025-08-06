package com.example.graphrearrangecanvasapp

import android.R.attr.onClick
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key.Companion.I
import androidx.compose.ui.unit.dp
import com.example.graphrearrangecanvasapp.graphs.BarGraph
import com.example.graphrearrangecanvasapp.graphs.ColumnGraph
import com.example.graphrearrangecanvasapp.graphs.LinearGraph
import com.example.graphrearrangecanvasapp.graphs.PieGraph

//@Composable
//fun MainScreen(modifier: Modifier = Modifier) {
//
//    val expandedIndex = remember { mutableIntStateOf(-1) }
//
//    val graphList: MutableList<@Composable (Boolean, () -> Unit) -> Unit> = mutableListOf(
//        { expanded, onClick -> LinearGraph(expanded, onClick) },
//        { expanded, onClick -> PieGraph(expanded, onClick) },
//        { expanded, onClick -> BarGraph(expanded, onClick) },
//        { expanded, onClick -> ColumnGraph(expanded, onClick) }
//    )
//
//    LazyVerticalGrid(
//        columns = GridCells.Adaptive(150.dp),
//        modifier = modifier
//            .fillMaxSize()
//            .background(Color.Yellow)
//            .padding(16.dp)
//    ) {
//        itemsIndexed(
//            items = graphList,
//            span = { index, _ ->
//                if (index == expandedIndex.value) {
//                    GridItemSpan(maxLineSpan)
//                } else {
//                    GridItemSpan(1)
//                }
//            }
//        ) { index, graphComposable ->
//            val isExpanded = index == expandedIndex.value
//            graphComposable(isExpanded) {
//                expandedIndex.value = if (isExpanded) -1 else index
//            }
//        }
//    }
//}

//@Composable
//fun MainScreen(modifier: Modifier = Modifier) {
//    var expandedIndex by remember { mutableIntStateOf(-1) }
//
//    val graphList: List<@Composable (Boolean, () -> Unit) -> Unit> = listOf(
//        { expanded, onClick -> LinearGraph(expanded, onClick) },
//        { expanded, onClick -> PieGraph(expanded, onClick) },
//        { expanded, onClick -> BarGraph(expanded, onClick) },
//        { expanded, onClick -> ColumnGraph(expanded, onClick) }
//    )
//
//    LazyColumn(
//        modifier = modifier
//            .fillMaxSize()
//            .background(Color.Yellow)
//            .padding(16.dp),
//        verticalArrangement = Arrangement.spacedBy(12.dp)
//    ) {
//        itemsIndexed(graphList) { index, graphComposable ->
//            val isExpanded = index == expandedIndex
//            graphComposable(isExpanded) {
//                expandedIndex = if (isExpanded) -1 else index
//            }
//        }
//    }
//}


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    var expandedIndex by remember { mutableIntStateOf(-1) }

    val allGraphs: List<@Composable (Boolean, () -> Unit) -> Unit> = listOf(
        { expanded, onClick -> LinearGraph(expanded, onClick) },
        { expanded, onClick -> PieGraph(expanded, onClick) },
        { expanded, onClick -> BarGraph(expanded, onClick) },
        { expanded, onClick -> ColumnGraph(expanded, onClick) }
    )

    val reorderedList = if (expandedIndex == -1) {
        allGraphs
    } else {
        val selected = allGraphs[expandedIndex]
        val remaining = allGraphs.toMutableList().apply { removeAt(expandedIndex) }
        listOf(selected) + remaining
    }

    Box(modifier = Modifier.fillMaxSize().background(Color.DarkGray), contentAlignment = Alignment.Center) {
        LazyColumn {
            if (expandedIndex != -1) {

                // Top full-width expanded item
                item {
                        reorderedList[0](true) { expandedIndex = -1 }
                    }

                // Remaining items in rows of 2
                items(reorderedList.drop(1).chunked(2)) { pair ->
                    Row(
                        modifier = Modifier.width(300.dp),
                    ) {
                        pair.forEachIndexed { i, graphComposable ->
                            Box {
                                graphComposable(false) {
                                    expandedIndex = allGraphs.indexOf(graphComposable)
                                }
                            }

                        }
                    }
                }
            } else {
                // No expanded item, show all in rows of 2
                items(reorderedList.chunked(2)) { pair ->
                    Row(
                        modifier = Modifier.width(300.dp),
                    ) {
                        pair.forEachIndexed { i, graphComposable ->
                            Box {
                                graphComposable(false) {
                                    expandedIndex = allGraphs.indexOf(graphComposable)
                                }
                            }

                        }
                    }
                }
            }
        }
    }
}


//        val expandedStates = remember { mutableStateMapOf<Int, Boolean>() }
//        val expanded = remember { mutableStateOf(Boolean) }
//        FlowRow(
//            modifier = Modifier.fillMaxSize(),
//            horizontalArrangement = Arrangement.spacedBy(8.dp),
//            verticalArrangement = Arrangement.spacedBy(8.dp),
//            maxItemsInEachRow = Int.MAX_VALUE // simulate adaptive behavior
//        ) {
//            list.forEach { item ->
//                Box(
//                    modifier = Modifier.widthIn(min = 150.dp) // simulate adaptive column width
//                ) {
//                    item.invoke(expandedStates[0]?:false, {expandedStates[0] = !(expandedStates[0]?:false)})
//                }
//            }
//        }
//    }
//}



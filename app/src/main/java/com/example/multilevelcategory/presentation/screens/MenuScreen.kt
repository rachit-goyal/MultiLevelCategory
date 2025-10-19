package com.example.multilevelcategory.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.multilevelcategory.presentation.viewmodel.MenuViewModel

@Composable
fun MenuScreen(viewModel: MenuViewModel = hiltViewModel(), modifier: Modifier) {
    val nodes by viewModel.currentList.collectAsStateWithLifecycle()
    val breadcrumb by viewModel.breadcrumb.collectAsStateWithLifecycle()

    Column(modifier = modifier.fillMaxSize()) {
        LazyRow(modifier = Modifier.padding(8.dp)) {
            itemsIndexed(breadcrumb) { index, label ->
                Text(
                    text = label,
                    modifier = Modifier
                        .clickable { viewModel.onBreadcrumbClicked(index) }
                        .padding(end = 4.dp),
                    color = Color.Blue
                )
                if (index < breadcrumb.lastIndex) Text("> ")
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(8.dp)
        ) {
            items(nodes) { node ->
                Card(
                    modifier = Modifier
                        .padding(8.dp)
                        .fillMaxWidth()
                        .clickable { viewModel.onNodeClicked(node) },
                    colors = CardDefaults.cardColors(
                        containerColor = if (node.children.isNotEmpty())
                            Color(0xFFE3F2FD) else Color(0xFFFFF59D)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(node.name, fontWeight = FontWeight.Bold)
                        node.price?.let { Text("₹$it", fontSize = 12.sp) }
                    }
                }
            }
        }
    }
}
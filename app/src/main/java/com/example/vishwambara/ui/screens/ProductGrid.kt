package com.example.vishwambara.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vishwambara.data.Product
import com.example.vishwambara.data.dummyProducts
import com.example.vishwambara.ui.components.ProductCard
import com.example.vishwambara.ui.theme.VishwambaraTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductGrid(
    modifier: Modifier = Modifier,
    category: String?,
    onProductClick: (Product) -> Unit = {},
    onCartClick: () -> Unit = {},
    onSettingsClick: () -> Unit = {}
) {
    val products = if (category == null) dummyProducts else dummyProducts.filter { it.category == category }
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = { Text(if (category == "dairy") "Dairy Products" else "Spices") },
                actions = {
                    IconButton(onClick = onSettingsClick) {
                        Icon(Icons.Default.Settings, contentDescription = "Settings")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onCartClick) {
                Icon(Icons.Default.ShoppingCart, contentDescription = "Shopping Cart")
            }
        }
    ) { paddingValues ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.padding(paddingValues).padding(8.dp)
        ) {
            items(products) { product ->
                ProductCard(product = product, onProductClick = { onProductClick(product) })
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductGridPreview() {
    VishwambaraTheme {
        ProductGrid(category = "dairy")
    }
}

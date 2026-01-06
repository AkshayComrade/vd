package com.example.vishwambara.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.vishwambara.R
import com.example.vishwambara.data.CartItem
import com.example.vishwambara.data.Product
import com.example.vishwambara.data.ProductVariant
import com.example.vishwambara.data.dummyProducts
import com.example.vishwambara.ui.theme.VishwambaraTheme
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(
    product: Product, 
    modifier: Modifier = Modifier,
    cartViewModel: CartViewModel = viewModel()
) {
    var selectedQuantity by remember { mutableStateOf("500 ml") }
    val prices = mapOf("250 ml" to 20.0, "500 ml" to 38.0, "1000 ml" to 75.0)
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) {
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(it)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color(0xFFE3F2FD)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(id = R.drawable.milk),
                    contentDescription = product.name,
                    modifier = Modifier.size(150.dp)
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = product.name,
                style = MaterialTheme.typography.headlineMedium
            )
            Spacer(modifier = Modifier.height(8.dp))
            Row {
                (product.variant as? ProductVariant.MilkVariant)?.qualityTags?.forEach { tag ->
                    Text(
                        text = tag,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier
                            .background(Color.LightGray, RoundedCornerShape(4.dp))
                            .padding(4.dp)
                    )
                    Spacer(modifier = Modifier.size(4.dp))
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            (product.variant as? ProductVariant.MilkVariant)?.let {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    it.quantityOptions.forEach { quantity ->
                        OutlinedButton(
                            onClick = { selectedQuantity = quantity },
                            shape = RoundedCornerShape(8.dp),
                            colors = if (selectedQuantity == quantity) ButtonDefaults.outlinedButtonColors(containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.1f)) else ButtonDefaults.outlinedButtonColors()
                        ) {
                            Text(text = quantity)
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Price: ₹${prices[selectedQuantity]}",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = { 
                    val cartItem = CartItem(
                        id = product.id,
                        name = product.name,
                        price = prices[selectedQuantity] ?: 0.0,
                        imageRes = product.imageRes,
                        quantity = 1
                    )
                    cartViewModel.addToCart(cartItem)
                    scope.launch {
                        snackbarHostState.showSnackbar("Added to cart")
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 32.dp)
            ) {
                Text("Add to Cart")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ProductDetailScreenPreview() {
    VishwambaraTheme {
        ProductDetailScreen(product = dummyProducts.first())
    }
}

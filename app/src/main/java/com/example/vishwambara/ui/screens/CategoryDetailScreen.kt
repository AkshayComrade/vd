package com.example.vishwambara.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.vishwambara.data.Product
import com.example.vishwambara.data.ProductVariant
import com.example.vishwambara.data.dummyProducts

@Composable
fun CategoryDetailScreen(product: Product, modifier: Modifier = Modifier) {
    var selectedQuantity by remember { mutableStateOf("") }
    var selectedPaneerType by remember { mutableStateOf("") }
    var quantity by remember { mutableIntStateOf(1) }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = product.imageRes),
            contentDescription = product.name,
            modifier = Modifier.size(200.dp)
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = product.name,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = product.description,
            style = MaterialTheme.typography.bodyLarge
        )
        Spacer(modifier = Modifier.height(16.dp))

        when (val variant = product.variant) {
            is ProductVariant.MilkVariant -> MilkDetails(
                variant = variant,
                selectedQuantity = selectedQuantity,
                onQuantitySelected = { selectedQuantity = it }
            )
            is ProductVariant.CurdVariant -> CurdDetails(
                variant = variant,
                selectedQuantity = selectedQuantity,
                onQuantitySelected = { selectedQuantity = it }
            )
            is ProductVariant.PaneerVariant -> PaneerDetails(
                variant = variant,
                selectedType = selectedPaneerType,
                onTypeSelected = { selectedPaneerType = it },
                selectedQuantity = selectedQuantity,
                onQuantitySelected = { selectedQuantity = it }
            )
            is ProductVariant.ButterVariant -> ButterDetails(
                variant = variant,
                selectedQuantity = selectedQuantity,
                onQuantitySelected = { selectedQuantity = it }
            )
            is ProductVariant.SpicesVariant -> SpicesDetails(
                variant = variant,
                selectedQuantity = selectedQuantity,
                onQuantitySelected = { selectedQuantity = it }
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        QuantitySelector(quantity = quantity, onQuantityChange = { quantity = it })

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = { /* Add to cart logic */ }, modifier = Modifier.fillMaxWidth()) {
            Text(text = "Add to Cart")
        }
    }
}

@Composable
fun MilkDetails(variant: ProductVariant.MilkVariant, selectedQuantity: String, onQuantitySelected: (String) -> Unit) {
    Column {
        OptionSelector(title = "Quantity", options = variant.quantityOptions, selectedOption = selectedQuantity, onOptionSelected = onQuantitySelected)
        Spacer(modifier = Modifier.height(16.dp))
        QualityTags(tags = variant.qualityTags)
    }
}

@Composable
fun CurdDetails(variant: ProductVariant.CurdVariant, selectedQuantity: String, onQuantitySelected: (String) -> Unit) {
    OptionSelector(title = "Quantity", options = variant.quantityOptions, selectedOption = selectedQuantity, onOptionSelected = onQuantitySelected)
}

@Composable
fun PaneerDetails(
    variant: ProductVariant.PaneerVariant,
    selectedType: String,
    onTypeSelected: (String) -> Unit,
    selectedQuantity: String,
    onQuantitySelected: (String) -> Unit
) {
    Column {
        OptionSelector(title = "Type", options = variant.types, selectedOption = selectedType, onOptionSelected = onTypeSelected)
        Spacer(modifier = Modifier.height(16.dp))
        OptionSelector(title = "Quantity", options = variant.quantityOptions, selectedOption = selectedQuantity, onOptionSelected = onQuantitySelected)
    }
}

@Composable
fun ButterDetails(variant: ProductVariant.ButterVariant, selectedQuantity: String, onQuantitySelected: (String) -> Unit) {
    OptionSelector(title = "Quantity", options = variant.quantityOptions, selectedOption = selectedQuantity, onOptionSelected = onQuantitySelected)
}

@Composable
fun SpicesDetails(variant: ProductVariant.SpicesVariant, selectedQuantity: String, onQuantitySelected: (String) -> Unit) {
    OptionSelector(title = "Quantity", options = variant.quantityOptions, selectedOption = selectedQuantity, onOptionSelected = onQuantitySelected)
}

@Composable
fun OptionSelector(title: String, options: List<String>, selectedOption: String, onOptionSelected: (String) -> Unit) {
    Column {
        Text(text = title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            options.forEach { option ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = (option == selectedOption),
                        onClick = { onOptionSelected(option) }
                    )
                    Text(text = option, style = MaterialTheme.typography.bodyMedium)
                }
            }
        }
    }
}

@Composable
fun QualityTags(tags: List<String>) {
    Column {
        Text(text = "Quality", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            tags.forEach { tag ->
                Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                    Text(text = tag, modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp), style = MaterialTheme.typography.labelSmall)
                }
            }
        }
    }
}

@Composable
fun QuantitySelector(quantity: Int, onQuantityChange: (Int) -> Unit) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        IconButton(onClick = { if (quantity > 1) onQuantityChange(quantity - 1) }) {
            Text(text = "-", style = MaterialTheme.typography.headlineSmall)
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(text = quantity.toString(), style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.width(16.dp))
        IconButton(onClick = { onQuantityChange(quantity + 1) }) {
            Text(text = "+", style = MaterialTheme.typography.headlineSmall)
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CategoryDetailScreenPreview() {
    CategoryDetailScreen(product = dummyProducts.first())
}

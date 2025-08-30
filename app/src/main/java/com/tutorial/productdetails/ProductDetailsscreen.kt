package com.tutorial.productdetails

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.tutorial.productdetails.data.ProductDetails
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

import coil.compose.AsyncImage
import com.tutorial.productdetails.ui.theme.AppDatabase

@Composable
fun ProductDetailsScreen(productId: Int, db: AppDatabase,navController:NavHostController) {
    var product by remember { mutableStateOf<ProductDetails?>(null) }

    LaunchedEffect(Unit) {
        product = withContext(Dispatchers.IO) {
            db.productDao().getProductById(productId)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        product?.let {
            Text("Name: ${it.productName}", style = MaterialTheme.typography.headlineMedium)
            AsyncImage(
                model = it.productImagePath,
                contentDescription = "Product Image",
                modifier = Modifier.size(200.dp)
            )
            Text("Price: ₹${it.productPrice}")
            Text("Description: ${it.productDescription}")
        } ?: Text("Product not found.")
        Button(onClick = { navController.popBackStack() }) {
            Text("← Back")
        }

    }
}

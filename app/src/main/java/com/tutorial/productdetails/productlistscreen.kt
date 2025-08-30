package com.tutorial.productdetails

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tutorial.productdetails.data.ProductDetails
import com.tutorial.productdetails.ui.theme.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable

fun productlistscreen(navController: NavController, db: AppDatabase) {

    Scaffold( ){
        Text(text = "Product Details", modifier = Modifier.padding(it))

        var customers by remember { mutableStateOf(listOf<ProductDetails>()) }

        LaunchedEffect(Unit) {
            customers = withContext(Dispatchers.IO) {
                db.productDao().getAllProducts()
            }
        }

        Column(modifier = Modifier.padding(16.dp)) {
            Button(onClick = { navController.popBackStack() },
                colors = ButtonDefaults.buttonColors(contentColor = Color.White, containerColor = Color.Black)
            ) {
                Text("Back")
            }
            LazyColumn {
                items(customers) { customer ->
                    Card(modifier = Modifier.padding(8.dp)) {
                        Column(
                            modifier = Modifier
                                .padding(8.dp)
                                .fillMaxWidth()
                        ) {
                            Text("ID: ${customer.productId}")
                            Text("Name: ${customer.productName}")

                            Row {
                                Spacer(modifier = Modifier.width(250.dp))
                                Button(onClick = {
                                    CoroutineScope(Dispatchers.IO).launch {
                                        db.productDao().deleteCustomer(customer)
                                        customers = db.productDao().getAllProducts()
                                    }
                                },
                                    modifier = Modifier.background(Color.Black),
                                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black,
                                        contentColor = Color.White),
                                    shape = CircleShape
                                ) {
                                    Text("Delete")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
package com.tutorial.productdetails

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tutorial.productdetails.data.CustomerDetails
import com.tutorial.productdetails.ui.theme.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun EditCustomerScreen(navController: NavController, db: AppDatabase, customerId: Int) {
    var customer by remember { mutableStateOf<CustomerDetails?>(null) }
    var name by remember { mutableStateOf("") }
    var productId by remember { mutableStateOf("") }

    // AlertDialog state
    var showDialog by remember { mutableStateOf(false) }
    var dialogMessage by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        withContext(Dispatchers.IO) {
            val fetchedCustomer = db.customerDao().getCustomerById(customerId)
            fetchedCustomer?.let {
                customer = it
                name = it.customerName
                productId = it.productId.toString()
            }
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Button(onClick = { navController.popBackStack() }) {
            Text("← Back")
        }

        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Customer Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = productId,
            onValueChange = { productId = it },
            label = { Text("Product ID") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                customer?.let {
                    val newProductId = productId.toIntOrNull()
                    if (newProductId == null) {
                        dialogMessage = "Invalid product ID."
                        showDialog = true
                    } else {
                        CoroutineScope(Dispatchers.IO).launch {
                            val productExists = db.productDao().getProductById(newProductId)
                            if (productExists == null) {
                                dialogMessage = "Product ID $newProductId does not exist!"
                                showDialog = true
                            } else {
                                val updatedCustomer = it.copy(
                                    customerName = name,
                                    productId = newProductId
                                )
                                db.customerDao().updateCustomer(updatedCustomer)
                                withContext(Dispatchers.Main) {
                                    navController.popBackStack()
                                }
                            }
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save")
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            confirmButton = {
                Button(onClick = { showDialog = false }) {
                    Text("OK")
                }
            },
            title = { Text("Update Failed") },
            text = { Text(dialogMessage) }
        )
    }
}

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.tutorial.productdetails.data.CustomerDetails
import com.tutorial.productdetails.ui.theme.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun InputScreen(navController: NavHostController, db: AppDatabase) {
    var customerName by remember { mutableStateOf("") }
    var customerId by remember { mutableStateOf("") }
    var productId by remember { mutableStateOf("") }
    var showDialog by remember { mutableStateOf(false) }
    var dialogMessage by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Enter Customer Details", style = MaterialTheme.typography.headlineMedium)

        OutlinedTextField(
            value = customerName,
            onValueChange = { customerName = it },
            label = { Text("Customer Name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = customerId,
            onValueChange = { customerId = it },
            label = { Text("Customer ID") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = productId,
            onValueChange = { productId = it },
            label = { Text("Product ID") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                if (customerName.isNotBlank() && customerId.isNotBlank() && productId.isNotBlank()) {
                    CoroutineScope(Dispatchers.IO).launch {
                        val customerExists = db.customerDao().getCustomerById(customerId.toInt())
                        val productExists = db.productDao().getProductById(productId.toInt())
                        withContext(Dispatchers.Main) {
                            when {
                                customerExists != null -> {
                                    dialogMessage = "Customer ID already exists!"
                                    showDialog = true
                                }
                                productExists == null -> {
                                    dialogMessage = "No item present"
                                    showDialog = true
                                }
                                else -> {
                                    CoroutineScope(Dispatchers.IO).launch {
                                        db.customerDao().insertCustomer(
                                            CustomerDetails(
                                                customerId = customerId.toInt(),
                                                customerName = customerName,
                                                productId = productId.toInt()
                                            )
                                        )
                                        withContext(Dispatchers.Main) {
                                            navController.navigate("details/${productId.toInt()}")
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Submit")
        }

        Button(
            onClick = { navController.navigate("customer_list") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("View Customers")
        }
        Button(onClick = {
            navController.navigate("product_list") },
            modifier = Modifier.fillMaxWidth()) {
            Text(text = "Product Details")
        }
    }

    // Show Dialog if customer or product ID already exists
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Alert") },
            text = { Text(dialogMessage) },
            confirmButton = {
                Button(
                    onClick = {
                        showDialog = false // Close dialog
                    }
                ) {
                    Text("OK")
                }
            }
        )
    }
}


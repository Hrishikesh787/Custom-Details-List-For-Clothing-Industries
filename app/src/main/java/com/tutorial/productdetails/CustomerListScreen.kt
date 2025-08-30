package com.tutorial.productdetails

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.tutorial.productdetails.data.CustomerDetails
import com.tutorial.productdetails.ui.theme.AppDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

@Composable
fun CustomerListScreen(navController: NavController, db: AppDatabase) {
    var customers by remember { mutableStateOf(listOf<CustomerDetails>()) }

    LaunchedEffect(Unit) {
        customers = withContext(Dispatchers.IO) {
            db.customerDao().getAllCustomers()
        }
    }

    Column(modifier = Modifier.padding(16.dp)) {
        Button(onClick = { navController.popBackStack() }) {
            Text("← Back")
        }

        LazyColumn {
            items(customers) { customer ->
                Card(modifier = Modifier.padding(8.dp)) {
                    Column(modifier = Modifier.padding(8.dp).fillMaxWidth()) {
                        Text("ID: ${customer.customerId}")
                        Text("Name: ${customer.customerName}")
                        Text("Product ID: ${customer.productId}")

                        Row {
                            Button(onClick = {
                                navController.navigate("edit_customer/${customer.customerId}")
                            }) {
                                Text("Edit")
                            }
                            Spacer(modifier = Modifier.width(180.dp))
                            Button(onClick = {
                                CoroutineScope(Dispatchers.IO).launch {
                                    db.customerDao().deleteCustomer(customer)
                                    customers = db.customerDao().getAllCustomers()
                                }
                            }) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}

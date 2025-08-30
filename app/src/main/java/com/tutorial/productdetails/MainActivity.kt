package com.tutorial.productdetails

import InputScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.tutorial.productdetails.ui.theme.AppDatabase

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val db = AppDatabase.getDatabase(applicationContext)

        setContent {
            MaterialTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "input") {
                    composable("input") {
                        InputScreen(navController, db)
                    }
                    composable(
                        "details/{productId}",
                        arguments = listOf(navArgument("productId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val productId = backStackEntry.arguments?.getInt("productId") ?: 0
                        ProductDetailsScreen(productId, db, navController)
                    }
                    composable("customer_list") {
                        CustomerListScreen(navController = navController, db = db)
                    }
                    composable("edit_customer/{customerId}") { backStackEntry ->
                        val customerId =
                            backStackEntry.arguments?.getString("customerId")?.toIntOrNull()
                        customerId?.let {
                            EditCustomerScreen(
                                navController = navController,
                                db = db,
                                customerId = it
                            )

                        }
                    }
                    composable("product_list"){
                        productlistscreen(navController=navController,db=db)
                    }
                }
            }
        }
    }
}

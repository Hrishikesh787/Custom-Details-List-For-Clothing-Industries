package com.tutorial.productdetails.ui.theme

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.tutorial.productdetails.data.CustomerDao
import com.tutorial.productdetails.data.CustomerDetails
import com.tutorial.productdetails.data.ProductDao
import com.tutorial.productdetails.data.ProductDetails
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [CustomerDetails::class, ProductDetails::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun customerDao(): CustomerDao
    abstract fun productDao(): ProductDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "product_db"
                )
                    .addCallback(object : Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            CoroutineScope(Dispatchers.IO).launch {
                                getDatabase(context).productDao().insertAll(
                                    listOf(
                                        ProductDetails(
                                            1, "Shirt", 299.0, "Cotton Shirt",
                                            "android.resource://com.tutorial.productdetails/drawable/shirt"
                                        ),
                                        ProductDetails(
                                            2, "Jeans", 499.0, "Blue Jeans",
                                            "android.resource://com.tutorial.productdetails/drawable/jeans"
                                        ),
                                        ProductDetails(
                                            3, "Skirt", 300.0, "Casual Skirt",
                                            "android.resource://com.tutorial.productdetails/drawable/skirt"
                                        ),
                                        ProductDetails(
                                            4, "Hoodie", 1200.0, "Warm winter hoodie",
                                            "android.resource://com.tutorial.productdetails/drawable/hoodie"
                                        ),
                                        ProductDetails(
                                            5, "T-Shirt", 199.0, "Basic white T-Shirt",
                                            "android.resource://com.tutorial.productdetails/drawable/tshirt"
                                        ),
                                        ProductDetails(
                                            6, "Jacket", 1499.0, "Leather biker jacket",
                                            "android.resource://com.tutorial.productdetails/drawable/jacket"
                                        ),
                                        ProductDetails(
                                            7, "Sweater", 899.0, "Woolen knitted sweater",
                                            "android.resource://com.tutorial.productdetails/drawable/sweater"
                                        ),
                                        ProductDetails(
                                            8, "Cap", 149.0, "Stylish baseball cap",
                                            "android.resource://com.tutorial.productdetails/drawable/cap"
                                        ),
                                        ProductDetails(
                                            9, "Shorts", 349.0, "Summer cotton shorts",
                                            "android.resource://com.tutorial.productdetails/drawable/shorts"
                                        ),
                                        ProductDetails(
                                            10, "Blazer", 1799.0, "Formal black blazer",
                                            "android.resource://com.tutorial.productdetails/drawable/blazer"
                                        )
                                    )

                                )
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}


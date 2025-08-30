package com.tutorial.productdetails.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface ProductDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(products: List<ProductDetails>)

    @Query("SELECT * FROM productdetails WHERE productId = :productId LIMIT 1")
    suspend fun getProductById(productId: Int): ProductDetails?

    @Query("SELECT * FROM productdetails")
    suspend fun getAllProducts(): List<ProductDetails>

    @Delete
    suspend fun deleteCustomer(customer: ProductDetails)
}


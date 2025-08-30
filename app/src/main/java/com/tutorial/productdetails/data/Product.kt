package com.tutorial.productdetails.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class ProductDetails(
    @PrimaryKey val productId: Int,
    val productName: String,
    val productPrice: Double,
    val productDescription: String,
    val productImagePath: String
)



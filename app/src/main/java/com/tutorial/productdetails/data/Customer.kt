package com.tutorial.productdetails.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    foreignKeys = [ForeignKey(
        entity = ProductDetails::class,
        parentColumns = ["productId"],
        childColumns = ["productId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class CustomerDetails(
    @PrimaryKey val customerId: Int,
    val customerName: String,
    val productId: Int
)


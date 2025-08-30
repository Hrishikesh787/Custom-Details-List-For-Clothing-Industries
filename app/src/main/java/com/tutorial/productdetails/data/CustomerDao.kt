package com.tutorial.productdetails.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update

@Dao
interface CustomerDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomer(customer: CustomerDetails)

    @Delete
    suspend fun deleteCustomer(customer: CustomerDetails)

    @Update
    suspend fun updateCustomer(customer: CustomerDetails)

    @Query("SELECT * FROM customerDetails WHERE customerId = :id LIMIT 1")
    suspend fun getCustomerById(id: Int): CustomerDetails?

    @Query("SELECT * FROM customerDetails")
    suspend fun getAllCustomers(): List<CustomerDetails>
}

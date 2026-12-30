package com.shikantoptical.app

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface CustomerDao {

    @Insert
    suspend fun insertCustomer(customer: Customer)

    @Update
    suspend fun updateCustomer(customer: Customer)

    @Delete
    suspend fun deleteCustomer(customer: Customer)

    @Query("SELECT * FROM customers ORDER BY id DESC")
    fun getAllCustomers(): Flow<List<Customer>>

    @Query("""
        SELECT * FROM customers
        WHERE name LIKE '%' || :search || '%'
        OR phone LIKE '%' || :search || '%'
        ORDER BY id DESC
    """)
    fun searchCustomers(search: String): Flow<List<Customer>>
}

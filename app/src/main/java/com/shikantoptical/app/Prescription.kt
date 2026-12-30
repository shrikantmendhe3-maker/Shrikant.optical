package com.shikantoptical.app

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Entity(
    tableName = "prescriptions",
    foreignKeys = [
        ForeignKey(
            entity = Customer::class,
            parentColumns = ["id"],
            childColumns = ["customerId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("customerId")]
)
data class Prescription(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val customerId: Int,
    val rightSph: String = "",
    val rightCyl: String = "",
    val rightAxis: String = "",
    val leftSph: String = "",
    val leftCyl: String = "",
    val leftAxis: String = "",
    val addPower: String = "",
    val pd: String = "",
    val doctorName: String = "",
    val prescriptionDate: Long = System.currentTimeMillis()
)

@Dao
interface PrescriptionDao {

    @Insert
    suspend fun insert(prescription: Prescription)

    @Update
    suspend fun update(prescription: Prescription)

    @Query(
        "SELECT * FROM prescriptions WHERE customerId = :customerId ORDER BY prescriptionDate DESC"
    )
    fun getByCustomer(customerId: Int): Flow<List<Prescription>>
}

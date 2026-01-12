package com.yourname.spendsense.data.local.dao

import androidx.room.*
import com.yourname.spendsense.data.model.Income
import kotlinx.coroutines.flow.Flow

@Dao
interface IncomeDao {
    @Query("SELECT * FROM incomes ORDER BY date DESC")
    fun getAllIncomes(): Flow<List<Income>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(income: Income)

    @Delete
    suspend fun delete(income: Income)

    @Query("DELETE FROM incomes")
    suspend fun deleteAll()
}
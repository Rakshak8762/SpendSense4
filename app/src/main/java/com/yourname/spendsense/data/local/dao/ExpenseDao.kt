package com.yourname.spendsense.data.local.dao

import androidx.room.*
import com.yourname.spendsense.data.local.entities.ExpenseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ExpenseDao {
    @Query("SELECT * FROM expenses ORDER BY timestamp DESC")
    fun getAllTransactions(): Flow<List<ExpenseEntity>>

    @Query("SELECT * FROM expenses WHERE type = 'expense' ORDER BY timestamp DESC")
    fun getAllExpenses(): Flow<List<ExpenseEntity>>

    @Query("SELECT * FROM expenses WHERE type = 'income' ORDER BY timestamp DESC")
    fun getAllIncome(): Flow<List<ExpenseEntity>>

    @Query("SELECT SUM(amount) FROM expenses WHERE type = 'expense'")
    fun getTotalExpenses(): Flow<Double?>

    @Query("SELECT SUM(amount) FROM expenses WHERE type = 'income'")
    fun getTotalIncome(): Flow<Double?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(expense: ExpenseEntity)

    @Delete
    suspend fun deleteTransaction(expense: ExpenseEntity)

    @Query("DELETE FROM expenses")
    suspend fun deleteAllTransactions()
}
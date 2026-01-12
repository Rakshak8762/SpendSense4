package com.yourname.spendsense.data.repository

import com.yourname.spendsense.data.local.dao.ExpenseDao
import com.yourname.spendsense.data.local.entity.Expense
import kotlinx.coroutines.flow.Flow

class TransactionRepository(private val expenseDao: ExpenseDao) {

    // Get all expenses
    fun getAllExpenses(): Flow<List<Expense>> {
        return expenseDao.getAllExpenses()
    }

    // Insert expense
    suspend fun insertExpense(expense: Expense) {
        expenseDao.insertExpense(expense)
    }

    // Delete expense
    suspend fun deleteExpense(expense: Expense) {
        expenseDao.deleteExpense(expense)
    }

    // Delete all expenses
    suspend fun deleteAllExpenses() {
        expenseDao.deleteAllExpenses()
    }

    // Get expenses by type
    fun getExpensesByType(type: String): Flow<List<Expense>> {
        return expenseDao.getExpensesByType(type)
    }

    // Get total income
    fun getTotalIncome(): Flow<Double?> {
        return expenseDao.getTotalIncome()
    }

    // Get total expense
    fun getTotalExpense(): Flow<Double?> {
        return expenseDao.getTotalExpense()
    }
}
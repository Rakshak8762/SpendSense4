package com.yourname.spendsense.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "expense_table")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val amount: Double,
    val category: String, // "Income" or "Expense"
    val date: Long = System.currentTimeMillis(),
    val isExpense: Boolean
)

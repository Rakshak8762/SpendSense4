package com.yourname.spendsense.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Date

data class Expense(
    val id: String = java.util.UUID.randomUUID().toString(),
    val amount: Double,
    val category: String,
    val description: String,
    val date: Date = Date()
)

class ExpenseViewModel : ViewModel() {
    private val _expenses = MutableStateFlow<List<Expense>>(emptyList())
    val expenses: StateFlow<List<Expense>> = _expenses.asStateFlow()

    private val _totalExpense = MutableStateFlow(0.0)
    val totalExpense: StateFlow<Double> = _totalExpense.asStateFlow()

    fun addExpense(amount: Double, category: String, description: String) {
        viewModelScope.launch {
            val newExpense = Expense(
                amount = amount,
                category = category,
                description = description
            )
            _expenses.value = _expenses.value + newExpense
            calculateTotal()
        }
    }

    fun deleteExpense(expenseId: String) {
        viewModelScope.launch {
            _expenses.value = _expenses.value.filter { it.id != expenseId }
            calculateTotal()
        }
    }

    private fun calculateTotal() {
        _totalExpense.value = _expenses.value.sumOf { it.amount }
    }

    fun getExpensesByCategory(category: String): List<Expense> {
        return _expenses.value.filter { it.category == category }
    }
}
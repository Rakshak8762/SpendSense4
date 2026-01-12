package com.yourname.spendsense.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yourname.spendsense.viewmodel.Expense
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Date

class TransactionViewModel : ViewModel() {
    private val _transactions = MutableStateFlow<List<Expense>>(emptyList())
    val transactions: StateFlow<List<Expense>> = _transactions.asStateFlow()

    private val _totalAmount = MutableStateFlow(0.0)
    val totalAmount: StateFlow<Double> = _totalAmount.asStateFlow()

    fun addTransaction(amount: Double, category: String, description: String) {
        viewModelScope.launch {
            val newTransaction = Expense(
                amount = amount,
                category = category,
                description = description,
                date = Date()
            )
            _transactions.value = _transactions.value + newTransaction
            calculateTotal()
        }
    }

    fun deleteTransaction(transactionId: String) {
        viewModelScope.launch {
            _transactions.value = _transactions.value.filter { it.id != transactionId }
            calculateTotal()
        }
    }

    fun getTransactionsByCategory(category: String): List<Expense> {
        return _transactions.value.filter { it.category == category }
    }

    fun getTransactionsByDateRange(startDate: Date, endDate: Date): List<Expense> {
        return _transactions.value.filter {
            it.date.after(startDate) && it.date.before(endDate)
        }
    }

    private fun calculateTotal() {
        _totalAmount.value = _transactions.value.sumOf { it.amount }
    }

    fun clearAllTransactions() {
        viewModelScope.launch {
            _transactions.value = emptyList()
            _totalAmount.value = 0.0
        }
    }
}
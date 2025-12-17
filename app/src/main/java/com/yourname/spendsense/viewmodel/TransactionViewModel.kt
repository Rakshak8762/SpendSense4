package com.yourname.spendsense.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class Transaction(
    val id: String = "",
    val amount: Double = 0.0,
    val category: String = "",
    val description: String = "",
    val type: String = "expense",
    val date: Long = System.currentTimeMillis()
)

data class TransactionState(
    val transactions: List<Transaction> = emptyList(),
    val isLoading: Boolean = false,
    val totalExpense: Double = 0.0,
    val totalIncome: Double = 0.0,
    val balance: Double = 0.0
)

class TransactionViewModel : ViewModel() {

    private val _transactionState = MutableStateFlow(TransactionState())
    val transactionState: StateFlow<TransactionState> = _transactionState.asStateFlow()

    private val transactions = mutableListOf<Transaction>()

    init {
        loadTransactions()
    }

    private fun loadTransactions() {
        val totalExpense = transactions.filter { it.type == "expense" }.sumOf { it.amount }
        val totalIncome = transactions.filter { it.type == "income" }.sumOf { it.amount }

        _transactionState.value = TransactionState(
            transactions = transactions.sortedByDescending { it.date },
            totalExpense = totalExpense,
            totalIncome = totalIncome,
            balance = totalIncome - totalExpense
        )
    }

    fun addTransaction(amount: Double, category: String, description: String, type: String = "expense") {
        viewModelScope.launch {
            transactions.add(
                Transaction(
                    id = System.currentTimeMillis().toString(),
                    amount = amount,
                    category = category,
                    description = description,
                    type = type,
                    date = System.currentTimeMillis()
                )
            )
            loadTransactions()
        }
    }

    fun deleteTransaction(transactionId: String) {
        viewModelScope.launch {
            transactions.removeAll { it.id == transactionId }
            loadTransactions()
        }
    }
}
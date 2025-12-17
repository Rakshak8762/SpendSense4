package com.yourname.spendsense.data.repository

// Simple Transaction data class (NOT Room entity)
data class Transaction(
    val id: String = "",
    val amount: Double = 0.0,
    val category: String = "",
    val description: String = "",
    val type: String = "expense",
    val date: Long = System.currentTimeMillis()
)

class TransactionRepository {

    // In-memory storage
    private val transactions = mutableListOf<Transaction>()

    fun getAllTransactions(): List<Transaction> {
        return transactions.sortedByDescending { it.date }
    }

    fun addTransaction(transaction: Transaction) {
        transactions.add(transaction)
    }

    fun deleteTransaction(id: String) {
        transactions.removeAll { it.id == id }
    }

    fun updateTransaction(id: String, updatedTransaction: Transaction) {
        val index = transactions.indexOfFirst { it.id == id }
        if (index != -1) {
            transactions[index] = updatedTransaction
        }
    }

    fun getTotalExpense(): Double {
        return transactions
            .filter { it.type == "expense" }
            .sumOf { it.amount }
    }

    fun getTotalIncome(): Double {
        return transactions
            .filter { it.type == "income" }
            .sumOf { it.amount }
    }

    fun getBalance(): Double {
        return getTotalIncome() - getTotalExpense()
    }
}
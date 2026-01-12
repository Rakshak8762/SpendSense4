package com.yourname.spendsense.models

/**
 * Transaction Model - Works with Firebase Firestore
 * Supports both expenses and income
 * No Room annotations needed!
 */
data class Transaction(
    val id: String = "",
    val amount: Double = 0.0,
    val description: String = "",
    val category: String = "",
    val type: TransactionType = TransactionType.EXPENSE,
    val date: Long = System.currentTimeMillis(),
    val userId: String = ""
)

/**
 * Transaction Type Enum
 */
enum class TransactionType {
    EXPENSE,
    INCOME
}

/**
 * Extension function to convert Transaction to Map for Firestore
 */
fun Transaction.toMap(): Map<String, Any> {
    return hashMapOf(
        "amount" to amount,
        "description" to description,
        "category" to category,
        "type" to type.name.lowercase(),
        "date" to date,
        "userId" to userId
    )
}

/**
 * Check if transaction is an expense
 */
fun Transaction.isExpense(): Boolean {
    return type == TransactionType.EXPENSE
}

/**
 * Check if transaction is income
 */
fun Transaction.isIncome(): Boolean {
    return type == TransactionType.INCOME
}
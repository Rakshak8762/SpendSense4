package com.yourname.spendsense.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "budgets")
data class Budget(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val category: String,
    val amount: Double,
    val spent: Double = 0.0,
    val month: String, // Format: "2024-12"
    val createdAt: Long = System.currentTimeMillis()
)
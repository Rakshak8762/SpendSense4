package com.yourname.spendsense.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.yourname.spendsense.data.local.entity.Expense
import com.yourname.spendsense.data.local.dao.ExpenseDao

@Database(
    entities = [Expense::class],  // Make sure your Entity is listed here
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)  // If you have Converters
abstract class ExpenseDatabase : RoomDatabase() {
    abstract fun expenseDao(): ExpenseDao
}
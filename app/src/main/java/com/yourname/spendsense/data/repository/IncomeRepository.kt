package com.yourname.spendsense.data.repository

import com.yourname.spendsense.data.local.dao.IncomeDao
import com.yourname.spendsense.data.model.Income
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class IncomeRepository @Inject constructor(
    private val incomeDao: IncomeDao
) {
    fun getAllIncomes(): Flow<List<Income>> = incomeDao.getAllIncomes()

    suspend fun insert(income: Income) {
        incomeDao.insert(income)
    }

    suspend fun delete(income: Income) {
        incomeDao.delete(income)
    }
}
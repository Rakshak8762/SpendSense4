package com.yourname.spendsense.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yourname.spendsense.data.model.Income
import com.yourname.spendsense.data.repository.IncomeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class IncomeViewModel @Inject constructor(
    private val repository: IncomeRepository
) : ViewModel() {

    val incomes: Flow<List<Income>> = repository.getAllIncomes()

    fun addIncome(income: Income) {
        viewModelScope.launch {
            repository.insert(income)
        }
    }

    fun deleteIncome(income: Income) {
        viewModelScope.launch {
            repository.delete(income)
        }
    }
}
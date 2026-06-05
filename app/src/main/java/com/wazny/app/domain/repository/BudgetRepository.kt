package com.wazny.app.domain.repository

import com.wazny.app.domain.model.Budget
import kotlinx.coroutines.flow.Flow

interface BudgetRepository {
    fun getBudgetsByMonth(month: Int, year: Int): Flow<List<Budget>>
    fun getBudgetByCategory(category: String, month: Int, year: Int): Flow<Budget?>
    suspend fun setBudget(budget: Budget): Long
    suspend fun deleteBudget(id: Long)
}

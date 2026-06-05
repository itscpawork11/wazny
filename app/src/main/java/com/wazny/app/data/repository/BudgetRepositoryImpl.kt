package com.wazny.app.data.repository

import com.wazny.app.data.local.dao.BudgetDao
import com.wazny.app.data.local.entity.toDomain
import com.wazny.app.data.local.entity.toEntity
import com.wazny.app.domain.model.Budget
import com.wazny.app.domain.repository.BudgetRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class BudgetRepositoryImpl @Inject constructor(
    private val budgetDao: BudgetDao
) : BudgetRepository {

    override fun getBudgetsByMonth(month: Int, year: Int): Flow<List<Budget>> =
        budgetDao.getBudgetsByMonth(month, year).map { list -> list.map { it.toDomain() } }

    override fun getBudgetByCategory(category: String, month: Int, year: Int): Flow<Budget?> =
        budgetDao.getBudgetByCategory(category, month, year).map { it?.toDomain() }

    override suspend fun setBudget(budget: Budget): Long =
        budgetDao.insertBudget(budget.toEntity())

    override suspend fun deleteBudget(id: Long) =
        budgetDao.deleteBudget(id)
}

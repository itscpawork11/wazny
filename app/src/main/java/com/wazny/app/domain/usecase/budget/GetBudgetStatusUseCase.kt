package com.wazny.app.domain.usecase.budget

import com.wazny.app.domain.repository.BudgetRepository
import com.wazny.app.domain.repository.TransactionRepository
import com.wazny.app.util.DateUtils
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

data class BudgetStatus(
    val category: String,
    val monthlyLimit: Double,
    val spent: Double,
    val remaining: Double,
    val percentage: Float
)

class GetBudgetStatusUseCase @Inject constructor(
    private val budgetRepository: BudgetRepository,
    private val transactionRepository: TransactionRepository
) {
    operator fun invoke(month: Int, year: Int): Flow<List<BudgetStatus>> {
        val (start, end) = DateUtils.monthRangeMillis(month, year)
        return budgetRepository.getBudgetsByMonth(month, year).combine(
            transactionRepository.getTransactionsByDateRange(start, end)
        ) { budgets, transactions ->
            budgets.map { budget ->
                val spent = transactions
                    .filter { it.category.name == budget.category.name && it.type.name == "EXPENSE" }
                    .sumOf { it.amount }
                BudgetStatus(
                    category = budget.category.nameAr,
                    monthlyLimit = budget.monthlyLimit,
                    spent = spent,
                    remaining = budget.monthlyLimit - spent,
                    percentage = (spent / budget.monthlyLimit).toFloat().coerceIn(0f, 1f)
                )
            }
        }
    }
}

package com.wazny.app.domain.usecase.transaction

import com.wazny.app.domain.model.Category
import com.wazny.app.domain.model.MonthlyReport
import com.wazny.app.domain.model.TransactionType
import com.wazny.app.domain.repository.TransactionRepository
import com.wazny.app.util.DateUtils
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class GetMonthlyReportUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    operator fun invoke(month: Int, year: Int): Flow<MonthlyReport?> {
        val (start, end) = DateUtils.monthRangeMillis(month, year)
        return repository.getTransactionsByDateRange(start, end).map { transactions ->
            if (transactions.isEmpty()) return@map null
            val totalIncome = transactions.filter { it.type == TransactionType.INCOME }.sumOf { it.amount }
            val totalExpenses = transactions.filter { it.type == TransactionType.EXPENSE }.sumOf { it.amount }
            val expensesByCategory = transactions
                .filter { it.type == TransactionType.EXPENSE }
                .groupBy { it.category }
                .mapValues { it.value.sumOf { t -> t.amount } }
            val dailyExpenses = transactions
                .filter { it.type == TransactionType.EXPENSE }
                .groupBy {
                    val cal = java.util.Calendar.getInstance().apply { timeInMillis = it.date }
                    cal.get(java.util.Calendar.DAY_OF_MONTH)
                }
                .mapValues { it.value.sumOf { t -> t.amount } }
            MonthlyReport(
                month = month,
                year = year,
                totalIncome = totalIncome,
                totalExpenses = totalExpenses,
                net = totalIncome - totalExpenses,
                expensesByCategory = expensesByCategory,
                dailyExpenses = dailyExpenses
            )
        }
    }
}

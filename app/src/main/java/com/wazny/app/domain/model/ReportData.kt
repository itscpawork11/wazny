package com.wazny.app.domain.model

data class MonthlyReport(
    val month: Int,
    val year: Int,
    val totalIncome: Double,
    val totalExpenses: Double,
    val net: Double,
    val expensesByCategory: Map<Category, Double>,
    val dailyExpenses: Map<Int, Double>
)

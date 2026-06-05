package com.wazny.app.domain.repository

import com.wazny.app.domain.model.Transaction
import kotlinx.coroutines.flow.Flow

interface TransactionRepository {
    fun getAllTransactions(): Flow<List<Transaction>>
    fun getTransactionsByDateRange(start: Long, end: Long): Flow<List<Transaction>>
    fun getTotalIncome(): Flow<Double>
    fun getTotalExpenses(): Flow<Double>
    fun getRecentTransactions(): Flow<List<Transaction>>
    suspend fun addTransaction(transaction: Transaction): Long
    suspend fun deleteTransaction(transaction: Transaction)
}

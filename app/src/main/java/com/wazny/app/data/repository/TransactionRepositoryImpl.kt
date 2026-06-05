package com.wazny.app.data.repository

import com.wazny.app.data.local.dao.TransactionDao
import com.wazny.app.data.local.entity.toDomain
import com.wazny.app.data.local.entity.toEntity
import com.wazny.app.domain.model.Transaction
import com.wazny.app.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TransactionRepositoryImpl @Inject constructor(
    private val transactionDao: TransactionDao
) : TransactionRepository {

    override fun getAllTransactions(): Flow<List<Transaction>> =
        transactionDao.getAllTransactions().map { list -> list.map { it.toDomain() } }

    override fun getTransactionsByDateRange(start: Long, end: Long): Flow<List<Transaction>> =
        transactionDao.getTransactionsByDateRange(start, end).map { list -> list.map { it.toDomain() } }

    override fun getTotalIncome(): Flow<Double> =
        transactionDao.getTotalIncome().map { it ?: 0.0 }

    override fun getTotalExpenses(): Flow<Double> =
        transactionDao.getTotalExpenses().map { it ?: 0.0 }

    override fun getRecentTransactions(): Flow<List<Transaction>> =
        transactionDao.getRecentTransactions().map { list -> list.map { it.toDomain() } }

    override suspend fun addTransaction(transaction: Transaction): Long =
        transactionDao.insertTransaction(transaction.toEntity())

    override suspend fun deleteTransaction(transaction: Transaction) =
        transactionDao.deleteTransaction(transaction.toEntity())
}

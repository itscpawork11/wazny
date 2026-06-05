package com.wazny.app.domain.usecase.transaction

import com.wazny.app.domain.model.Transaction
import com.wazny.app.domain.repository.TransactionRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTransactionsUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    fun getAll(): Flow<List<Transaction>> = repository.getAllTransactions()

    fun getRecent(): Flow<List<Transaction>> = repository.getRecentTransactions()

    fun getByDateRange(start: Long, end: Long): Flow<List<Transaction>> =
        repository.getTransactionsByDateRange(start, end)
}

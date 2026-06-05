package com.wazny.app.domain.usecase.transaction

import com.wazny.app.domain.model.Transaction
import com.wazny.app.domain.repository.TransactionRepository
import javax.inject.Inject

class AddTransactionUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    suspend operator fun invoke(transaction: Transaction): Long =
        repository.addTransaction(transaction)
}

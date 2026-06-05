package com.wazny.app.domain.usecase.transaction

import com.wazny.app.domain.model.Transaction
import com.wazny.app.domain.repository.TransactionRepository
import javax.inject.Inject

class DeleteTransactionUseCase @Inject constructor(
    private val repository: TransactionRepository
) {
    suspend operator fun invoke(transaction: Transaction) =
        repository.deleteTransaction(transaction)
}

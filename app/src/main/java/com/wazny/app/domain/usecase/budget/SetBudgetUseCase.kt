package com.wazny.app.domain.usecase.budget

import com.wazny.app.domain.model.Budget
import com.wazny.app.domain.repository.BudgetRepository
import javax.inject.Inject

class SetBudgetUseCase @Inject constructor(
    private val repository: BudgetRepository
) {
    suspend operator fun invoke(budget: Budget): Long = repository.setBudget(budget)
}

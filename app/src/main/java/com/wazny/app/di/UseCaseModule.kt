package com.wazny.app.di

import com.wazny.app.domain.repository.BudgetRepository
import com.wazny.app.domain.repository.CardRepository
import com.wazny.app.domain.repository.TransactionRepository
import com.wazny.app.domain.usecase.budget.GetBudgetStatusUseCase
import com.wazny.app.domain.usecase.budget.SetBudgetUseCase
import com.wazny.app.domain.usecase.card.AddCardUseCase
import com.wazny.app.domain.usecase.card.GetCardsUseCase
import com.wazny.app.domain.usecase.card.UpdateCardBalanceUseCase
import com.wazny.app.domain.usecase.transaction.AddTransactionUseCase
import com.wazny.app.domain.usecase.transaction.DeleteTransactionUseCase
import com.wazny.app.domain.usecase.transaction.GetMonthlyReportUseCase
import com.wazny.app.domain.usecase.transaction.GetTransactionsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    @Provides
    @Singleton
    fun provideAddTransactionUseCase(repo: TransactionRepository) = AddTransactionUseCase(repo)

    @Provides
    @Singleton
    fun provideGetTransactionsUseCase(repo: TransactionRepository) = GetTransactionsUseCase(repo)

    @Provides
    @Singleton
    fun provideDeleteTransactionUseCase(repo: TransactionRepository) = DeleteTransactionUseCase(repo)

    @Provides
    @Singleton
    fun provideGetMonthlyReportUseCase(repo: TransactionRepository) = GetMonthlyReportUseCase(repo)

    @Provides
    @Singleton
    fun provideAddCardUseCase(repo: CardRepository) = AddCardUseCase(repo)

    @Provides
    @Singleton
    fun provideGetCardsUseCase(repo: CardRepository) = GetCardsUseCase(repo)

    @Provides
    @Singleton
    fun provideUpdateCardBalanceUseCase(repo: CardRepository) = UpdateCardBalanceUseCase(repo)

    @Provides
    @Singleton
    fun provideSetBudgetUseCase(repo: BudgetRepository) = SetBudgetUseCase(repo)

    @Provides
    @Singleton
    fun provideGetBudgetStatusUseCase(budgetRepo: BudgetRepository, transactionRepo: TransactionRepository) =
        GetBudgetStatusUseCase(budgetRepo, transactionRepo)
}

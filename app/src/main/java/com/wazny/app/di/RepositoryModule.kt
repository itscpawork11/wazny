package com.wazny.app.di

import com.wazny.app.data.repository.BudgetRepositoryImpl
import com.wazny.app.data.repository.CardRepositoryImpl
import com.wazny.app.data.repository.TransactionRepositoryImpl
import com.wazny.app.domain.repository.BudgetRepository
import com.wazny.app.domain.repository.CardRepository
import com.wazny.app.domain.repository.TransactionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindTransactionRepository(impl: TransactionRepositoryImpl): TransactionRepository

    @Binds
    @Singleton
    abstract fun bindCardRepository(impl: CardRepositoryImpl): CardRepository

    @Binds
    @Singleton
    abstract fun bindBudgetRepository(impl: BudgetRepositoryImpl): BudgetRepository
}

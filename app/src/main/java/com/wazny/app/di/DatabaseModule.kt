package com.wazny.app.di

import android.content.Context
import androidx.room.Room
import com.wazny.app.data.local.dao.BudgetDao
import com.wazny.app.data.local.dao.CardDao
import com.wazny.app.data.local.dao.TransactionDao
import com.wazny.app.data.local.database.WaznyDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext ctx: Context): WaznyDatabase =
        Room.databaseBuilder(ctx, WaznyDatabase::class.java, "wazny_db").build()

    @Provides
    fun provideTransactionDao(db: WaznyDatabase): TransactionDao = db.transactionDao()

    @Provides
    fun provideCardDao(db: WaznyDatabase): CardDao = db.cardDao()

    @Provides
    fun provideBudgetDao(db: WaznyDatabase): BudgetDao = db.budgetDao()
}

package com.wazny.app.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.wazny.app.data.local.dao.BudgetDao
import com.wazny.app.data.local.dao.CardDao
import com.wazny.app.data.local.dao.TransactionDao
import com.wazny.app.data.local.entity.BudgetEntity
import com.wazny.app.data.local.entity.CardEntity
import com.wazny.app.data.local.entity.TransactionEntity

@Database(
    entities = [TransactionEntity::class, CardEntity::class, BudgetEntity::class],
    version = 1,
    exportSchema = false
)
abstract class WaznyDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
    abstract fun cardDao(): CardDao
    abstract fun budgetDao(): BudgetDao

    companion object {
        @Volatile
        private var INSTANCE: WaznyDatabase? = null

        fun getInstance(context: Context): WaznyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    WaznyDatabase::class.java,
                    "wazny_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}

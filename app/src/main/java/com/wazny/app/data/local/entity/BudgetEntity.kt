package com.wazny.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.wazny.app.domain.model.Budget
import com.wazny.app.domain.model.Category

@Entity(tableName = "budgets")
data class BudgetEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val category: String,
    val monthlyLimit: Double,
    val month: Int,
    val year: Int
)

fun BudgetEntity.toDomain() = Budget(
    id = id, category = Category.valueOf(category),
    monthlyLimit = monthlyLimit, month = month, year = year
)

fun Budget.toEntity() = BudgetEntity(
    id = id, category = category.name,
    monthlyLimit = monthlyLimit, month = month, year = year
)

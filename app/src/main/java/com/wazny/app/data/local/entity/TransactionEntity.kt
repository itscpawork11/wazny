package com.wazny.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.wazny.app.domain.model.Category
import com.wazny.app.domain.model.Transaction
import com.wazny.app.domain.model.TransactionType

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val amount: Double,
    val type: String,
    val category: String,
    val note: String,
    val cardId: Long?,
    val date: Long,
    val createdAt: Long
)

fun TransactionEntity.toDomain() = Transaction(
    id = id, amount = amount,
    type = TransactionType.valueOf(type),
    category = Category.valueOf(category),
    note = note, cardId = cardId, date = date, createdAt = createdAt
)

fun Transaction.toEntity() = TransactionEntity(
    id = id, amount = amount, type = type.name,
    category = category.name, note = note,
    cardId = cardId, date = date, createdAt = createdAt
)

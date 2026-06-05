package com.wazny.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.wazny.app.domain.model.Card
import com.wazny.app.domain.model.CardType

@Entity(tableName = "cards")
data class CardEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val lastFourDigits: String,
    val cardType: String,
    val balance: Double,
    val creditLimit: Double?,
    val colorHex: String,
    val createdAt: Long
)

fun CardEntity.toDomain() = Card(
    id = id, name = name, lastFourDigits = lastFourDigits,
    cardType = CardType.valueOf(cardType), balance = balance,
    creditLimit = creditLimit, colorHex = colorHex, createdAt = createdAt
)

fun Card.toEntity() = CardEntity(
    id = id, name = name, lastFourDigits = lastFourDigits,
    cardType = cardType.name, balance = balance,
    creditLimit = creditLimit, colorHex = colorHex, createdAt = createdAt
)

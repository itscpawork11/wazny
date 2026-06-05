package com.wazny.app.domain.model

data class Card(
    val id: Long = 0,
    val name: String,
    val lastFourDigits: String,
    val cardType: CardType,
    val balance: Double,
    val creditLimit: Double? = null,
    val colorHex: String,
    val createdAt: Long = System.currentTimeMillis()
)

enum class CardType { VISA, MASTERCARD, MEEZA, INSTAPAY, OTHER }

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

enum class CardType {
    VISA,
    MASTERCARD,
    MEEZA,
    INSTAPAY,
    VODAFONE_CASH,
    FAWRY,
    REDOTPAY,
    OTHER;

    val displayNameAr: String get() = when (this) {
        VISA -> "فيزا"
        MASTERCARD -> "ماستركارد"
        MEEZA -> "ميزة"
        INSTAPAY -> "إنستاباي"
        VODAFONE_CASH -> "فودافون كاش"
        FAWRY -> "فوري"
        REDOTPAY -> "ريدوت باي"
        OTHER -> "أخرى"
    }

    val brandColor: Long get() = when (this) {
        VISA -> 0xFF1A1F71
        MASTERCARD -> 0xFFEB001B
        MEEZA -> 0xFF1B5E20
        INSTAPAY -> 0xFF6C1D45
        VODAFONE_CASH -> 0xFFE60000
        FAWRY -> 0xFF2E7D32
        REDOTPAY -> 0xFF0D47A1
        OTHER -> 0xFF37474F
    }
}

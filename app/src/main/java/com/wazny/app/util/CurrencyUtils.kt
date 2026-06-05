package com.wazny.app.util

private val arabicNumeralsMap = mapOf(
    '0' to '٠', '1' to '١', '2' to '٢', '3' to '٣',
    '4' to '٤', '5' to '٥', '6' to '٦', '7' to '٧',
    '8' to '٨', '9' to '٩'
)

fun String.toArabicNumerals(): String =
    map { arabicNumeralsMap[it] ?: it }.joinToString("")

fun Int.toArabicNumerals(): String =
    this.toString().toArabicNumerals()

fun Double.toEgyptianCurrency(): String {
    val formatted = String.format("%.2f", this)
    return "$formatted ج.م"
}

fun Double.toArabicNumerals(): String =
    this.toEgyptianCurrency().toArabicNumerals()

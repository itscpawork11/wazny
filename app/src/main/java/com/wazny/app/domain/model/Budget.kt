package com.wazny.app.domain.model

data class Budget(
    val id: Long = 0,
    val category: Category,
    val monthlyLimit: Double,
    val month: Int,
    val year: Int
)

package com.wazny.app.domain.repository

import com.wazny.app.domain.model.Card
import kotlinx.coroutines.flow.Flow

interface CardRepository {
    fun getAllCards(): Flow<List<Card>>
    fun getCardById(cardId: Long): Flow<Card?>
    suspend fun addCard(card: Card): Long
    suspend fun updateCard(card: Card)
    suspend fun deleteCard(card: Card)
}

package com.wazny.app.data.repository

import com.wazny.app.data.local.dao.CardDao
import com.wazny.app.data.local.entity.toDomain
import com.wazny.app.data.local.entity.toEntity
import com.wazny.app.domain.model.Card
import com.wazny.app.domain.repository.CardRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CardRepositoryImpl @Inject constructor(
    private val cardDao: CardDao
) : CardRepository {

    override fun getAllCards(): Flow<List<Card>> =
        cardDao.getAllCards().map { list -> list.map { it.toDomain() } }

    override fun getCardById(cardId: Long): Flow<Card?> =
        cardDao.getCardById(cardId).map { it?.toDomain() }

    override suspend fun addCard(card: Card): Long =
        cardDao.insertCard(card.toEntity())

    override suspend fun updateCard(card: Card) =
        cardDao.updateCard(card.toEntity())

    override suspend fun deleteCard(card: Card) =
        cardDao.deleteCard(card.toEntity())
}

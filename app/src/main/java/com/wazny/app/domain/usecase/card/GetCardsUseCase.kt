package com.wazny.app.domain.usecase.card

import com.wazny.app.domain.model.Card
import com.wazny.app.domain.repository.CardRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCardsUseCase @Inject constructor(
    private val repository: CardRepository
) {
    operator fun invoke(): Flow<List<Card>> = repository.getAllCards()
}

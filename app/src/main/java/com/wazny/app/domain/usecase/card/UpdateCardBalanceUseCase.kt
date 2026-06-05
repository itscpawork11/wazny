package com.wazny.app.domain.usecase.card

import com.wazny.app.domain.model.Card
import com.wazny.app.domain.repository.CardRepository
import javax.inject.Inject

class UpdateCardBalanceUseCase @Inject constructor(
    private val repository: CardRepository
) {
    suspend operator fun invoke(card: Card) = repository.updateCard(card)
}

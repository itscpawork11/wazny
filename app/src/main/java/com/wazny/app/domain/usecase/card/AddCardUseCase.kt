package com.wazny.app.domain.usecase.card

import com.wazny.app.domain.model.Card
import com.wazny.app.domain.repository.CardRepository
import javax.inject.Inject

class AddCardUseCase @Inject constructor(
    private val repository: CardRepository
) {
    suspend operator fun invoke(card: Card): Long = repository.addCard(card)
}

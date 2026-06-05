package com.wazny.app.presentation.screens.cards

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wazny.app.domain.model.Card
import com.wazny.app.domain.model.CardType
import com.wazny.app.domain.usecase.card.AddCardUseCase
import com.wazny.app.domain.usecase.card.GetCardsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CardsViewModel @Inject constructor(
    private val getCards: GetCardsUseCase,
    private val addCard: AddCardUseCase
) : ViewModel() {

    val cards: StateFlow<List<Card>> = getCards()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addCard(
        name: String,
        lastFourDigits: String,
        cardType: CardType,
        balance: Double,
        creditLimit: Double?,
        colorHex: String
    ) {
        viewModelScope.launch {
            addCard(
                Card(
                    name = name,
                    lastFourDigits = lastFourDigits,
                    cardType = cardType,
                    balance = balance,
                    creditLimit = creditLimit,
                    colorHex = colorHex
                )
            )
        }
    }
}

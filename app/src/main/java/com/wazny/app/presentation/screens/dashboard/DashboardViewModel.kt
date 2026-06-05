package com.wazny.app.presentation.screens.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wazny.app.domain.model.Card
import com.wazny.app.domain.model.Transaction
import com.wazny.app.domain.repository.TransactionRepository
import com.wazny.app.domain.usecase.card.GetCardsUseCase
import com.wazny.app.domain.usecase.transaction.GetMonthlyReportUseCase
import com.wazny.app.domain.usecase.transaction.GetTransactionsUseCase
import com.wazny.app.util.DateUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val getTransactions: GetTransactionsUseCase,
    private val getMonthlyReport: GetMonthlyReportUseCase,
    private val getCards: GetCardsUseCase,
    private val transactionRepository: TransactionRepository
) : ViewModel() {

    val totalIncome: StateFlow<Double> = transactionRepository.getTotalIncome()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val totalExpenses: StateFlow<Double> = transactionRepository.getTotalExpenses()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val totalBalance: StateFlow<Double> = combine(totalIncome, totalExpenses) { income, expenses ->
        income - expenses
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0.0)

    val recentTransactions: StateFlow<List<Transaction>> = getTransactions.getRecent()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val cards: StateFlow<List<Card>> = getCards()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val currentMonthReport = getMonthlyReport(
        DateUtils.currentMonth(),
        DateUtils.currentYear()
    ).stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)
}

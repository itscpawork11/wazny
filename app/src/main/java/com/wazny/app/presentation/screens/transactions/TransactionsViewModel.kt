package com.wazny.app.presentation.screens.transactions

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wazny.app.domain.model.Category
import com.wazny.app.domain.model.Transaction
import com.wazny.app.domain.model.TransactionType
import com.wazny.app.domain.usecase.transaction.AddTransactionUseCase
import com.wazny.app.domain.usecase.transaction.DeleteTransactionUseCase
import com.wazny.app.domain.usecase.transaction.GetTransactionsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TransactionsViewModel @Inject constructor(
    private val getTransactions: GetTransactionsUseCase,
    private val addTransaction: AddTransactionUseCase,
    private val deleteTransaction: DeleteTransactionUseCase
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _selectedCategory = MutableStateFlow<Category?>(null)
    val selectedCategory: StateFlow<Category?> = _selectedCategory

    private val _typeFilter = MutableStateFlow<TransactionType?>(null)
    val typeFilter: StateFlow<TransactionType?> = _typeFilter

    val transactions: StateFlow<List<Transaction>> = combine(
        getTransactions.getAll(),
        _searchQuery,
        _selectedCategory,
        _typeFilter
    ) { all, query, catFilter, typeFilter ->
        all.filter { t ->
            val matchesSearch = query.isEmpty() || t.note.contains(query, ignoreCase = true) || t.category.nameAr.contains(query)
            val matchesCategory = catFilter == null || t.category == catFilter
            val matchesType = typeFilter == null || t.type == typeFilter
            matchesSearch && matchesCategory && matchesType
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setSearchQuery(query: String) { _searchQuery.value = query }
    fun setCategoryFilter(category: Category?) { _selectedCategory.value = category }
    fun setTypeFilter(type: TransactionType?) { _typeFilter.value = type }

    fun addTransaction(amount: Double, type: TransactionType, category: Category, note: String, cardId: Long?) {
        viewModelScope.launch {
            addTransaction(
                Transaction(
                    amount = amount,
                    type = type,
                    category = category,
                    note = note,
                    cardId = cardId
                )
            )
        }
    }

    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            deleteTransaction(transaction)
        }
    }
}

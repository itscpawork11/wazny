package com.wazny.app.presentation.screens.reports

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.wazny.app.domain.model.MonthlyReport
import com.wazny.app.domain.usecase.transaction.GetMonthlyReportUseCase
import com.wazny.app.util.DateUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ReportsViewModel @Inject constructor(
    private val getMonthlyReport: GetMonthlyReportUseCase
) : ViewModel() {

    private val _selectedMonth = MutableStateFlow(DateUtils.currentMonth())
    val selectedMonth: StateFlow<Int> = _selectedMonth

    private val _selectedYear = MutableStateFlow(DateUtils.currentYear())
    val selectedYear: StateFlow<Int> = _selectedYear

    val report: StateFlow<MonthlyReport?> = combine(
        _selectedMonth, _selectedYear
    ) { month, year -> month to year }
        .flatMapLatest { (month, year) ->
            getMonthlyReport(month, year)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun selectMonth(month: Int, year: Int) {
        _selectedMonth.value = month
        _selectedYear.value = year
    }
}

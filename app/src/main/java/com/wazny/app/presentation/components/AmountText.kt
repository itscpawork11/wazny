package com.wazny.app.presentation.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.wazny.app.presentation.theme.WaznyColors
import com.wazny.app.util.toArabicNumerals

@Composable
fun AmountText(
    amount: Double,
    isIncome: Boolean,
    modifier: Modifier = Modifier
) {
    val color = if (isIncome) WaznyColors.EmeraldIncome else WaznyColors.CoralExpense
    val prefix = if (isIncome) "+" else "-"
    Text(
        text = "$prefix${amount.toArabicNumerals()}",
        color = color,
        style = MaterialTheme.typography.titleMedium,
        fontWeight = FontWeight.Bold,
        modifier = modifier
    )
}

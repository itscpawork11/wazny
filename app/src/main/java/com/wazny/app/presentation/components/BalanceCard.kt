package com.wazny.app.presentation.components

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Canvas
import com.wazny.app.presentation.theme.WaznyColors
import com.wazny.app.util.toArabicNumerals

@Composable
fun BalanceCard(
    totalBalance: Double,
    totalIncome: Double,
    totalExpenses: Double,
    modifier: Modifier = Modifier
) {
    val isDark = isSystemInDarkTheme()
    val gradientColors = if (isDark)
        listOf(Color(0xFF1A2235), Color(0xFF0D1526), Color(0xFF1E1040))
    else
        listOf(Color(0xFF1E3A5F), Color(0xFF0F2847), Color(0xFF1A1040))

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(gradientColors))
            .padding(24.dp)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawCircle(
                color = Color(0x1AD4A843),
                radius = 120.dp.toPx(),
                center = Offset(size.width * 0.85f, size.height * 0.2f)
            )
            drawCircle(
                color = Color(0x0A3B82F6),
                radius = 80.dp.toPx(),
                center = Offset(size.width * 0.1f, size.height * 0.9f)
            )
        }

        Column(verticalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxSize()) {
            Text(
                text = "رصيدك الكلي",
                style = MaterialTheme.typography.labelLarge,
                color = Color(0xFFD4A843).copy(alpha = 0.8f)
            )
            Column {
                Text(
                    text = totalBalance.toArabicNumerals(),
                    style = MaterialTheme.typography.displayLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Spacer(Modifier.height(16.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(24.dp)) {
                    MiniStat(label = "دخل", amount = totalIncome, color = WaznyColors.EmeraldIncome)
                    MiniStat(label = "مصاريف", amount = totalExpenses, color = WaznyColors.CoralExpense)
                }
            }
        }
    }
}

@Composable
private fun MiniStat(label: String, amount: Double, color: Color) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Box(modifier = Modifier.size(8.dp).clip(CircleShape).background(color))
        Column {
            Text(text = label, style = MaterialTheme.typography.labelLarge, color = Color.White.copy(alpha = 0.6f))
            Text(text = amount.toArabicNumerals(), style = MaterialTheme.typography.titleMedium, color = color)
        }
    }
}

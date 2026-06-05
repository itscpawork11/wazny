package com.wazny.app.util

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.LocalHospital
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.wazny.app.domain.model.Category
import com.wazny.app.presentation.theme.WaznyColors

fun Category.toColor(): Color = when (this) {
    Category.FOOD -> WaznyColors.CategoryFood
    Category.TRANSPORT -> WaznyColors.CategoryTransport
    Category.SHOPPING -> WaznyColors.CategoryShopping
    Category.HEALTH -> WaznyColors.CategoryHealth
    Category.BILLS -> WaznyColors.CategoryBills
    Category.ENTERTAINMENT -> WaznyColors.CategoryEntertainment
    Category.EDUCATION -> WaznyColors.CategoryEducation
    Category.SAVINGS -> WaznyColors.CategorySavings
    Category.OTHER -> WaznyColors.CategoryOther
}

fun Category.toIcon(): ImageVector = when (this) {
    Category.FOOD -> Icons.Default.Restaurant
    Category.TRANSPORT -> Icons.Default.DirectionsCar
    Category.SHOPPING -> Icons.Default.ShoppingBag
    Category.HEALTH -> Icons.Default.LocalHospital
    Category.BILLS -> Icons.Default.ReceiptLong
    Category.ENTERTAINMENT -> Icons.Default.SportsEsports
    Category.EDUCATION -> Icons.Default.School
    Category.SAVINGS -> Icons.Default.Savings
    Category.OTHER -> Icons.Default.MoreHoriz
}

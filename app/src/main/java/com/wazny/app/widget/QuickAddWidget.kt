package com.wazny.app.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.glance.Button
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.action.Action
import androidx.glance.action.actionStartActivity
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.layout.weight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.text.FontWeight
import androidx.glance.unit.ColorProvider
import com.wazny.app.data.local.database.WaznyDatabase
import com.wazny.app.util.DateUtils
import com.wazny.app.util.toArabicNumerals

private fun dp(value: Int) = androidx.glance.unit.Dp(value.toFloat())
private fun sp(value: Int) = androidx.glance.unit.Sp(value.toFloat())

class QuickAddWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val db = WaznyDatabase.getInstance(context)
        val todayStart = DateUtils.todayStartMillis()
        val todayExpenses = db.transactionDao().getTodayExpensesSync(todayStart)

        provideContent {
            WaznyWidgetContent(
                todayTotal = todayExpenses,
                onAddClick = actionStartActivity<QuickAddActivity>()
            )
        }
    }
}

class QuickAddWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = QuickAddWidget()
}

@Composable
fun WaznyWidgetContent(todayTotal: Double, onAddClick: Action) {
    Box(
        modifier = GlanceModifier
            .fillMaxSize()
            .background(ColorProvider(android.graphics.Color.parseColor("#1A2235")))
            .cornerRadius(dp(16))
            .padding(dp(12))
    ) {
        Column(modifier = GlanceModifier.fillMaxSize()) {
            Text(
                text = "مصاريف النهارده",
                style = TextStyle(
                    fontSize = sp(11),
                    color = ColorProvider(android.graphics.Color.parseColor("#94A3B8"))
                )
            )
            Spacer(GlanceModifier.height(dp(4)))
            Text(
                text = todayTotal.toArabicNumerals(),
                style = TextStyle(
                    fontSize = sp(20),
                    fontWeight = FontWeight.Bold,
                    color = ColorProvider(android.graphics.Color.WHITE)
                )
            )
            Spacer(GlanceModifier.weight(1f))
            Button(
                text = "+ إضافة",
                onClick = onAddClick,
                modifier = GlanceModifier.fillMaxWidth()
            )
        }
    }
}

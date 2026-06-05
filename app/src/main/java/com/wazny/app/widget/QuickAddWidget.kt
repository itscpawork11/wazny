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
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.text.FontWeight
import androidx.glance.unit.ColorProvider
import androidx.glance.unit.dp
import androidx.glance.unit.sp
import androidx.glance.unit.GlanceDimension
import com.wazny.app.data.local.database.WaznyDatabase
import com.wazny.app.util.DateUtils
import com.wazny.app.util.toArabicNumerals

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
            .cornerRadius(16.dp)
            .padding(12.dp)
    ) {
        Column(modifier = GlanceModifier.fillMaxSize()) {
            Text(
                text = "مصاريف النهارده",
                style = TextStyle(
                    fontSize = 11.sp,
                    color = ColorProvider(android.graphics.Color.parseColor("#94A3B8"))
                )
            )
            Spacer(GlanceModifier.height(4.dp))
            Text(
                text = todayTotal.toArabicNumerals(),
                style = TextStyle(
                    fontSize = 20.sp,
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

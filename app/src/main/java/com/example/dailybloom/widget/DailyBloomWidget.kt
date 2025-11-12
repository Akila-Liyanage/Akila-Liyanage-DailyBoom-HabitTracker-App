package com.example.dailybloom.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.os.Build
import android.widget.RemoteViews
import com.example.dailybloom.MainActivity
import com.example.dailybloom.R
import com.example.dailybloom.utils.DataManager
import java.text.SimpleDateFormat
import java.util.*

/**
 * Implementation of App Widget functionality for DailyBloom.
 * This widget displays daily progress for hydration, habits, and mood.
 */
class DailyBloomWidget : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        // Update each widget instance
        for (appWidgetId in appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId)
        }
    }

    override fun onEnabled(context: Context) {
        // Enter relevant functionality for when the first widget is created
    }

    override fun onDisabled(context: Context) {
        // Enter relevant functionality for when the last widget is disabled
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        
        when (intent.action) {
            ACTION_WIDGET_WATER_CLICK -> {
                // Add water intake
                val dataManager = DataManager(context)
                val current = dataManager.getWaterIntake()
                dataManager.saveWaterIntake(current + 1)
                
                // Update all widgets
                val appWidgetManager = AppWidgetManager.getInstance(context)
                val thisWidget = ComponentName(context, DailyBloomWidget::class.java)
                val allWidgetIds = appWidgetManager.getAppWidgetIds(thisWidget)
                onUpdate(context, appWidgetManager, allWidgetIds)
            }
            ACTION_HABIT_CLICK -> {
                // Increment habit progress
                val habitId = intent.getStringExtra("habit_id")
                if (habitId != null) {
                    val dataManager = DataManager(context)
                    val habits = dataManager.loadHabits().toMutableList()
                    val habitIndex = habits.indexOfFirst { it.id == habitId }
                    
                    if (habitIndex >= 0) {
                        val habit = habits[habitIndex]
                        if (habit.progress < habit.target) {
                            habits[habitIndex] = habit.copy(progress = habit.progress + 1)
                            dataManager.saveHabits(habits)
                        }
                    }
                    
                    // Update all widgets
                    val appWidgetManager = AppWidgetManager.getInstance(context)
                    val thisWidget = ComponentName(context, DailyBloomWidget::class.java)
                    val allWidgetIds = appWidgetManager.getAppWidgetIds(thisWidget)
                    onUpdate(context, appWidgetManager, allWidgetIds)
                    
                    // Notify ListView to refresh
                    for (widgetId in allWidgetIds) {
                        appWidgetManager.notifyAppWidgetViewDataChanged(widgetId, R.id.widget_habits_list)
                    }
                }
            }
        }
    }

    companion object {
        private const val ACTION_WIDGET_WATER_CLICK = "com.example.dailybloom.widget.WATER_CLICK"
        private const val ACTION_HABIT_CLICK = "com.example.dailybloom.widget.HABIT_CLICK"

        internal fun updateAppWidget(
            context: Context,
            appWidgetManager: AppWidgetManager,
            appWidgetId: Int
        ) {
            val dataManager = DataManager(context)
            
            // Get data
            val userName = dataManager.getUserName()
            val waterIntake = dataManager.getWaterIntake()
            val waterTarget = dataManager.getWaterTarget()
            val habitProgress = dataManager.getHabitProgress()
            val lastMood = dataManager.getLastMood()
            val streak = dataManager.getStreakDays()
            
            // Calculate water progress
            val waterProgress = if (waterTarget > 0) (waterIntake * 100) / waterTarget else 0
            
            // Get current date
            val dateFormat = SimpleDateFormat("EEEE, MMM dd", Locale.getDefault())
            val currentDate = dateFormat.format(Date())
            
            // Get greeting
            val calendar = Calendar.getInstance()
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val greeting = when (hour) {
                in 5..11 -> "Good morning"
                in 12..17 -> "Good afternoon"
                else -> "Good evening"
            }
            
            // Extract mood emoji
            val moodEmoji = when {
                lastMood.contains("😊") -> "😊"
                lastMood.contains("😐") -> "😐"
                lastMood.contains("😢") -> "😢"
                lastMood.contains("😠") -> "😠"
                lastMood.contains("😄") -> "😄"
                else -> "✨"
            }
            
            // Construct the RemoteViews object
            val views = RemoteViews(context.packageName, R.layout.widget_daily_bloom)
            
            // Set data
            views.setTextViewText(R.id.widget_greeting, "$greeting, $userName!")
            views.setTextViewText(R.id.widget_date, currentDate)
            views.setTextViewText(R.id.widget_streak, "🔥 $streak day streak")
            views.setTextViewText(R.id.widget_water_text, "$waterIntake/$waterTarget glasses")
            views.setProgressBar(R.id.widget_water_progress, 100, waterProgress, false)
            views.setTextViewText(R.id.widget_habit_text, "$habitProgress%")
            views.setProgressBar(R.id.widget_habit_progress, 100, habitProgress, false)
            views.setTextViewText(R.id.widget_mood_emoji, moodEmoji)
            
            // Set up click intent to open app
            val mainIntent = Intent(context, MainActivity::class.java)
            val mainPendingIntent = PendingIntent.getActivity(
                context,
                0,
                mainIntent,
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                } else {
                    PendingIntent.FLAG_UPDATE_CURRENT
                }
            )
            views.setOnClickPendingIntent(R.id.widget_container, mainPendingIntent)
            
            // Set up water click intent
            val waterIntent = Intent(context, DailyBloomWidget::class.java).apply {
                action = ACTION_WIDGET_WATER_CLICK
            }
            val waterPendingIntent = PendingIntent.getBroadcast(
                context,
                0,
                waterIntent,
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                } else {
                    PendingIntent.FLAG_UPDATE_CURRENT
                }
            )
            views.setOnClickPendingIntent(R.id.widget_water_button, waterPendingIntent)
            
            // Set up habits ListView with RemoteViewsService
            val habitsIntent = Intent(context, HabitsWidgetService::class.java).apply {
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.ICE_CREAM_SANDWICH) {
                views.setRemoteAdapter(R.id.widget_habits_list, habitsIntent)
            } else {
                @Suppress("DEPRECATION")
                views.setRemoteAdapter(appWidgetId, R.id.widget_habits_list, habitsIntent)
            }
            
            // Set up click intent template for habit items
            val habitClickIntent = Intent(context, DailyBloomWidget::class.java).apply {
                action = ACTION_HABIT_CLICK
            }
            val habitClickPendingIntent = PendingIntent.getBroadcast(
                context,
                0,
                habitClickIntent,
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
                } else {
                    PendingIntent.FLAG_UPDATE_CURRENT
                }
            )
            views.setPendingIntentTemplate(R.id.widget_habits_list, habitClickPendingIntent)
            
            // Set empty view for habits list
            views.setEmptyView(R.id.widget_habits_list, R.id.widget_habits_empty)
            
            // Instruct the widget manager to update the widget
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }
}

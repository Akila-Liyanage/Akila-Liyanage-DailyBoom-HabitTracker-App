package com.example.dailybloom.widget

import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import android.widget.RemoteViewsService
import com.example.dailybloom.R
import com.example.dailybloom.models.Habit
import com.example.dailybloom.utils.DataManager

class HabitsWidgetService : RemoteViewsService() {
    override fun onGetViewFactory(intent: Intent): RemoteViewsFactory {
        return HabitsRemoteViewsFactory(this.applicationContext)
    }
}

class HabitsRemoteViewsFactory(private val context: Context) : RemoteViewsService.RemoteViewsFactory {
    
    private var habits = listOf<Habit>()
    private val dataManager = DataManager(context)

    override fun onCreate() {
        // Initialize
    }

    override fun onDataSetChanged() {
        // Reload habits data
        habits = dataManager.loadHabits().take(4) // Limit to 4 habits for widget
    }

    override fun onDestroy() {
        habits = emptyList()
    }

    override fun getCount(): Int = habits.size

    override fun getViewAt(position: Int): RemoteViews {
        if (position >= habits.size) {
            return RemoteViews(context.packageName, R.layout.widget_habit_item)
        }

        val habit = habits[position]
        val views = RemoteViews(context.packageName, R.layout.widget_habit_item)

        // Set habit data
        views.setTextViewText(R.id.widget_habit_name, habit.name)
        views.setTextViewText(R.id.widget_habit_progress_text, "${habit.progress}/${habit.target}")
        
        // Calculate and set progress
        val progressPercentage = if (habit.target > 0) {
            (habit.progress * 100) / habit.target
        } else {
            0
        }
        views.setProgressBar(R.id.widget_habit_progress_bar, 100, progressPercentage, false)

        // Set completion status
        if (habit.isCompleted) {
            views.setTextViewText(R.id.widget_habit_status, "✓")
            views.setInt(R.id.widget_habit_status, "setBackgroundResource", R.drawable.widget_habit_complete_bg)
        } else {
            views.setTextViewText(R.id.widget_habit_status, "")
            views.setInt(R.id.widget_habit_status, "setBackgroundResource", R.drawable.widget_habit_pending_bg)
        }

        // Set up click intent for incrementing habit
        val fillInIntent = Intent().apply {
            putExtra("habit_id", habit.id)
            putExtra("habit_position", position)
        }
        views.setOnClickFillInIntent(R.id.widget_habit_item_container, fillInIntent)

        return views
    }

    override fun getLoadingView(): RemoteViews? = null

    override fun getViewTypeCount(): Int = 1

    override fun getItemId(position: Int): Long = position.toLong()

    override fun hasStableIds(): Boolean = true
}

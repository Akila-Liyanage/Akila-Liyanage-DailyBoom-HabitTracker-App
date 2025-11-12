package com.example.dailybloom.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.dailybloom.utils.NotificationHelper

class HydrationReminderReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        NotificationHelper.showHydrationReminder(context)
    }
}
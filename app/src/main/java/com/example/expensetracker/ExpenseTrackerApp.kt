package com.example.expensetracker

import android.app.Application
import androidx.work.*
import com.example.expensetracker.worker.DailyReminderWorker
import com.google.firebase.firestore.FirebaseFirestore
import java.util.concurrent.TimeUnit

class ExpenseTrackerApp : Application() {
    override fun onCreate() {
        super.onCreate()
        FirebaseFirestore.getInstance().firestoreSettings = com.google.firebase.firestore.FirebaseFirestoreSettings.Builder().setPersistenceEnabled(true).build()
        WorkManager.getInstance(this).enqueueUniquePeriodicWork("daily-expense-reminder", ExistingPeriodicWorkPolicy.UPDATE, PeriodicWorkRequestBuilder<DailyReminderWorker>(1, TimeUnit.DAYS).build())
    }
}

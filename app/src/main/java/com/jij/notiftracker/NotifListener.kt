package com.jij.notiftracker

import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification

class NotifListener : NotificationListenerService() {
    override fun onNotificationPosted(sbn: StatusBarNotification) {
        val title = sbn.notification.extras.getString("android.title") ?: ""
        val text = sbn.notification.extras.getCharSequence("android.text")?.toString() ?: ""
        val pkg = sbn.packageName
        val category = categorize(pkg)

        // Opslaan in DB via singleton
        AppDatabase.get(this).dao().insert(
            NotifEntity(
                app = pkg,
                title = title,
                text = text,
                category = category,
                time = System.currentTimeMillis()
            )
        )
    }

    private fun categorize(pkg: String): String {
        return when {
            pkg.contains("whatsapp") || pkg.contains("instagram") || pkg.contains("snapchat") || pkg.contains("telegram") -> "Sociaal"
            pkg.contains("bank") || pkg.contains("ing") || pkg.contains("bunq") || pkg.contains("tikkie") || pkg.contains("rabobank") -> "Geld"
            pkg.contains("android") || pkg.contains("system") || pkg.contains("samsung") -> "Systeem"
            else -> "Overig"
        }
    }
}

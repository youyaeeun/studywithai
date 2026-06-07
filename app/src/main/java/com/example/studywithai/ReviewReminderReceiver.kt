package com.example.studywithai

import android.Manifest
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat

class ReviewReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (
            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) !=
                PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        val noteTitle = intent.getStringExtra(EXTRA_NOTE_TITLE).orEmpty().ifBlank { "저장한 노트" }
        val noteSubject = intent.getStringExtra(EXTRA_NOTE_SUBJECT).orEmpty()
        val notificationId = intent.getIntExtra(EXTRA_NOTIFICATION_ID, noteTitle.hashCode())
        val openAppIntent = PendingIntent.getActivity(
            context,
            notificationId,
            Intent(context, MainActivity::class.java),
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val body = if (noteSubject.isBlank()) {
            "'$noteTitle' 노트를 다시 복습할 시간입니다."
        } else {
            "'$noteTitle' ($noteSubject) 노트를 다시 복습할 시간입니다."
        }

        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle("복습할 시간이에요")
            .setContentText(body)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setContentIntent(openAppIntent)
            .setAutoCancel(true)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()

        NotificationManagerCompat.from(context).notify(notificationId, notification)
    }

    companion object {
        const val EXTRA_NOTE_TITLE = "extra_note_title"
        const val EXTRA_NOTE_SUBJECT = "extra_note_subject"
        const val EXTRA_NOTIFICATION_ID = "extra_notification_id"
        private const val CHANNEL_ID = "review_reminders"
    }
}

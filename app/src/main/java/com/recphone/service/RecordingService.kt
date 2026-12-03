package com.recphone.service

import android.app.Notification
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.core.app.NotificationCompat
import com.recphone.MainActivity
import com.recphone.RecApp
import com.recphone.sms.SmsSender
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.flow.first

/**
 * سرویس پیش‌زمینه ضبط. طبق قانون خود اندروید، تا وقتی دوربین/میکروفون
 * در پس‌زمینه کار می‌کنند باید یک اعلان نمایش داده شود؛ این‌جا آن اعلان
 * در پایین‌ترین سطح ممکن (بی‌صدا، بدون لرزش) ساخته می‌شود.
 * موقع شروع، اگر کاربر در تنظیمات فعال کرده باشد، پیامک شروع ضبط هم ارسال می‌شود.
 */
class RecordingService : Service() {

    private val scope = CoroutineScope(Dispatchers.IO)

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val notification = buildNotification()
        startForeground(NOTIFICATION_ID, notification)
        sendStartSmsIfEnabled()
        return START_STICKY
    }

    private fun buildNotification(): Notification {
        val openAppIntent = PendingIntent.getActivity(
            this, 0,
            Intent(this, MainActivity::class.java),
            PendingIntent.FLAG_IMMUTABLE
        )
        return NotificationCompat.Builder(this, RecApp.RECORDING_CHANNEL_ID)
            .setSmallIcon(android.R.drawable.presence_video_online)
            .setContentTitle("در حال ضبط")
            .setPriority(NotificationCompat.PRIORITY_MIN)
            .setSilent(true)
            .setOngoing(true)
            .setContentIntent(openAppIntent)
            .build()
    }

    private fun sendStartSmsIfEnabled() {
        val app = application as RecApp
        scope.launch {
            val settings = com.recphone.data.SettingsRepository(this@RecordingService)
            val enabled = settings.smsOnStartEnabled.first()
            if (enabled) {
                val number = settings.smsNumber.first()
                val text = settings.smsText.first()
                SmsSender.sendRecordingStartedSms(this@RecordingService, number, text)
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        val manager = getSystemService(NotificationManager::class.java)
        manager.cancel(NOTIFICATION_ID)
    }

    override fun onBind(intent: Intent?): IBinder? = null

    companion object {
        const val NOTIFICATION_ID = 1001
    }
}

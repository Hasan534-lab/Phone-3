package com.recphone

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import com.recphone.data.AppDatabase

/**
 * کلاس اصلی برنامه. دیتابیس داخلی اینجا یک‌بار ساخته می‌شود
 * تا همه صفحات از همان یک نسخه استفاده کنند.
 */
class RecApp : Application() {

    lateinit var database: AppDatabase
        private set

    override fun onCreate() {
        super.onCreate()
        database = AppDatabase.build(this)
        createNotificationChannel()
    }

    /**
     * کانال اعلان ضبط. طبق قوانین اندروید، این اعلان کامل حذف نمی‌شود
     * چون سرویس از دوربین/میکروفون در پس‌زمینه استفاده می‌کند،
     * اما این‌جا آن را در پایین‌ترین سطح اهمیت (بی‌صدا و بدون لرزش) قرار می‌دهیم.
     */
    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                RECORDING_CHANNEL_ID,
                "ضبط ویدئو",
                NotificationManager.IMPORTANCE_MIN
            ).apply {
                description = "اعلان لازم سیستم هنگام ضبط در پس‌زمینه"
                setSound(null, null)
                enableVibration(false)
            }
            val manager = getSystemService(NotificationManager::class.java)
            manager.createNotificationChannel(channel)
        }
    }

    companion object {
        const val RECORDING_CHANNEL_ID = "recording_channel"
    }
}

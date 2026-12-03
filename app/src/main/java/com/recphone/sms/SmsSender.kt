package com.recphone.sms

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.telephony.SmsManager
import androidx.core.content.ContextCompat

/**
 * ارسال پیامک شروع ضبط.
 * طبق خواسته کاربر: فقط وقتی مجوز SEND_SMS داده شده و شماره خالی نباشد،
 * به صورت خودکار یک پیامک کوتاه موقع شروع ضبط ارسال می‌شود. هیچ ارسال پنهانی انجام نمی‌شود؛
 * قبل از فعال شدن این گزینه در تنظیمات امنیتی، مجوز به صورت صریح از کاربر گرفته می‌شود.
 */
object SmsSender {

    fun hasPermission(context: Context): Boolean =
        ContextCompat.checkSelfPermission(context, Manifest.permission.SEND_SMS) ==
            PackageManager.PERMISSION_GRANTED

    fun sendRecordingStartedSms(context: Context, number: String, text: String): Boolean {
        if (number.isBlank() || !hasPermission(context)) return false
        return try {
            val smsManager = context.getSystemService(SmsManager::class.java)
            val parts = smsManager.divideMessage(text)
            smsManager.sendMultipartTextMessage(number, null, parts, null, null)
            true
        } catch (e: Exception) {
            false
        }
    }
}

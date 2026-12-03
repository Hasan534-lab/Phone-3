package com.recphone.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "rec_phone_settings")

/**
 * همه تنظیمات برنامه این‌جا به صورت دائمی ذخیره می‌شوند
 * (با بستن برنامه از بین نمی‌روند).
 */
class SettingsRepository(private val context: Context) {

    private object Keys {
        val VOLUME_SHORTCUT_ENABLED = booleanPreferencesKey("volume_shortcut_enabled")
        val VOLUME_PRESS_COUNT = intPreferencesKey("volume_press_count")
        val START_DELAY_SECONDS = intPreferencesKey("start_delay_seconds")

        val THEME_STYLE = stringPreferencesKey("theme_style")
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val LANGUAGE = stringPreferencesKey("language")

        val CAMERA_FACING = stringPreferencesKey("camera_facing")
        val VIDEO_QUALITY = stringPreferencesKey("video_quality")
        val FPS = intPreferencesKey("fps")
        val AUDIO_ENABLED = booleanPreferencesKey("audio_enabled")
        val MAX_DURATION_MIN = intPreferencesKey("max_duration_min")

        val SMS_ON_START_ENABLED = booleanPreferencesKey("sms_on_start_enabled")
        val SMS_NUMBER = stringPreferencesKey("sms_number")
        val SMS_TEXT = stringPreferencesKey("sms_text")

        val SAVE_TO_PUBLIC_GALLERY = booleanPreferencesKey("save_to_public_gallery")
        val GALLERY_LOCK_ENABLED = booleanPreferencesKey("gallery_lock_enabled")
        val APP_LOCK_ENABLED = booleanPreferencesKey("app_lock_enabled")
        val BIOMETRIC_LOCK_ENABLED = booleanPreferencesKey("biometric_lock_enabled")

        val DEFAULT_PROFILE_ID = intPreferencesKey("default_profile_id")
    }

    val volumeShortcutEnabled: Flow<Boolean> =
        context.dataStore.data.map { it[Keys.VOLUME_SHORTCUT_ENABLED] ?: false }
    val volumePressCount: Flow<Int> =
        context.dataStore.data.map { it[Keys.VOLUME_PRESS_COUNT] ?: 2 }
    val startDelaySeconds: Flow<Int> =
        context.dataStore.data.map { it[Keys.START_DELAY_SECONDS] ?: 5 }

    val themeStyle: Flow<String> =
        context.dataStore.data.map { it[Keys.THEME_STYLE] ?: "GENERIC" }
    val darkMode: Flow<Boolean> =
        context.dataStore.data.map { it[Keys.DARK_MODE] ?: true }
    val language: Flow<String> =
        context.dataStore.data.map { it[Keys.LANGUAGE] ?: "fa" }

    val cameraFacing: Flow<String> =
        context.dataStore.data.map { it[Keys.CAMERA_FACING] ?: "BACK" }
    val videoQuality: Flow<String> =
        context.dataStore.data.map { it[Keys.VIDEO_QUALITY] ?: "HD_1080P" }
    val fps: Flow<Int> =
        context.dataStore.data.map { it[Keys.FPS] ?: 30 }
    val audioEnabled: Flow<Boolean> =
        context.dataStore.data.map { it[Keys.AUDIO_ENABLED] ?: true }
    val maxDurationMin: Flow<Int> =
        context.dataStore.data.map { it[Keys.MAX_DURATION_MIN] ?: 30 }

    val smsOnStartEnabled: Flow<Boolean> =
        context.dataStore.data.map { it[Keys.SMS_ON_START_ENABLED] ?: false }
    val smsNumber: Flow<String> =
        context.dataStore.data.map { it[Keys.SMS_NUMBER] ?: "" }
    val smsText: Flow<String> =
        context.dataStore.data.map { it[Keys.SMS_TEXT] ?: "فیلمبرداری شروع شد" }

    val saveToPublicGallery: Flow<Boolean> =
        context.dataStore.data.map { it[Keys.SAVE_TO_PUBLIC_GALLERY] ?: true }
    val galleryLockEnabled: Flow<Boolean> =
        context.dataStore.data.map { it[Keys.GALLERY_LOCK_ENABLED] ?: false }
    val appLockEnabled: Flow<Boolean> =
        context.dataStore.data.map { it[Keys.APP_LOCK_ENABLED] ?: false }
    val biometricLockEnabled: Flow<Boolean> =
        context.dataStore.data.map { it[Keys.BIOMETRIC_LOCK_ENABLED] ?: false }

    val defaultProfileId: Flow<Int> =
        context.dataStore.data.map { it[Keys.DEFAULT_PROFILE_ID] ?: -1 }

    suspend fun setVolumeShortcutEnabled(v: Boolean) = set(Keys.VOLUME_SHORTCUT_ENABLED, v)
    suspend fun setVolumePressCount(v: Int) = set(Keys.VOLUME_PRESS_COUNT, v)
    suspend fun setStartDelaySeconds(v: Int) = set(Keys.START_DELAY_SECONDS, v)

    suspend fun setThemeStyle(v: String) = set(Keys.THEME_STYLE, v)
    suspend fun setDarkMode(v: Boolean) = set(Keys.DARK_MODE, v)
    suspend fun setLanguage(v: String) = set(Keys.LANGUAGE, v)

    suspend fun setCameraFacing(v: String) = set(Keys.CAMERA_FACING, v)
    suspend fun setVideoQuality(v: String) = set(Keys.VIDEO_QUALITY, v)
    suspend fun setFps(v: Int) = set(Keys.FPS, v)
    suspend fun setAudioEnabled(v: Boolean) = set(Keys.AUDIO_ENABLED, v)
    suspend fun setMaxDurationMin(v: Int) = set(Keys.MAX_DURATION_MIN, v)

    suspend fun setSmsOnStartEnabled(v: Boolean) = set(Keys.SMS_ON_START_ENABLED, v)
    suspend fun setSmsNumber(v: String) = set(Keys.SMS_NUMBER, v)
    suspend fun setSmsText(v: String) = set(Keys.SMS_TEXT, v)

    suspend fun setSaveToPublicGallery(v: Boolean) = set(Keys.SAVE_TO_PUBLIC_GALLERY, v)
    suspend fun setGalleryLockEnabled(v: Boolean) = set(Keys.GALLERY_LOCK_ENABLED, v)
    suspend fun setAppLockEnabled(v: Boolean) = set(Keys.APP_LOCK_ENABLED, v)
    suspend fun setBiometricLockEnabled(v: Boolean) = set(Keys.BIOMETRIC_LOCK_ENABLED, v)

    suspend fun setDefaultProfileId(v: Int) = set(Keys.DEFAULT_PROFILE_ID, v)

    private suspend fun <T> set(key: androidx.datastore.preferences.core.Preferences.Key<T>, value: T) {
        context.dataStore.edit { it[key] = value }
    }
}

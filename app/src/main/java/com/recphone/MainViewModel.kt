package com.recphone

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.recphone.data.Profile
import com.recphone.data.SettingsRepository
import com.recphone.data.VideoItem
import com.recphone.theme.ThemeStyle
import com.recphone.util.PermissionUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import android.Manifest

data class UiState(
    val cameraGranted: Boolean = false,
    val micGranted: Boolean = false,
    val smsGranted: Boolean = false,

    val volumeShortcutEnabled: Boolean = false,
    val volumePressCount: Int = 2,
    val startDelaySeconds: Int = 5,

    val themeStyle: ThemeStyle = ThemeStyle.GENERIC,
    val darkMode: Boolean = true,

    val cameraFacing: String = "BACK",
    val videoQuality: String = "HD_1080P",
    val fps: Int = 30,
    val audioEnabled: Boolean = true,
    val maxDurationMin: Int = 30,
    val device4kSupported: Boolean = false,

    val smsOnStartEnabled: Boolean = false,
    val smsNumber: String = "",
    val smsText: String = "فیلمبرداری شروع شد",

    val saveToPublicGallery: Boolean = true,
    val galleryLockEnabled: Boolean = false,
    val appLockEnabled: Boolean = false,
    val biometricLockEnabled: Boolean = false,

    val profiles: List<Profile> = emptyList(),
    val videos: List<VideoItem> = emptyList(),
    val activeProfileNumber: String = "",
    val elapsedLabel: String = "00:00"
)

/**
 * ViewModel اصلی: همه تنظیمات از DataStore و اطلاعات از Room خوانده و
 * در یک وضعیت واحد (UiState) در اختیار صفحات قرار می‌گیرد.
 */
class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val settings = SettingsRepository(application)
    private val db = (application as RecApp).database

    private val _uiState = MutableStateFlow(UiState())
    val uiState: StateFlow<UiState> = _uiState

    init {
        refreshPermissions()
        viewModelScope.launch {
            db.profileDao().observeAll().collect { list ->
                _uiState.value = _uiState.value.copy(profiles = list)
            }
        }
        viewModelScope.launch {
            db.videoDao().observeAll().collect { list ->
                _uiState.value = _uiState.value.copy(videos = list)
            }
        }
        viewModelScope.launch {
            settings.volumeShortcutEnabled.collect { v -> update { it.copy(volumeShortcutEnabled = v) } }
        }
        viewModelScope.launch {
            settings.startDelaySeconds.collect { v -> update { it.copy(startDelaySeconds = v) } }
        }
        viewModelScope.launch {
            settings.smsOnStartEnabled.collect { v -> update { it.copy(smsOnStartEnabled = v) } }
        }
        viewModelScope.launch {
            settings.smsNumber.collect { v -> update { it.copy(smsNumber = v) } }
        }
        viewModelScope.launch {
            settings.smsText.collect { v -> update { it.copy(smsText = v) } }
        }
        viewModelScope.launch {
            settings.cameraFacing.collect { v -> update { it.copy(cameraFacing = v) } }
        }
        viewModelScope.launch {
            settings.videoQuality.collect { v -> update { it.copy(videoQuality = v) } }
        }
        viewModelScope.launch {
            settings.fps.collect { v -> update { it.copy(fps = v) } }
        }
        viewModelScope.launch {
            settings.audioEnabled.collect { v -> update { it.copy(audioEnabled = v) } }
        }
        viewModelScope.launch {
            settings.maxDurationMin.collect { v -> update { it.copy(maxDurationMin = v) } }
        }
        viewModelScope.launch {
            settings.saveToPublicGallery.collect { v -> update { it.copy(saveToPublicGallery = v) } }
        }
        viewModelScope.launch {
            settings.galleryLockEnabled.collect { v -> update { it.copy(galleryLockEnabled = v) } }
        }
        viewModelScope.launch {
            settings.appLockEnabled.collect { v -> update { it.copy(appLockEnabled = v) } }
        }
        viewModelScope.launch {
            settings.biometricLockEnabled.collect { v -> update { it.copy(biometricLockEnabled = v) } }
        }
    }

    private fun update(fn: (UiState) -> UiState) {
        _uiState.value = fn(_uiState.value)
    }

    fun refreshPermissions() {
        val app = getApplication<Application>()
        update {
            it.copy(
                cameraGranted = PermissionUtils.isGranted(app, Manifest.permission.CAMERA),
                micGranted = PermissionUtils.isGranted(app, Manifest.permission.RECORD_AUDIO),
                smsGranted = PermissionUtils.isGranted(app, Manifest.permission.SEND_SMS)
            )
        }
    }

    fun setVolumeShortcutEnabled(v: Boolean) = viewModelScope.launch { settings.setVolumeShortcutEnabled(v) }
    fun setVolumePressCount(v: Int) = viewModelScope.launch { settings.setVolumePressCount(v) }
    fun setStartDelaySeconds(v: Int) = viewModelScope.launch { settings.setStartDelaySeconds(v) }

    fun setThemeStyle(v: ThemeStyle) = viewModelScope.launch {
        settings.setThemeStyle(v.name)
        update { it.copy(themeStyle = v) }
    }

    fun setCameraFacing(v: String) = viewModelScope.launch { settings.setCameraFacing(v) }
    fun setVideoQuality(v: String) = viewModelScope.launch { settings.setVideoQuality(v) }
    fun setFps(v: Int) = viewModelScope.launch { settings.setFps(v) }
    fun setAudioEnabled(v: Boolean) = viewModelScope.launch { settings.setAudioEnabled(v) }
    fun setMaxDurationMin(v: Int) = viewModelScope.launch { settings.setMaxDurationMin(v) }

    fun setSmsOnStartEnabled(v: Boolean) = viewModelScope.launch { settings.setSmsOnStartEnabled(v) }
    fun setSmsNumber(v: String) = viewModelScope.launch { settings.setSmsNumber(v) }
    fun setSmsText(v: String) = viewModelScope.launch { settings.setSmsText(v) }

    fun setSaveToPublicGallery(v: Boolean) = viewModelScope.launch { settings.setSaveToPublicGallery(v) }
    fun setGalleryLockEnabled(v: Boolean) = viewModelScope.launch { settings.setGalleryLockEnabled(v) }
    fun setAppLockEnabled(v: Boolean) = viewModelScope.launch { settings.setAppLockEnabled(v) }
    fun setBiometricLockEnabled(v: Boolean) = viewModelScope.launch { settings.setBiometricLockEnabled(v) }

    fun addProfile(name: String, number: String) = viewModelScope.launch {
        db.profileDao().upsert(Profile(name = name, displayNumber = number))
    }
    fun deleteProfile(profile: Profile) = viewModelScope.launch { db.profileDao().delete(profile) }
    fun setDefaultProfile(profile: Profile) = viewModelScope.launch {
        settings.setDefaultProfileId(profile.id)
    }

    fun deleteVideo(video: VideoItem) = viewModelScope.launch { db.videoDao().delete(video) }
    fun renameVideo(video: VideoItem, newName: String) = viewModelScope.launch {
        db.videoDao().update(video.copy(displayName = newName))
    }
}

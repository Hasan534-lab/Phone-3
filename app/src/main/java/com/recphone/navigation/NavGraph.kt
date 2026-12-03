package com.recphone.navigation

import androidx.compose.runtime.*
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.recphone.MainViewModel
import com.recphone.ui.callui.InCallScreen
import com.recphone.ui.callui.IncomingCallScreen
import com.recphone.ui.camera.CameraSettingsScreen
import com.recphone.ui.camera.RecordScreen
import com.recphone.ui.dashboard.DashboardScreen
import com.recphone.ui.gallery.GalleryScreen
import com.recphone.ui.profiles.ProfileEditScreen
import com.recphone.ui.profiles.ProfilesScreen
import com.recphone.ui.security.SecurityScreen
import com.recphone.ui.shortcuts.ShortcutsScreen
import com.recphone.ui.theme.ThemeScreen

object Routes {
    const val DASHBOARD = "dashboard"
    const val SHORTCUTS = "shortcuts"
    const val PROFILES = "profiles"
    const val PROFILE_EDIT = "profile_edit"
    const val CAMERA_SETTINGS = "camera_settings"
    const val RECORD = "record"
    const val GALLERY = "gallery"
    const val INCOMING_CALL = "incoming_call"
    const val IN_CALL = "in_call"
    const val THEME = "theme"
    const val SECURITY = "security"
}

@Composable
fun RecPhoneNavGraph(viewModel: MainViewModel) {
    val navController = rememberNavController()
    val state by viewModel.uiState.collectAsState()

    NavHost(navController = navController, startDestination = Routes.DASHBOARD) {

        composable(Routes.DASHBOARD) {
            DashboardScreen(
                cameraGranted = state.cameraGranted,
                micGranted = state.micGranted,
                smsGranted = state.smsGranted,
                recentVideoCount = state.videos.size,
                onQuickRecordClick = { navController.navigate(Routes.INCOMING_CALL) },
                onOpenGallery = { navController.navigate(Routes.GALLERY) },
                onOpenShortcuts = { navController.navigate(Routes.SHORTCUTS) }
            )
        }

        composable(Routes.SHORTCUTS) {
            ShortcutsScreen(
                volumeShortcutEnabled = state.volumeShortcutEnabled,
                onVolumeShortcutChange = viewModel::setVolumeShortcutEnabled,
                volumePressCount = state.volumePressCount,
                onVolumePressCountChange = viewModel::setVolumePressCount,
                startDelaySeconds = state.startDelaySeconds,
                onStartDelayChange = viewModel::setStartDelaySeconds
            )
        }

        composable(Routes.PROFILES) {
            ProfilesScreen(
                profiles = state.profiles,
                onAddNew = { navController.navigate(Routes.PROFILE_EDIT) },
                onEdit = { navController.navigate(Routes.PROFILE_EDIT) },
                onDelete = viewModel::deleteProfile,
                onSetDefault = viewModel::setDefaultProfile
            )
        }

        composable(Routes.PROFILE_EDIT) {
            ProfileEditScreen(
                existing = null,
                onSave = { name, number ->
                    viewModel.addProfile(name, number)
                    navController.popBackStack()
                },
                onCancel = { navController.popBackStack() }
            )
        }

        composable(Routes.CAMERA_SETTINGS) {
            CameraSettingsScreen(
                cameraFacing = state.cameraFacing,
                onFacingChange = viewModel::setCameraFacing,
                quality = state.videoQuality,
                onQualityChange = viewModel::setVideoQuality,
                fps = state.fps,
                onFpsChange = viewModel::setFps,
                audioEnabled = state.audioEnabled,
                onAudioChange = viewModel::setAudioEnabled,
                maxDurationMin = state.maxDurationMin,
                onMaxDurationChange = viewModel::setMaxDurationMin,
                device4kSupported = state.device4kSupported
            )
        }

        composable(Routes.RECORD) {
            RecordScreen(
                useFrontCamera = state.cameraFacing == "FRONT",
                qualityLabel = state.videoQuality,
                saveToPublicGallery = state.saveToPublicGallery,
                audioEnabled = state.audioEnabled,
                startDelaySeconds = state.startDelaySeconds
            )
        }

        composable(Routes.GALLERY) {
            GalleryScreen(
                videos = state.videos,
                onPlay = {},
                onDelete = viewModel::deleteVideo,
                onRename = viewModel::renameVideo
            )
        }

        composable(Routes.INCOMING_CALL) {
            IncomingCallScreen(
                displayNumber = state.activeProfileNumber,
                onAccept = { navController.navigate(Routes.RECORD) },
                onReject = { navController.popBackStack() }
            )
        }

        composable(Routes.IN_CALL) {
            InCallScreen(
                elapsedLabel = state.elapsedLabel,
                smsSentLabel = if (state.smsOnStartEnabled) "پیامک شروع ضبط برای شماره تعیین‌شده ارسال شد ✔" else null,
                onEndCall = { navController.popBackStack(Routes.DASHBOARD, false) }
            )
        }

        composable(Routes.THEME) {
            ThemeScreen(selected = state.themeStyle, onSelect = viewModel::setThemeStyle)
        }

        composable(Routes.SECURITY) {
            SecurityScreen(
                appLockEnabled = state.appLockEnabled,
                onAppLockChange = viewModel::setAppLockEnabled,
                biometricLockEnabled = state.biometricLockEnabled,
                onBiometricLockChange = viewModel::setBiometricLockEnabled,
                galleryLockEnabled = state.galleryLockEnabled,
                onGalleryLockChange = viewModel::setGalleryLockEnabled,
                smsOnStartEnabled = state.smsOnStartEnabled,
                onSmsOnStartChange = viewModel::setSmsOnStartEnabled,
                smsNumber = state.smsNumber,
                onSmsNumberChange = viewModel::setSmsNumber,
                smsText = state.smsText,
                onSmsTextChange = viewModel::setSmsText,
                saveToPublicGallery = state.saveToPublicGallery,
                onSaveToPublicGalleryChange = viewModel::setSaveToPublicGallery,
                appVersion = "0.1.0"
            )
        }
    }
}

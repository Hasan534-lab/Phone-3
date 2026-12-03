package com.recphone.ui.camera

import android.content.Intent
import androidx.camera.video.Quality
import androidx.camera.video.VideoRecordEvent
import androidx.camera.view.PreviewView
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.recphone.camera.CameraController
import com.recphone.service.RecordingService

/**
 * صفحه ضبط واقعی: پیش‌نمایش زنده دوربین + دکمه شروع/پایان ضبط.
 */
@Composable
fun RecordScreen(
    useFrontCamera: Boolean,
    qualityLabel: String,
    saveToPublicGallery: Boolean,
    audioEnabled: Boolean,
    startDelaySeconds: Int
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val controller = remember { CameraController(context) }
    var isRecording by remember { mutableStateOf(false) }
    var countdown by remember { mutableStateOf(0) }

    val quality = when (qualityLabel) {
        "HD_720P" -> Quality.HD
        "UHD_2160P" -> Quality.UHD
        else -> Quality.FHD
    }

    Box(Modifier.fillMaxSize()) {
        AndroidView(
            factory = { ctx ->
                PreviewView(ctx).also { view ->
                    controller.bind(lifecycleOwner, view, useFrontCamera, quality)
                }
            },
            modifier = Modifier.fillMaxSize()
        )

        if (countdown > 0) {
            Text(
                "$countdown",
                style = MaterialTheme.typography.displayLarge,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        Row(
            Modifier.align(Alignment.BottomCenter).padding(24.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            Button(onClick = {
                if (isRecording) {
                    controller.stopRecording()
                    context.stopService(Intent(context, RecordingService::class.java))
                    isRecording = false
                } else {
                    context.startService(Intent(context, RecordingService::class.java))
                    controller.startRecording(saveToPublicGallery, audioEnabled) { event: VideoRecordEvent -> }
                    isRecording = true
                }
            }) {
                Text(if (isRecording) "پایان ضبط" else "شروع ضبط")
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose { controller.unbind() }
    }
}

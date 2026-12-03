package com.recphone.ui.camera

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CameraSettingsScreen(
    cameraFacing: String,
    onFacingChange: (String) -> Unit,
    quality: String,
    onQualityChange: (String) -> Unit,
    fps: Int,
    onFpsChange: (Int) -> Unit,
    audioEnabled: Boolean,
    onAudioChange: (Boolean) -> Unit,
    maxDurationMin: Int,
    onMaxDurationChange: (Int) -> Unit,
    device4kSupported: Boolean
) {
    LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { SectionCard("دوربین") {
            ChoiceRow(listOf("FRONT" to "جلو", "BACK" to "عقب"), cameraFacing, onFacingChange)
        } }
        item { SectionCard("کیفیت تصویر") {
            val options = buildList {
                add("HD_720P" to "720p")
                add("HD_1080P" to "1080p")
                if (device4kSupported) add("UHD_2160P" to "4K") else add("UHD_2160P" to "4K (پشتیبانی نمی‌شود)")
            }
            ChoiceRow(options, quality, onQualityChange, disableLast = !device4kSupported)
        } }
        item { SectionCard("نرخ فریم") {
            ChoiceRow(listOf(24 to "24", 30 to "30", 60 to "60"), fps, onFpsChange)
        } }
        item { SectionCard("صدا") {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text("ضبط صدا")
                Switch(checked = audioEnabled, onCheckedChange = onAudioChange)
            }
        } }
        item { SectionCard("فایل") {
            Column {
                Text("حداکثر مدت یک فایل: $maxDurationMin دقیقه")
                Slider(value = maxDurationMin.toFloat(), onValueChange = { onMaxDurationChange(it.toInt()) }, valueRange = 1f..120f)
                Text("بعد از این مدت، فایل بعدی به صورت خودکار شروع می‌شود.", style = MaterialTheme.typography.bodySmall)
            }
        } }
    }
}

@Composable
private fun SectionCard(title: String, content: @Composable () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(12.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(6.dp))
            content()
        }
    }
}

@Composable
private fun <T> ChoiceRow(options: List<Pair<T, String>>, selected: T, onSelect: (T) -> Unit, disableLast: Boolean = false) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        options.forEachIndexed { index, (value, label) ->
            val isDisabled = disableLast && index == options.lastIndex
            FilterChip(
                selected = value == selected,
                onClick = { if (!isDisabled) onSelect(value) },
                label = { Text(label) },
                enabled = !isDisabled
            )
        }
    }
}

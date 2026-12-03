package com.recphone.ui.gallery

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.recphone.data.VideoItem
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun GalleryScreen(
    videos: List<VideoItem>,
    onPlay: (VideoItem) -> Unit,
    onDelete: (VideoItem) -> Unit,
    onRename: (VideoItem, String) -> Unit
) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("گالری", style = MaterialTheme.typography.titleLarge)
        Spacer(Modifier.height(8.dp))
        if (videos.isEmpty()) {
            Text("هنوز ویدئویی ضبط نشده است.", style = MaterialTheme.typography.bodyMedium)
        } else {
            LazyVerticalGrid(columns = GridCells.Fixed(2), verticalArrangement = Arrangement.spacedBy(8.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(videos) { video ->
                    Card(onClick = { onPlay(video) }, modifier = Modifier.fillMaxWidth()) {
                        Column(Modifier.padding(8.dp)) {
                            Text(video.displayName, maxLines = 1)
                            Text(formatDuration(video.durationMs), style = MaterialTheme.typography.bodySmall)
                            Text(
                                SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.US).format(Date(video.createdAtEpochMs)),
                                style = MaterialTheme.typography.labelSmall
                            )
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                TextButton(onClick = { onDelete(video) }) { Text("حذف") }
                                TextButton(onClick = { onRename(video, video.displayName) }) { Text("تغییر نام") }
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun formatDuration(ms: Long): String {
    val totalSec = ms / 1000
    val m = totalSec / 60
    val s = totalSec % 60
    return "%02d:%02d".format(m, s)
}

package com.recphone.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * داشبورد اصلی: دکمه شروع سریع ضبط، وضعیت فضا و مجوزها، لینک به گالری.
 */
@Composable
fun DashboardScreen(
    cameraGranted: Boolean,
    micGranted: Boolean,
    smsGranted: Boolean,
    recentVideoCount: Int,
    onQuickRecordClick: () -> Unit,
    onOpenGallery: () -> Unit,
    onOpenShortcuts: () -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("REC Phone", style = MaterialTheme.typography.titleLarge)
                    Text("برنامه فعال است", style = MaterialTheme.typography.bodySmall)
                }
                FilledIconButton(onClick = onQuickRecordClick, modifier = Modifier.size(64.dp)) {
                    Text("📞")
                }
            }
        }
        item { InfoCard(title = "میانبرها", subtitle = "دسترسی سریع به تنظیمات فعال‌سازی") {
            onOpenShortcuts()
        } }
        item { InfoCard(title = "آخرین ویدئوها", subtitle = "$recentVideoCount ویدئو ضبط‌شده") { onOpenGallery() } }
        item {
            InfoCard(
                title = "مجوزها",
                subtitle = buildString {
                    append(if (cameraGranted) "دوربین ✔  " else "دوربین ✖  ")
                    append(if (micGranted) "میکروفون ✔  " else "میکروفون ✖  ")
                    append(if (smsGranted) "پیامک ✔" else "پیامک ✖")
                }
            ) {}
        }
        item { InfoCard(title = "گالری داخلی", subtitle = "مشاهده و مدیریت ویدئوها") { onOpenGallery() } }
    }
}

@Composable
private fun InfoCard(title: String, subtitle: String, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(subtitle, style = MaterialTheme.typography.bodySmall)
        }
    }
}

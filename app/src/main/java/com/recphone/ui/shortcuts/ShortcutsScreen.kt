package com.recphone.ui.shortcuts

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * تنظیمات میانبر فعال‌سازی سریع.
 * نکته واقعی: دکمه‌های ولوم فقط وقتی برنامه باز است قابل دریافت‌اند؛
 * اندروید اجازه نمی‌دهد یک برنامه عادی وقتی صفحه خاموش یا برنامه بسته است
 * کلید سخت‌افزاری را بگیرد. این محدودیت در خود صفحه هم نشان داده می‌شود.
 */
@Composable
fun ShortcutsScreen(
    volumeShortcutEnabled: Boolean,
    onVolumeShortcutChange: (Boolean) -> Unit,
    volumePressCount: Int,
    onVolumePressCountChange: (Int) -> Unit,
    startDelaySeconds: Int,
    onStartDelayChange: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Card(Modifier.fillMaxWidth()) {
                Text(
                    "دکمه ولوم فقط وقتی برنامه باز است کار می‌کند؛ این محدودیت خود سیستم اندروید است.",
                    modifier = Modifier.padding(12.dp),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
        item {
            ToggleRow("فعال‌سازی با دکمه ولوم", volumeShortcutEnabled, onVolumeShortcutChange)
        }
        item {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Text("تعداد دفعات فشار: $volumePressCount")
                    Slider(
                        value = volumePressCount.toFloat(),
                        onValueChange = { onVolumePressCountChange(it.toInt()) },
                        valueRange = 1f..3f, steps = 1
                    )
                }
            }
        }
        item {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Text("تأخیر شروع ضبط: $startDelaySeconds ثانیه")
                    Slider(
                        value = startDelaySeconds.toFloat(),
                        onValueChange = { onStartDelayChange(it.toInt()) },
                        valueRange = 0f..60f
                    )
                }
            }
        }
    }
}

@Composable
private fun ToggleRow(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Card(androidx.compose.ui.Modifier.fillMaxWidth()) {
        Row(
            modifier = androidx.compose.ui.Modifier.padding(12.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label)
            Switch(checked = checked, onCheckedChange = onChange)
        }
    }
}

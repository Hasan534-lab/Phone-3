package com.recphone.ui.callui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

/**
 * صفحه مکالمه نمایشی که هم‌زمان ضبط در پس‌زمینه فعال است.
 * نام نمایشی طبق خواسته کاربر نشان داده نمی‌شود، فقط زمان سپری‌شده و وضعیت ضبط.
 */
@Composable
fun InCallScreen(
    elapsedLabel: String,
    smsSentLabel: String?,
    onEndCall: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AssistChip(onClick = {}, label = { Text("رابط نمایشی – سابقه تماس واقعی ثبت نمی‌شود") })
        Spacer(Modifier.height(32.dp))
        Text("$elapsedLabel  ●  در حال ضبط", style = MaterialTheme.typography.titleMedium)
        smsSentLabel?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, style = MaterialTheme.typography.bodySmall)
        }
        Spacer(Modifier.height(24.dp))
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.height(140.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(listOf("🔊 بلندگو", "🎤 میکروفون", "⌨ صفحه‌کلید", "➕ افزودن تماس")) { label ->
                OutlinedButton(onClick = {}) { Text(label) }
            }
        }
        Spacer(Modifier.weight(1f))
        FilledIconButton(onClick = onEndCall, modifier = Modifier.size(64.dp).padding(bottom = 24.dp)) { Text("✖") }
    }
}

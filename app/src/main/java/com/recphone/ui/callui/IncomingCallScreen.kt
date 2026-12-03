package com.recphone.ui.callui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp

/**
 * صفحه تماس ورودی نمایشی.
 * طبق خواسته کاربر، نام نمایشی روی صفحه نشان داده نمی‌شود؛ فقط شماره نمایشی دیده می‌شود.
 * این صفحه فقط داخل REC Phone است و هیچ سابقه تماس واقعی سیستم را تغییر نمی‌دهد.
 */
@Composable
fun IncomingCallScreen(
    displayNumber: String,
    onAccept: () -> Unit,
    onReject: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(24.dp))
        AssistChip(onClick = {}, label = { Text("رابط نمایشی REC Phone") })
        Spacer(Modifier.height(40.dp))
        Box(
            Modifier.size(96.dp).clip(CircleShape)
                .background(MaterialTheme.colorScheme.surfaceVariant),
            contentAlignment = Alignment.Center
        ) { Text("👤", style = MaterialTheme.typography.displaySmall) }
        Spacer(Modifier.height(12.dp))
        Text(displayNumber, style = MaterialTheme.typography.titleLarge)
        Text("در حال زنگ خوردن…", style = MaterialTheme.typography.bodyMedium)

        Spacer(Modifier.weight(1f))
        Row(
            Modifier.fillMaxWidth().padding(bottom = 32.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            FilledIconButton(onClick = onReject, modifier = Modifier.size(64.dp)) { Text("✖") }
            FilledIconButton(onClick = onAccept, modifier = Modifier.size(64.dp)) { Text("📞") }
        }
    }
}

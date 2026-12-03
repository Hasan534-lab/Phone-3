package com.recphone.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.recphone.theme.ThemeStyle

private val labels = mapOf(
    ThemeStyle.SAMSUNG to "سبک سامسونگ",
    ThemeStyle.XIAOMI to "سبک شیائومی",
    ThemeStyle.HUAWEI to "سبک هواوی",
    ThemeStyle.PIXEL to "سبک پیکسل",
    ThemeStyle.GENERIC to "اندروید عمومی",
    ThemeStyle.CUSTOM to "سفارشی"
)

@Composable
fun ThemeScreen(selected: ThemeStyle, onSelect: (ThemeStyle) -> Unit) {
    LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item {
            Card(Modifier.fillMaxWidth()) {
                Text(
                    "تم‌ها فقط شبیه حس هر برند طراحی شده‌اند و کپی دقیق رابط آن گوشی نیستند.",
                    modifier = Modifier.padding(12.dp),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
        items(ThemeStyle.entries) { style ->
            Card(onClick = { onSelect(style) }, modifier = Modifier.fillMaxWidth()) {
                Row(
                    Modifier.padding(12.dp).fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(labels[style] ?: style.name)
                    if (style == selected) Text("✓")
                }
            }
        }
    }
}

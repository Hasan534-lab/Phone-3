package com.recphone.ui.security

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun SecurityScreen(
    appLockEnabled: Boolean,
    onAppLockChange: (Boolean) -> Unit,
    biometricLockEnabled: Boolean,
    onBiometricLockChange: (Boolean) -> Unit,
    galleryLockEnabled: Boolean,
    onGalleryLockChange: (Boolean) -> Unit,
    smsOnStartEnabled: Boolean,
    onSmsOnStartChange: (Boolean) -> Unit,
    smsNumber: String,
    onSmsNumberChange: (String) -> Unit,
    smsText: String,
    onSmsTextChange: (String) -> Unit,
    saveToPublicGallery: Boolean,
    onSaveToPublicGalleryChange: (Boolean) -> Unit,
    appVersion: String
) {
    LazyColumn(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { ToggleCard("قفل برنامه با رمز", appLockEnabled, onAppLockChange) }
        item { ToggleCard("قفل با اثر انگشت", biometricLockEnabled, onBiometricLockChange) }
        item { ToggleCard("قفل گالری", galleryLockEnabled, onGalleryLockChange) }
        item { ToggleCard("نمایش ویدئوها در گالری عمومی گوشی", saveToPublicGallery, onSaveToPublicGalleryChange) }

        item {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                        Text("پیامک خودکار شروع ضبط")
                        Switch(checked = smsOnStartEnabled, onCheckedChange = onSmsOnStartChange)
                    }
                    OutlinedTextField(
                        value = smsNumber, onValueChange = onSmsNumberChange,
                        label = { Text("شماره مقصد") }, modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = smsText, onValueChange = onSmsTextChange,
                        label = { Text("متن پیامک") }, modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        "این پیامک فقط با اجازه صریح شما ارسال می‌شود.",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }

        item {
            Card(Modifier.fillMaxWidth()) {
                Text(
                    "دربارهٔ اعلان ضبط: سیستم اندروید وقتی از دوربین/میکروفون در پس‌زمینه استفاده می‌شود، یک اعلان کوچک نشان می‌دهد و این کامل حذف نمی‌شود؛ وگرنه ضبط به‌زور قطع می‌شود. این اعلان در این برنامه بی‌صدا و کم‌رنگ شده است.",
                    modifier = Modifier.padding(12.dp),
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
        item {
            Card(Modifier.fillMaxWidth()) {
                Text(
                    "نسخه: $appVersion",
                    modifier = Modifier.padding(12.dp)
                )
            }
        }
    }
}

@Composable
private fun ToggleCard(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Row(
            Modifier.padding(12.dp).fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(label)
            Switch(checked = checked, onCheckedChange = onChange)
        }
    }
}

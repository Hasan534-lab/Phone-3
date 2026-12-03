package com.recphone.ui.profiles

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.recphone.data.Profile

@Composable
fun ProfilesScreen(
    profiles: List<Profile>,
    onAddNew: () -> Unit,
    onEdit: (Profile) -> Unit,
    onDelete: (Profile) -> Unit,
    onSetDefault: (Profile) -> Unit
) {
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("پروفایل‌ها", style = MaterialTheme.typography.titleLarge)
            IconButton(onClick = onAddNew) { Icon(Icons.Default.Add, contentDescription = "جدید") }
        }
        Spacer(Modifier.height(8.dp))
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(profiles) { profile ->
                Card(Modifier.fillMaxWidth()) {
                    Row(
                        Modifier.padding(12.dp).fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(Modifier.weight(1f).clickableSetDefault { onSetDefault(profile) }) {
                            Text(profile.name)
                            Text(profile.displayNumber, style = MaterialTheme.typography.bodySmall)
                            if (profile.isDefault) Text("پیش‌فرض", style = MaterialTheme.typography.labelSmall)
                        }
                        IconButton(onClick = { onEdit(profile) }) { Icon(Icons.Default.Edit, null) }
                        IconButton(onClick = { onDelete(profile) }) { Icon(Icons.Default.Delete, null) }
                    }
                }
            }
        }
    }
}

private fun Modifier.clickableSetDefault(onClick: () -> Unit): Modifier =
    this.clickable { onClick() }

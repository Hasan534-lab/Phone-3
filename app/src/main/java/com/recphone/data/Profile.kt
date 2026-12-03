package com.recphone.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profiles")
data class Profile(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val displayNumber: String,
    val ringtoneUri: String? = null,
    val photoUri: String? = null,
    val themeStyle: String = "GENERIC",
    val isDefault: Boolean = false
)

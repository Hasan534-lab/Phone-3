package com.recphone.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "videos")
data class VideoItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val filePath: String,
    val displayName: String,
    val durationMs: Long,
    val sizeBytes: Long,
    val createdAtEpochMs: Long
)

package com.recphone.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface VideoDao {
    @Query("SELECT * FROM videos ORDER BY createdAtEpochMs DESC")
    fun observeAll(): Flow<List<VideoItem>>

    @Query("SELECT * FROM videos ORDER BY createdAtEpochMs DESC LIMIT :limit")
    fun observeRecent(limit: Int): Flow<List<VideoItem>>

    @Insert
    suspend fun insert(video: VideoItem): Long

    @Update
    suspend fun update(video: VideoItem)

    @Delete
    suspend fun delete(video: VideoItem)
}

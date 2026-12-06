package com.zinlifeos.app.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface RecordDao {
    @Query("SELECT * FROM records WHERE moduleId = :moduleId AND deletedAtMillis IS NULL ORDER BY updatedAtMillis DESC")
    fun observeModule(moduleId: String): Flow<List<RecordEntity>>

    @Query("SELECT * FROM records WHERE moduleId = :moduleId AND deletedAtMillis IS NULL AND (title LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%') ORDER BY updatedAtMillis DESC")
    fun searchModule(moduleId: String, query: String): Flow<List<RecordEntity>>

    @Query("SELECT * FROM records WHERE deletedAtMillis IS NOT NULL ORDER BY deletedAtMillis DESC")
    fun observeRecycleBin(): Flow<List<RecordEntity>>

    @Query("SELECT * FROM records WHERE id = :id LIMIT 1")
    suspend fun getById(id: Long): RecordEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(record: RecordEntity): Long

    @Query("UPDATE records SET title = :title, description = :description, status = :status, priority = :priority, progressPercent = :progress, extraJson = :extraJson, updatedAtMillis = :now WHERE id = :id AND isLocked = 0 AND deletedAtMillis IS NULL")
    suspend fun updateDetails(id: Long, title: String, description: String, status: String, priority: String, progress: Int, extraJson: String, now: Long = System.currentTimeMillis()): Int

    @Query("UPDATE records SET deletedAtMillis = :now, updatedAtMillis = :now WHERE id = :id AND isLocked = 0 AND deletedAtMillis IS NULL")
    suspend fun moveToRecycleBin(id: Long, now: Long = System.currentTimeMillis()): Int

    @Query("UPDATE records SET deletedAtMillis = NULL, updatedAtMillis = :now WHERE id = :id")
    suspend fun restore(id: Long, now: Long = System.currentTimeMillis()): Int

    @Query("DELETE FROM records WHERE id = :id AND isLocked = 0")
    suspend fun permanentlyDelete(id: Long): Int

    @Query("DELETE FROM records WHERE moduleId = :moduleId AND isLocked = 0")
    suspend fun deleteModuleData(moduleId: String): Int

    @Query("UPDATE records SET isLocked = :locked, updatedAtMillis = :now WHERE id = :id")
    suspend fun setLocked(id: Long, locked: Boolean, now: Long = System.currentTimeMillis()): Int

    @Query("UPDATE records SET isPaused = :paused, updatedAtMillis = :now WHERE id = :id AND isLocked = 0")
    suspend fun setPaused(id: Long, paused: Boolean, now: Long = System.currentTimeMillis()): Int

    @Query("UPDATE records SET status = :status, progressPercent = :progress, updatedAtMillis = :now WHERE id = :id AND isLocked = 0")
    suspend fun setStatus(id: Long, status: String, progress: Int, now: Long = System.currentTimeMillis()): Int

    @Query("UPDATE records SET isArchived = :archived, updatedAtMillis = :now WHERE id = :id AND isLocked = 0")
    suspend fun setArchived(id: Long, archived: Boolean, now: Long = System.currentTimeMillis()): Int
}

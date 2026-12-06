package com.zinlifeos.app.data

import kotlinx.coroutines.flow.Flow

/** Single entry point for local record operations. UI should call this instead of SQL directly. */
class RecordRepository(private val dao: RecordDao) {
    fun records(moduleId: String): Flow<List<RecordEntity>> = dao.observeModule(moduleId)
    fun search(moduleId: String, query: String): Flow<List<RecordEntity>> = dao.searchModule(moduleId, query)
    fun recycleBin(): Flow<List<RecordEntity>> = dao.observeRecycleBin()

    suspend fun add(record: RecordEntity): Long = dao.upsert(record.copy(id = 0, updatedAtMillis = System.currentTimeMillis()))

    suspend fun edit(record: RecordEntity): Boolean {
        if (record.id <= 0 || record.isLocked || record.deletedAtMillis != null) return false
        return dao.updateDetails(record.id, record.title.trim(), record.description, record.status,
            record.priority, record.progressPercent.coerceIn(0, 100), record.extraJson) > 0
    }

    suspend fun duplicate(record: RecordEntity): Long {
        require(!record.isLocked) { "Locked records cannot be duplicated." }
        return add(record.copy(title = "${record.title} (Copy)", status = "PENDING", progressPercent = 0,
            isPaused = false, isArchived = false, isLocked = false, deletedAtMillis = null,
            createdAtMillis = System.currentTimeMillis()))
    }

    suspend fun moveToTrash(id: Long): Boolean = dao.moveToRecycleBin(id) > 0
    suspend fun restore(id: Long): Boolean = dao.restore(id) > 0
    suspend fun permanentlyDelete(id: Long): Boolean = dao.permanentlyDelete(id) > 0
    suspend fun lock(id: Long, locked: Boolean): Boolean = dao.setLocked(id, locked) > 0
    suspend fun pause(id: Long, paused: Boolean): Boolean = dao.setPaused(id, paused) > 0
    suspend fun updateStatus(id: Long, status: String, progress: Int): Boolean =
        dao.setStatus(id, status, progress.coerceIn(0, 100)) > 0
}

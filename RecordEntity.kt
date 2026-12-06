package com.zinlifeos.app.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/** Flexible local record shared by the six agreed modules. Module-specific fields
 * are stored in extraJson; core fields remain queryable and indexed. */
@Entity(tableName = "records")
data class RecordEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val moduleId: String,
    val recordType: String,
    val title: String,
    val description: String = "",
    val status: String = "PENDING",
    val priority: String = "MEDIUM",
    val progressPercent: Int = 0,
    val startAtMillis: Long? = null,
    val dueAtMillis: Long? = null,
    val parentId: Long? = null,
    val categoryId: Long? = null,
    val isPaused: Boolean = false,
    val isArchived: Boolean = false,
    val isLocked: Boolean = false,
    val deletedAtMillis: Long? = null,
    val extraJson: String = "{}",
    val createdAtMillis: Long = System.currentTimeMillis(),
    val updatedAtMillis: Long = System.currentTimeMillis()
)

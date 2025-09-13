// FileName: Task.kt
package com.rahul.auric.neontask.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String?,
    val category: String,
    val priority: String, // e.g., "Low", "Medium", "High"
    val dueDate: Long, // Store as timestamp for easy sorting
    val isCompleted: Boolean = false
)
package com.alifachridho.taskmaster.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.*

enum class Priority {
    LOW, MEDIUM, HIGH
}

enum class RecurrenceType {
    NONE, DAILY, WEEKLY, MONTHLY
}

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val dueDate: Long, // Stored as milliseconds
    val reminderTime: Long = 0, // Stored as milliseconds
    val isCompleted: Boolean = false,
    val category: String = "General",
    val priority: String = Priority.MEDIUM.name,
    val recurrenceType: String = RecurrenceType.NONE.name,
    val tags: String = "", // Comma-separated tags
    val createdAt: Long = System.currentTimeMillis()
) {
    fun getTagsList(): List<String> = tags.split(",").filter { it.isNotEmpty() }
    fun setTagsList(tagsList: List<String>): Task = copy(tags = tagsList.joinToString(","))
}

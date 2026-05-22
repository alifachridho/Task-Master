package com.alifachridho.taskmaster.database

import androidx.room.*
import com.alifachridho.taskmaster.model.Task
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
    @Insert
    suspend fun insertTask(task: Task)

    @Update
    suspend fun updateTask(task: Task)

    @Delete
    suspend fun deleteTask(task: Task)

    @Query("SELECT * FROM tasks ORDER BY priority DESC, dueDate ASC")
    fun getAllTasks(): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE id = :id")
    suspend fun getTaskById(id: Int): Task?

    @Query("DELETE FROM tasks")
    suspend fun deleteAllTasks()

    @Query("SELECT * FROM tasks WHERE isCompleted = 0 AND reminderTime > 0 ORDER BY reminderTime ASC")
    suspend fun getPendingReminderTasks(): List<Task>

    @Query("SELECT * FROM tasks WHERE category = :category ORDER BY priority DESC, dueDate ASC")
    fun getTasksByCategory(category: String): Flow<List<Task>>

    @Query("SELECT * FROM tasks WHERE priority = :priority ORDER BY dueDate ASC")
    fun getTasksByPriority(priority: String): Flow<List<Task>>

    @Query("SELECT DISTINCT category FROM tasks")
    suspend fun getAllCategories(): List<String>

    @Query("SELECT * FROM tasks WHERE tags LIKE '%' || :tag || '%'")
    fun getTasksByTag(tag: String): Flow<List<Task>>
}

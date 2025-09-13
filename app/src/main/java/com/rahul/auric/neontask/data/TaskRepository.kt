// FileName: TaskRepository.kt
package com.rahul.auric.neontask.data

import kotlinx.coroutines.flow.Flow

class TaskRepository(private val taskDao: TaskDao) {

    val activeTasks: Flow<List<Task>> = taskDao.getActiveTasks()
    val completedTasks: Flow<List<Task>> = taskDao.getCompletedTasks()

    fun getActiveTasksByCategory(category: String): Flow<List<Task>> {
        return taskDao.getActiveTasksByCategory(category)
    }

    fun getTaskById(id: Int): Flow<Task?> {
        return taskDao.getTaskById(id)
    }

    suspend fun insert(task: Task) {
        taskDao.insertTask(task)
    }

    suspend fun update(task: Task) {
        taskDao.updateTask(task)
    }

    suspend fun delete(task: Task) {
        taskDao.deleteTask(task)
    }
}
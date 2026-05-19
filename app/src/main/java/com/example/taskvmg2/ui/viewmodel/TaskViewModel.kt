package com.example.taskvmg2.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.taskvmg2.ui.model.Task
import com.example.taskvmg2.ui.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class TaskViewModel : ViewModel() {

    private val repository = TaskRepository()

    private val _tasks = MutableStateFlow(repository.getTasks())
    val tasks: StateFlow<List<Task>> = _tasks

    fun getTaskById(taskId: Int): Task? {
        return repository.getTaskById(taskId)
    }

    fun addTask(
        title: String,
        description: String,
        priority: String
    ) {
        val newTask = Task(
            id = repository.getNextId(),
            title = title,
            description = description,
            priority = priority,
            completed = false
        )

        repository.addTask(newTask)
        refreshTasks()
    }

    fun updateTask(
        taskId: Int,
        title: String,
        description: String,
        priority: String,
        completed: Boolean
    ) {
        val updatedTask = Task(
            id = taskId,
            title = title,
            description = description,
            priority = priority,
            completed = completed
        )

        repository.updateTask(updatedTask)
        refreshTasks()
    }

    fun removeTask(taskId: Int) {
        repository.removeTask(taskId)
        refreshTasks()
    }

    fun toggleTask(taskId: Int) {
        repository.toggleTask(taskId)
        refreshTasks()
    }

    private fun refreshTasks() {
        _tasks.value = repository.getTasks()
    }
}

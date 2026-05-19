package com.example.taskvmg2.ui.repository

import com.example.taskvmg2.ui.model.Task

class TaskRepository {

    private val tasks = mutableListOf(
        Task(
            id = 1,
            title = "Estudiar Android",
            description = "Repasar Jetpack Compose y navegación",
            priority = "Alta",
            completed = false
        ),
        Task(
            id = 2,
            title = "Entregar tarea",
            description = "Subir el proyecto a la plataforma virtual",
            priority = "Media",
            completed = false
        ),
        Task(
            id = 3,
            title = "Preparar exposición",
            description = "Practicar la explicación del proyecto TaskFlow",
            priority = "Baja",
            completed = true
        )
    )

    fun getTasks(): List<Task> = tasks.toList()

    fun getTaskById(id: Int): Task? {
        return tasks.find { it.id == id }
    }

    fun addTask(task: Task) {
        tasks.add(task)
    }

    fun updateTask(updatedTask: Task) {
        val index = tasks.indexOfFirst { it.id == updatedTask.id }

        if (index != -1) {
            tasks[index] = updatedTask
        }
    }

    fun removeTask(taskId: Int) {
        tasks.removeAll { it.id == taskId }
    }

    fun toggleTask(taskId: Int) {
        val index = tasks.indexOfFirst { it.id == taskId }

        if (index != -1) {
            val task = tasks[index]
            tasks[index] = task.copy(completed = !task.completed)
        }
    }

    fun getNextId(): Int {
        return if (tasks.isEmpty()) {
            1
        } else {
            tasks.maxOf { it.id } + 1
        }
    }
}

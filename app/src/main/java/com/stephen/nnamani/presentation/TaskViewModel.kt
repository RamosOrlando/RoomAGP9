package com.stephen.nnamani.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.stephen.nnamani.data.AppDatabase
import com.stephen.nnamani.data.TaskDao
import com.stephen.nnamani.data.TaskEntity
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TaskViewModel(
    application: Application,
) : AndroidViewModel(application) {
    private val database: AppDatabase = AppDatabase.create(application)
    private val taskDao: TaskDao = database.taskDao()

    val state: StateFlow<State> =
        taskDao
            .observeTasks()
            .map { tasks ->
                State(tasks = tasks)
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.Lazily,
                initialValue = State(),
            )

    fun addTask(title: String) {
        if (title.isBlank()) return
        viewModelScope.launch {
            taskDao.insert(
                TaskEntity(title = title.trim()),
            )
        }
    }

    fun toggleTask(task: TaskEntity) {
        viewModelScope.launch {
            taskDao.update(
                task.copy(isDone = !task.isDone),
            )
        }
    }

    fun clearAll() {
        viewModelScope.launch {
            taskDao.clearAll()
        }
    }

    data class State(
        val tasks: List<TaskEntity> = emptyList(),
        val newTaskTitle: String = "",
    )
}
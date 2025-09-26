package com.cursokotilin.todoapp.addtasks.ui

import com.cursokotilin.todoapp.addtasks.ui.model.TaskModel

data class TaskUiState(
    val showDialog: Boolean = false,
    val tasks:List<TaskModel> = emptyList()
)
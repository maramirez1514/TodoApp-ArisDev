package com.cursokotilin.todoapp.addtasks.domain

import com.cursokotilin.todoapp.addtasks.data.TaskRepository
import com.cursokotilin.todoapp.addtasks.ui.model.TaskModel
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTasksUseCase @Inject constructor(private val taskRepository: TaskRepository) {
    operator fun invoke(): Flow<List<TaskModel>> {
        return taskRepository.tasks
    }
}
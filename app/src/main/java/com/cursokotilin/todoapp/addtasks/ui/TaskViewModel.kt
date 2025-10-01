package com.cursokotilin.todoapp.addtasks.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.cursokotilin.todoapp.addtasks.domain.AddTaskUseCase
import com.cursokotilin.todoapp.addtasks.domain.DeleteTaskUseCase
import com.cursokotilin.todoapp.addtasks.domain.GetTasksUseCase
import com.cursokotilin.todoapp.addtasks.domain.UpdateTaskUseCase
import com.cursokotilin.todoapp.addtasks.ui.TaskUiState.Success
import com.cursokotilin.todoapp.addtasks.ui.model.TaskModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val addTaskUseCase: AddTaskUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase,
    getTasksUseCase: GetTasksUseCase
): ViewModel() {

    val uiState: StateFlow<TaskUiState> = getTasksUseCase().map(::Success)
        .catch { TaskUiState.Error(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000),TaskUiState.Loading)

    private val _state = MutableStateFlow(TaskState())
    val state:StateFlow<TaskState> = _state

    fun onDialogClose(){
        _state.update { state->
            state.copy(
                showDialog = false
            )
        }
    }

    fun onTaskCreated(task: String){
        Log.i("Tarea :",task)
        val taskModel = TaskModel(task = task)
        _state.update { state->
            state.copy(
                showDialog = false,
                tasks = state.tasks + taskModel
            )
        }

        viewModelScope.launch(Dispatchers.IO) {
            addTaskUseCase(taskModel)
        }
    }

    fun onShowDialogSelected(){
        _state.update { state->
            state.copy(
                showDialog = true
            )
        }
    }

    fun onCheckBoxSelected(taskModel: TaskModel){
        viewModelScope.launch(Dispatchers.IO) {
            updateTaskUseCase(taskModel.copy(selected = !taskModel.selected))
        }
    }

    fun onItemRemove(taskModel: TaskModel){
        viewModelScope.launch(Dispatchers.IO) {
            deleteTaskUseCase(taskModel)
        }
    }
}
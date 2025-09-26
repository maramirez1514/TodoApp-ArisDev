package com.cursokotilin.todoapp.addtasks.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import com.cursokotilin.todoapp.addtasks.ui.model.TaskModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(): ViewModel() {

    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState:StateFlow<TaskUiState> = _uiState

    fun onDialogClose(){
        _uiState.update { state->
            state.copy(
                showDialog = false
            )
        }
    }

    fun onTaskCreated(task: String){
        Log.i("Tarea :",task)
        _uiState.update { state->
            state.copy(
                showDialog = false,
                tasks = state.tasks + TaskModel(task = task)
            )
        }
    }

    fun onShowDialogSelected(){
        _uiState.update { state->
            state.copy(
                showDialog = true
            )
        }
    }

    fun onCheckBoxSelected(taskModel: TaskModel){
        _uiState.update { state->
            val newList = state.tasks.toMutableList()
            val index = newList.indexOf(taskModel)
            if (index != -1) {
                newList[index] = newList[index].let {
                    it.copy(selected = !it.selected)
                }
            }
            state.copy(
               tasks = newList
            )
        }
    }

    fun onItemRemove(taskModel: TaskModel){
        _uiState.update { state->
            state.copy(
                tasks = state.tasks.filter { it.id != taskModel.id }
            )
        }
    }
}
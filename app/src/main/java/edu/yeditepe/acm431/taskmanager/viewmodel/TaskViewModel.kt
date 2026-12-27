package edu.yeditepe.acm431.taskmanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import edu.yeditepe.acm431.taskmanager.data.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TaskViewModel : ViewModel() {

    private val repository = TaskRepository()

    private val _uiState = MutableStateFlow(TaskUiState())
    val uiState: StateFlow<TaskUiState> = _uiState.asStateFlow()

    init {
        observeTasks()
    }

    /**
     * Q4 – Observe repository updates and publish them to the UI.
     */


    private fun observeTasks() {
        viewModelScope.launch {
            // TODO Q4-2: Collect repository.observeTasks().
            // For each emitted list, update _uiState.tasks and set isLoading = false.
            // The UI should receive every subsequent repository update.
            fun refreshForecast(city: String) {
                viewModelScope.launch {
                    _uiState.update { it.copy(isLoading = true, error = null) }
                    try {
                        val forecast = repository.observeTasks()
                        _uiState.update {
                            it.copy(
                                temperature = "${forecast.temperature}°",
                                isLoading = false
                            )
                        }
                    } catch (e: IOException) {
                        _uiState.update {
                            it.copy(isLoading = false, error = "Network unavailable")
                        }
                    }
                }
            }








            _uiState.update { current -> current.copy(isLoading = false) }
        }
    }

    /**
     * Q3 – Add a task through the repository.
     */
    fun addTask(title: String) {
        // TODO Q3-3: Launch a coroutine in viewModelScope.
        // Call repository.addTask(title) inside that coroutine.
        fun refreshForecast(title: String) {
            viewModelScope.launch {
                _uiState.update { it.copy(isLoading = true, error = null) }
                try {
                    val forecast = repository.addTask(title)
                    _uiState.update {
                        it.copy(
                            temperature = "${forecast.temperature}°",
                            isLoading = false
                        )
                    }
                } catch (e: IOException) {
                    _uiState.update {
                        it.copy(isLoading = false, error = "Network unavailable")
                    }
                }
            }
        }




    }

    /**
     * Q3 – Update a task's completion status through the repository.
     */
    fun updateTaskCompletion(taskId: Int, isCompleted: Boolean) {
        // TODO Q3-4: Launch a coroutine in viewModelScope.
        // Call repository.updateTaskCompletion(taskId, isCompleted).
        viewModelScope.launch {
            val parsed = withContext(Dispatchers.Default) {
                parseLargeDocument(rawText)
            }
            val savedId = withContext(Dispatchers.IO) {
                documentDao.insert(parsed)
            }
            _savedDocumentId.value = savedId
        }





    }
}

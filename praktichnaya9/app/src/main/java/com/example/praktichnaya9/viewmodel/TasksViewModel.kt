package com.example.praktichnaya9.viewmodel

import androidx.lifecycle.*
import com.example.praktichnaya9.data.Task
import com.example.praktichnaya9.data.TaskDao
import kotlinx.coroutines.launch

class TasksViewModel(private val taskDao: TaskDao) : ViewModel() {

    val tasks: LiveData<List<Task>> = taskDao.getAllTasks().asLiveData()

    private val _searchQuery = MutableLiveData<String>()
    val searchResults: LiveData<List<Task>> = _searchQuery.switchMap { query ->
        if (query.isBlank()) {
            taskDao.getAllTasks().asLiveData()
        } else {
            taskDao.searchTasks(query).asLiveData()
        }
    }

    fun addTask(name: String) {
        if (name.isBlank()) return
        viewModelScope.launch {
            taskDao.insert(Task(name = name))
        }
    }

    fun completeTaskByName(name: String) {
        viewModelScope.launch {
            taskDao.completeTaskByName(name)
        }
    }

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }
}
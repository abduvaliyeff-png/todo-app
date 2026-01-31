package com.example.todoapp.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.model.Priority
import com.example.todoapp.data.model.Todo
import com.example.todoapp.data.repository.TodoRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

enum class TodoFilter {
    ALL, ACTIVE, COMPLETED
}

data class TodoUiState(
    val todos: List<Todo> = emptyList(),
    val filter: TodoFilter = TodoFilter.ALL,
    val isLoading: Boolean = false
)

class TodoViewModel(private val repository: TodoRepository) : ViewModel() {
    
    private val _filter = MutableStateFlow(TodoFilter.ALL)
    
    private val _todos: Flow<List<Todo>> = _filter.flatMapLatest { filter ->
        when (filter) {
            TodoFilter.ALL -> repository.getAllTodos()
            TodoFilter.ACTIVE -> repository.getActiveTodos()
            TodoFilter.COMPLETED -> repository.getCompletedTodos()
        }
    }
    
    val uiState: StateFlow<TodoUiState> = combine(_todos, _filter) { todos, filter ->
        TodoUiState(
            todos = todos,
            filter = filter,
            isLoading = false
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = TodoUiState(isLoading = true)
    )
    
    fun addTodo(title: String, description: String, priority: Priority) {
        if (title.isBlank()) return
        
        viewModelScope.launch {
            val todo = Todo(
                title = title.trim(),
                description = description.trim(),
                priority = priority
            )
            repository.insertTodo(todo)
        }
    }
    
    fun updateTodo(todo: Todo) {
        viewModelScope.launch {
            repository.updateTodo(todo)
        }
    }
    
    fun toggleTodoCompletion(todo: Todo) {
        viewModelScope.launch {
            repository.updateTodo(todo.copy(isCompleted = !todo.isCompleted))
        }
    }
    
    fun deleteTodo(todo: Todo) {
        viewModelScope.launch {
            repository.deleteTodo(todo)
        }
    }
    
    fun deleteCompletedTodos() {
        viewModelScope.launch {
            repository.deleteCompletedTodos()
        }
    }
    
    fun setFilter(filter: TodoFilter) {
        _filter.value = filter
    }
}

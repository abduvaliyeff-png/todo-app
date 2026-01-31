package com.example.todoapp.data.repository

import com.example.todoapp.data.dao.TodoDao
import com.example.todoapp.data.model.Todo
import kotlinx.coroutines.flow.Flow

class TodoRepository(private val todoDao: TodoDao) {
    
    fun getAllTodos(): Flow<List<Todo>> = todoDao.getAllTodos()
    
    fun getActiveTodos(): Flow<List<Todo>> = todoDao.getActiveTodos()
    
    fun getCompletedTodos(): Flow<List<Todo>> = todoDao.getCompletedTodos()
    
    suspend fun getTodoById(id: Int): Todo? = todoDao.getTodoById(id)
    
    suspend fun insertTodo(todo: Todo) = todoDao.insertTodo(todo)
    
    suspend fun updateTodo(todo: Todo) = todoDao.updateTodo(todo)
    
    suspend fun deleteTodo(todo: Todo) = todoDao.deleteTodo(todo)
    
    suspend fun deleteCompletedTodos() = todoDao.deleteCompletedTodos()
}

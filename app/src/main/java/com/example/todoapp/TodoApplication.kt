package com.example.todoapp

import android.app.Application
import androidx.room.Room
import com.example.todoapp.data.database.TodoDatabase
import com.example.todoapp.data.repository.TodoRepository

class TodoApplication : Application() {
    
    private val database by lazy {
        Room.databaseBuilder(
            applicationContext,
            TodoDatabase::class.java,
            "todo_database"
        ).build()
    }
    
    val repository by lazy {
        TodoRepository(database.todoDao())
    }
}

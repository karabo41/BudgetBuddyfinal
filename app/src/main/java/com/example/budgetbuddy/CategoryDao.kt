package com.example.budgetbuddy

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface CategoryDao {
    @Insert suspend fun insert(category: Category)
    @Query("SELECT * FROM categories") suspend fun getAll(): List<Category>
}

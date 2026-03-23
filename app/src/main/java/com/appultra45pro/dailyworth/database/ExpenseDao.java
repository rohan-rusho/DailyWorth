package com.appultra45pro.dailyworth.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.appultra45pro.dailyworth.model.ExpenseModel;

import java.util.List;

@Dao
public interface ExpenseDao {
    @Insert
    void insert(ExpenseModel expense);

    @Update
    void update(ExpenseModel expense);

    @Delete
    void delete(ExpenseModel expense);

    @Query("SELECT * FROM expense_table ORDER BY datetime DESC")
    LiveData<List<ExpenseModel>> getAllExpenses();

    @Query("SELECT SUM(amount) FROM expense_table")
    LiveData<Double> getTotalExpenses();
    
    @Query("SELECT * FROM expense_table ORDER BY datetime DESC LIMIT 3")
    LiveData<List<ExpenseModel>> getRecentExpenses();
}
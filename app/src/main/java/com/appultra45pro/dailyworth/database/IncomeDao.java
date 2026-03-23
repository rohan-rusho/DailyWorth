package com.appultra45pro.dailyworth.database;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.appultra45pro.dailyworth.model.IncomeModel;

import java.util.List;

@Dao
public interface IncomeDao {
    @Insert
    void insert(IncomeModel income);

    @Update
    void update(IncomeModel income);

    @Delete
    void delete(IncomeModel income);

    @Query("SELECT * FROM income_table ORDER BY datetime DESC")
    LiveData<List<IncomeModel>> getAllIncome();

    @Query("SELECT SUM(amount) FROM income_table")
    LiveData<Double> getTotalIncome();
    
    @Query("SELECT * FROM income_table ORDER BY datetime DESC LIMIT 3")
    LiveData<List<IncomeModel>> getRecentIncome();

    @Query("SELECT MIN(datetime) FROM income_table")
    LiveData<Long> getFirstIncomeDate();
}
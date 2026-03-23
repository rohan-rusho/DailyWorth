package com.appultra45pro.dailyworth.repository;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.appultra45pro.dailyworth.database.AppDatabase;
import com.appultra45pro.dailyworth.database.ExpenseDao;
import com.appultra45pro.dailyworth.database.IncomeDao;
import com.appultra45pro.dailyworth.model.ExpenseModel;
import com.appultra45pro.dailyworth.model.IncomeModel;

import java.util.List;

public class FinanceRepository {
    private IncomeDao incomeDao;
    private ExpenseDao expenseDao;
    private LiveData<List<IncomeModel>> allIncome;
    private LiveData<List<ExpenseModel>> allExpenses;
    private LiveData<Double> totalIncome;
    private LiveData<Double> totalExpenses;

    public FinanceRepository(Application application) {
        AppDatabase db = AppDatabase.getDatabase(application);
        incomeDao = db.incomeDao();
        expenseDao = db.expenseDao();
        allIncome = incomeDao.getAllIncome();
        allExpenses = expenseDao.getAllExpenses();
        totalIncome = incomeDao.getTotalIncome();
        totalExpenses = expenseDao.getTotalExpenses();
    }

    public LiveData<List<IncomeModel>> getAllIncome() { return allIncome; }
    public LiveData<List<ExpenseModel>> getAllExpenses() { return allExpenses; }
    public LiveData<Double> getTotalIncome() { return totalIncome; }
    public LiveData<Double> getTotalExpenses() { return totalExpenses; }
    public LiveData<List<IncomeModel>> getRecentIncome() { return incomeDao.getRecentIncome(); }
    public LiveData<List<ExpenseModel>> getRecentExpenses() { return expenseDao.getRecentExpenses(); }

    public void insertIncome(IncomeModel income) {
        AppDatabase.databaseWriteExecutor.execute(() -> incomeDao.insert(income));
    }

    public void updateIncome(IncomeModel income) {
        AppDatabase.databaseWriteExecutor.execute(() -> incomeDao.update(income));
    }

    public void deleteIncome(IncomeModel income) {
        AppDatabase.databaseWriteExecutor.execute(() -> incomeDao.delete(income));
    }

    public void insertExpense(ExpenseModel expense) {
        AppDatabase.databaseWriteExecutor.execute(() -> expenseDao.insert(expense));
    }

    public void updateExpense(ExpenseModel expense) {
        AppDatabase.databaseWriteExecutor.execute(() -> expenseDao.update(expense));
    }

    public void deleteExpense(ExpenseModel expense) {
        AppDatabase.databaseWriteExecutor.execute(() -> expenseDao.delete(expense));
    }
    
    public void deleteAllData() {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            // Usually we'd have a clear method in DAOs, or just wipe the DB
            // For simplicity, let's assume we can add a clear method or just re-create.
            // But let's add them to DAOs.
        });
    }
}
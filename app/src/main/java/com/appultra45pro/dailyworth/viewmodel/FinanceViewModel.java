package com.appultra45pro.dailyworth.viewmodel;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import com.appultra45pro.dailyworth.model.ExpenseModel;
import com.appultra45pro.dailyworth.model.IncomeModel;
import com.appultra45pro.dailyworth.repository.FinanceRepository;

import java.util.List;

public class FinanceViewModel extends AndroidViewModel {
    private FinanceRepository repository;
    private LiveData<List<IncomeModel>> allIncome;
    private LiveData<List<ExpenseModel>> allExpenses;
    private LiveData<Double> totalIncome;
    private LiveData<Double> totalExpenses;

    public FinanceViewModel(@NonNull Application application) {
        super(application);
        repository = new FinanceRepository(application);
        allIncome = repository.getAllIncome();
        allExpenses = repository.getAllExpenses();
        totalIncome = repository.getTotalIncome();
        totalExpenses = repository.getTotalExpenses();
    }

    public LiveData<List<IncomeModel>> getAllIncome() { return allIncome; }
    public LiveData<List<ExpenseModel>> getAllExpenses() { return allExpenses; }
    public LiveData<Double> getTotalIncome() { return totalIncome; }
    public LiveData<Double> getTotalExpenses() { return totalExpenses; }
    public LiveData<List<IncomeModel>> getRecentIncome() { return repository.getRecentIncome(); }
    public LiveData<List<ExpenseModel>> getRecentExpenses() { return repository.getRecentExpenses(); }

    public void insertIncome(IncomeModel income) { repository.insertIncome(income); }
    public void updateIncome(IncomeModel income) { repository.updateIncome(income); }
    public void deleteIncome(IncomeModel income) { repository.deleteIncome(income); }

    public void insertExpense(ExpenseModel expense) { repository.insertExpense(expense); }
    public void updateExpense(ExpenseModel expense) { repository.updateExpense(expense); }
    public void deleteExpense(ExpenseModel expense) { repository.deleteExpense(expense); }
}
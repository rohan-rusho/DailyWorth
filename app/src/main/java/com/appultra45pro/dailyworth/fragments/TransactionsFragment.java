package com.appultra45pro.dailyworth.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.appultra45pro.dailyworth.R;
import com.appultra45pro.dailyworth.adapter.TransactionAdapter;
import com.appultra45pro.dailyworth.model.ExpenseModel;
import com.appultra45pro.dailyworth.model.IncomeModel;
import com.appultra45pro.dailyworth.viewmodel.FinanceViewModel;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TransactionsFragment extends Fragment {

    private FinanceViewModel viewModel;
    private RecyclerView rvTransactions;
    private TransactionAdapter adapter;
    private ChipGroup chipGroupFilter;
    
    private List<IncomeModel> currentIncome = new ArrayList<>();
    private List<ExpenseModel> currentExpenses = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_transactions, container, false);

        rvTransactions = view.findViewById(R.id.rvTransactions);
        chipGroupFilter = view.findViewById(R.id.chipGroupFilter);

        rvTransactions.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new TransactionAdapter();
        rvTransactions.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(FinanceViewModel.class);

        observeData();
        setupFilters();
        setupAdapterListeners();

        return view;
    }

    private void observeData() {
        viewModel.getAllIncome().observe(getViewLifecycleOwner(), incomeList -> {
            currentIncome = incomeList != null ? incomeList : new ArrayList<>();
            applyFilter();
        });

        viewModel.getAllExpenses().observe(getViewLifecycleOwner(), expenseList -> {
            currentExpenses = expenseList != null ? expenseList : new ArrayList<>();
            applyFilter();
        });
    }

    private void setupFilters() {
        chipGroupFilter.setOnCheckedChangeListener((group, checkedId) -> applyFilter());
    }

    private void applyFilter() {
        List<Object> filteredList = new ArrayList<>();
        int checkedId = chipGroupFilter.getCheckedChipId();

        if (checkedId == R.id.chipAll) {
            filteredList.addAll(currentIncome);
            filteredList.addAll(currentExpenses);
        } else if (checkedId == R.id.chipIncome) {
            filteredList.addAll(currentIncome);
        } else if (checkedId == R.id.chipExpense) {
            filteredList.addAll(currentExpenses);
        }

        // Sort by date desc
        Collections.sort(filteredList, (o1, o2) -> {
            long t1 = (o1 instanceof IncomeModel) ? ((IncomeModel) o1).getDatetime() : ((ExpenseModel) o1).getDatetime();
            long t2 = (o2 instanceof IncomeModel) ? ((IncomeModel) o2).getDatetime() : ((ExpenseModel) o2).getDatetime();
            return Long.compare(t2, t1);
        });

        adapter.setTransactions(filteredList);
    }

    private void setupAdapterListeners() {
        adapter.setOnTransactionClickListener(new TransactionAdapter.OnTransactionClickListener() {
            @Override
            public void onEdit(Object transaction) {
                showEditDialog(transaction);
            }

            @Override
            public void onDelete(Object transaction) {
                new AlertDialog.Builder(getContext())
                        .setTitle("Delete Transaction")
                        .setMessage("Are you sure you want to delete this entry?")
                        .setPositiveButton("Delete", (dialog, which) -> {
                            if (transaction instanceof IncomeModel) viewModel.deleteIncome((IncomeModel) transaction);
                            else if (transaction instanceof ExpenseModel) viewModel.deleteExpense((ExpenseModel) transaction);
                        })
                        .setNegativeButton("Cancel", null)
                        .show();
            }
        });
    }

    private void showEditDialog(Object transaction) {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_transaction, null);
        AlertDialog dialog = new AlertDialog.Builder(getContext())
                .setView(dialogView)
                .create();

        EditText etAmount = dialogView.findViewById(R.id.etAmount);
        EditText etSource = dialogView.findViewById(R.id.etSource);
        View btnSave = dialogView.findViewById(R.id.btnSave);

        if (transaction instanceof IncomeModel) {
            IncomeModel income = (IncomeModel) transaction;
            etAmount.setText(String.valueOf(income.getAmount()));
            etSource.setText(income.getSource());
        } else if (transaction instanceof ExpenseModel) {
            ExpenseModel expense = (ExpenseModel) transaction;
            etAmount.setText(String.valueOf(expense.getAmount()));
            etSource.setText(expense.getCategory());
        }

        btnSave.setOnClickListener(v -> {
            String amountStr = etAmount.getText().toString();
            String source = etSource.getText().toString();
            if (!amountStr.isEmpty() && !source.isEmpty()) {
                double amount = Double.parseDouble(amountStr);
                if (transaction instanceof IncomeModel) {
                    IncomeModel income = (IncomeModel) transaction;
                    income.setAmount(amount);
                    income.setSource(source);
                    viewModel.updateIncome(income);
                } else if (transaction instanceof ExpenseModel) {
                    ExpenseModel expense = (ExpenseModel) transaction;
                    expense.setAmount(amount);
                    expense.setCategory(source);
                    viewModel.updateExpense(expense);
                }
                dialog.dismiss();
            }
        });

        dialog.show();
    }
}
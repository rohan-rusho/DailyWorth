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
import com.appultra45pro.dailyworth.adapter.ExpenseAdapter;
import com.appultra45pro.dailyworth.model.ExpenseModel;
import com.appultra45pro.dailyworth.viewmodel.FinanceViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class ExpenseFragment extends Fragment {

    private FinanceViewModel viewModel;
    private RecyclerView rvExpense;
    private ExpenseAdapter adapter;
    private FloatingActionButton fabAddExpense;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_expense, container, false);

        rvExpense = view.findViewById(R.id.rvExpense);
        fabAddExpense = view.findViewById(R.id.fabAddExpense);

        rvExpense.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new ExpenseAdapter();
        rvExpense.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(FinanceViewModel.class);

        viewModel.getAllExpenses().observe(getViewLifecycleOwner(), expenseList -> {
            adapter.setExpenseList(expenseList);
        });

        fabAddExpense.setOnClickListener(v -> showAddExpenseDialog(null));

        adapter.setOnExpenseClickListener(new ExpenseAdapter.OnExpenseClickListener() {
            @Override
            public void onEdit(ExpenseModel expense) {
                showAddExpenseDialog(expense);
            }

            @Override
            public void onDelete(ExpenseModel expense) {
                new AlertDialog.Builder(getContext())
                        .setTitle("Delete Expense")
                        .setMessage("Are you sure you want to delete this expense entry?")
                        .setPositiveButton("Delete", (dialog, which) -> viewModel.deleteExpense(expense))
                        .setNegativeButton("Cancel", null)
                        .show();
            }
        });

        return view;
    }

    private void showAddExpenseDialog(ExpenseModel existingExpense) {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_transaction, null);
        AlertDialog dialog = new AlertDialog.Builder(getContext())
                .setView(dialogView)
                .create();

        EditText etAmount = dialogView.findViewById(R.id.etAmount);
        EditText etSource = dialogView.findViewById(R.id.etSource);
        View btnSave = dialogView.findViewById(R.id.btnSave);

        if (existingExpense != null) {
            etAmount.setText(String.valueOf(existingExpense.getAmount()));
            etSource.setText(existingExpense.getCategory());
        }

        btnSave.setOnClickListener(v -> {
            String amountStr = etAmount.getText().toString();
            String source = etSource.getText().toString();

            if (!amountStr.isEmpty() && !source.isEmpty()) {
                double amount = Double.parseDouble(amountStr);
                if (existingExpense == null) {
                    viewModel.insertExpense(new ExpenseModel(amount, source, System.currentTimeMillis()));
                } else {
                    existingExpense.setAmount(amount);
                    existingExpense.setCategory(source);
                    viewModel.updateExpense(existingExpense);
                }
                dialog.dismiss();
            }
        });

        dialog.show();
    }
}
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
import com.appultra45pro.dailyworth.adapter.IncomeAdapter;
import com.appultra45pro.dailyworth.model.IncomeModel;
import com.appultra45pro.dailyworth.viewmodel.FinanceViewModel;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class IncomeFragment extends Fragment {

    private FinanceViewModel viewModel;
    private RecyclerView rvIncome;
    private IncomeAdapter adapter;
    private FloatingActionButton fabAddIncome;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_income, container, false);

        rvIncome = view.findViewById(R.id.rvIncome);
        fabAddIncome = view.findViewById(R.id.fabAddIncome);

        rvIncome.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new IncomeAdapter();
        rvIncome.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(FinanceViewModel.class);

        viewModel.getAllIncome().observe(getViewLifecycleOwner(), incomeList -> {
            adapter.setIncomeList(incomeList);
        });

        fabAddIncome.setOnClickListener(v -> showAddIncomeDialog(null));

        adapter.setOnIncomeClickListener(new IncomeAdapter.OnIncomeClickListener() {
            @Override
            public void onEdit(IncomeModel income) {
                showAddIncomeDialog(income);
            }

            @Override
            public void onDelete(IncomeModel income) {
                new AlertDialog.Builder(getContext())
                        .setTitle("Delete Income")
                        .setMessage("Are you sure you want to delete this income entry?")
                        .setPositiveButton("Delete", (dialog, which) -> viewModel.deleteIncome(income))
                        .setNegativeButton("Cancel", null)
                        .show();
            }
        });

        return view;
    }

    private void showAddIncomeDialog(IncomeModel existingIncome) {
        View dialogView = LayoutInflater.from(getContext()).inflate(R.layout.dialog_add_transaction, null);
        AlertDialog dialog = new AlertDialog.Builder(getContext())
                .setView(dialogView)
                .create();

        EditText etAmount = dialogView.findViewById(R.id.etAmount);
        EditText etSource = dialogView.findViewById(R.id.etSource);
        View btnSave = dialogView.findViewById(R.id.btnSave);

        if (existingIncome != null) {
            etAmount.setText(String.valueOf(existingIncome.getAmount()));
            etSource.setText(existingIncome.getSource());
        }

        btnSave.setOnClickListener(v -> {
            String amountStr = etAmount.getText().toString();
            String source = etSource.getText().toString();

            if (!amountStr.isEmpty() && !source.isEmpty()) {
                double amount = Double.parseDouble(amountStr);
                if (existingIncome == null) {
                    viewModel.insertIncome(new IncomeModel(amount, source, System.currentTimeMillis()));
                } else {
                    existingIncome.setAmount(amount);
                    existingIncome.setSource(source);
                    viewModel.updateIncome(existingIncome);
                }
                dialog.dismiss();
            }
        });

        dialog.show();
    }
}
package com.appultra45pro.dailyworth.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DashboardFragment extends Fragment {

    private FinanceViewModel viewModel;
    private TextView tvTodayWorth, tvHourlyValue, tvNetBalance, tvTotalIncome, tvTotalExpense;
    private RecyclerView rvRecentTransactions;
    private TransactionAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_dashboard, container, false);

        tvTodayWorth = view.findViewById(R.id.tvTodayWorth);
        tvHourlyValue = view.findViewById(R.id.tvHourlyValue);
        tvNetBalance = view.findViewById(R.id.tvNetBalance);
        tvTotalIncome = view.findViewById(R.id.tvTotalIncome);
        tvTotalExpense = view.findViewById(R.id.tvTotalExpense);
        rvRecentTransactions = view.findViewById(R.id.rvRecentTransactions);

        rvRecentTransactions.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new TransactionAdapter();
        rvRecentTransactions.setAdapter(adapter);

        viewModel = new ViewModelProvider(requireActivity()).get(FinanceViewModel.class);

        observeData();

        return view;
    }

    private void observeData() {
        viewModel.getTotalIncome().observe(getViewLifecycleOwner(), income -> {
            double totalIncome = income != null ? income : 0.0;
            tvTotalIncome.setText("$" + String.format("%.2f", totalIncome));
            updateNetBalance();
            updateCalculations();
        });

        viewModel.getTotalExpenses().observe(getViewLifecycleOwner(), expense -> {
            double totalExpense = expense != null ? expense : 0.0;
            tvTotalExpense.setText("$" + String.format("%.2f", totalExpense));
            updateNetBalance();
            updateCalculations();
        });

        viewModel.getRecentIncome().observe(getViewLifecycleOwner(), incomeList -> combineRecent(incomeList, viewModel.getRecentExpenses().getValue()));
        viewModel.getRecentExpenses().observe(getViewLifecycleOwner(), expenseList -> combineRecent(viewModel.getRecentIncome().getValue(), expenseList));
    }

    private void combineRecent(List<IncomeModel> income, List<ExpenseModel> expenses) {
        List<Object> combined = new ArrayList<>();
        if (income != null) combined.addAll(income);
        if (expenses != null) combined.addAll(expenses);
        
        // Sort by date desc
        Collections.sort(combined, (o1, o2) -> {
            long t1 = (o1 instanceof IncomeModel) ? ((IncomeModel) o1).getDatetime() : ((ExpenseModel) o1).getDatetime();
            long t2 = (o2 instanceof IncomeModel) ? ((IncomeModel) o2).getDatetime() : ((ExpenseModel) o2).getDatetime();
            return Long.compare(t2, t1);
        });

        List<Object> recent = combined.size() > 3 ? combined.subList(0, 3) : combined;
        adapter.setTransactions(recent);
    }

    private void updateNetBalance() {
        Double income = viewModel.getTotalIncome().getValue();
        Double expense = viewModel.getTotalExpenses().getValue();
        double net = (income != null ? income : 0.0) - (expense != null ? expense : 0.0);
        tvNetBalance.setText("$" + String.format("%.2f", net));
    }

    private void updateCalculations() {
        // Mock calculations for now, should ideally be based on time since first entry
        Double income = viewModel.getTotalIncome().getValue();
        double total = income != null ? income : 0.0;
        
        // Simple mock: assume 30 days and 8 hours/day
        tvTodayWorth.setText("$" + String.format("%.2f", total / 30));
        tvHourlyValue.setText("$" + String.format("%.2f", total / (30 * 8)));
    }
}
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

import com.appultra45pro.dailyworth.R;
import com.appultra45pro.dailyworth.viewmodel.FinanceViewModel;

public class CalculatorFragment extends Fragment {

    private FinanceViewModel viewModel;
    private TextView tvDailyWorthResult, tvHourlyValueResult, tvMonthlyEstimate;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_calculator, container, false);

        tvDailyWorthResult = view.findViewById(R.id.tvDailyWorthResult);
        tvHourlyValueResult = view.findViewById(R.id.tvHourlyValueResult);
        tvMonthlyEstimate = view.findViewById(R.id.tvMonthlyEstimate);

        viewModel = new ViewModelProvider(requireActivity()).get(FinanceViewModel.class);

        viewModel.getTotalIncome().observe(getViewLifecycleOwner(), income -> {
            double total = income != null ? income : 0.0;
            calculate(total);
        });

        return view;
    }

    private void calculate(double totalIncome) {
        // Mock calculations: assuming 30 days and 8 working hours per day
        double dailyWorth = totalIncome / 30;
        double hourlyValue = dailyWorth / 8;
        double monthlyEstimate = totalIncome; // Or maybe projected? Let's just show total for now.

        tvDailyWorthResult.setText("$" + String.format("%.2f", dailyWorth));
        tvHourlyValueResult.setText("$" + String.format("%.2f", hourlyValue));
        tvMonthlyEstimate.setText("$" + String.format("%.2f", monthlyEstimate));
    }
}
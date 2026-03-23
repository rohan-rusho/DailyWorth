package com.appultra45pro.dailyworth.fragments;

import android.graphics.Color;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.appultra45pro.dailyworth.R;
import com.appultra45pro.dailyworth.viewmodel.FinanceViewModel;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;

import java.util.ArrayList;
import java.util.List;

public class InsightsFragment extends Fragment {

    private FinanceViewModel viewModel;
    private PieChart pieChart;
    private BarChart barChart;
    private LineChart lineChart;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_insights, container, false);

        pieChart = view.findViewById(R.id.pieChart);
        barChart = view.findViewById(R.id.barChart);
        lineChart = view.findViewById(R.id.lineChart);

        viewModel = new ViewModelProvider(requireActivity()).get(FinanceViewModel.class);

        observeData();

        return view;
    }

    private void observeData() {
        viewModel.getTotalIncome().observe(getViewLifecycleOwner(), income -> updatePieChart());
        viewModel.getTotalExpenses().observe(getViewLifecycleOwner(), expense -> updatePieChart());
        
        // Mock data for Bar and Line charts for demonstration
        setupBarChart();
        setupLineChart();
    }

    private void updatePieChart() {
        Double income = viewModel.getTotalIncome().getValue();
        Double expense = viewModel.getTotalExpenses().getValue();
        float inc = (income != null) ? income.floatValue() : 0f;
        float exp = (expense != null) ? expense.floatValue() : 0f;

        if (inc == 0 && exp == 0) return;

        List<PieEntry> entries = new ArrayList<>();
        entries.add(new PieEntry(inc, "Income"));
        entries.add(new PieEntry(exp, "Expense"));

        PieDataSet dataSet = new PieDataSet(entries, "");
        dataSet.setColors(new int[]{Color.parseColor("#4CAF50"), Color.parseColor("#F44336")});
        dataSet.setValueTextColor(Color.WHITE);
        dataSet.setValueTextSize(14f);

        PieData data = new PieData(dataSet);
        pieChart.setData(data);
        pieChart.getDescription().setEnabled(false);
        pieChart.setCenterText("Overview");
        pieChart.animateXY(1000, 1000);
        pieChart.invalidate();
    }

    private void setupBarChart() {
        List<BarEntry> entries = new ArrayList<>();
        entries.add(new BarEntry(0, 100f));
        entries.add(new BarEntry(1, 400f));
        entries.add(new BarEntry(2, 200f));
        entries.add(new BarEntry(3, 600f));
        entries.add(new BarEntry(4, 300f));

        BarDataSet dataSet = new BarDataSet(entries, "Weekly Spending");
        dataSet.setColor(Color.parseColor("#FFC857"));
        BarData data = new BarData(dataSet);
        barChart.setData(data);
        barChart.getDescription().setEnabled(false);
        barChart.animateY(1000);
        barChart.invalidate();
    }

    private void setupLineChart() {
        List<Entry> entries = new ArrayList<>();
        entries.add(new Entry(0, 500f));
        entries.add(new Entry(1, 1200f));
        entries.add(new Entry(2, 1000f));
        entries.add(new Entry(3, 1800f));
        entries.add(new Entry(4, 2500f));

        LineDataSet dataSet = new LineDataSet(entries, "Balance Trend");
        dataSet.setColor(Color.parseColor("#FFC857"));
        dataSet.setCircleColor(Color.parseColor("#FFC857"));
        dataSet.setLineWidth(3f);
        dataSet.setMode(LineDataSet.Mode.CUBIC_BEZIER);
        
        LineData data = new LineData(dataSet);
        lineChart.setData(data);
        lineChart.getDescription().setEnabled(false);
        lineChart.animateX(1000);
        lineChart.invalidate();
    }
}
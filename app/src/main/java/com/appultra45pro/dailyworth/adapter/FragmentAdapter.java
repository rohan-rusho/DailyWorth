package com.appultra45pro.dailyworth.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.appultra45pro.dailyworth.fragments.DashboardFragment;
import com.appultra45pro.dailyworth.fragments.ExpenseFragment;
import com.appultra45pro.dailyworth.fragments.IncomeFragment;
import com.appultra45pro.dailyworth.fragments.TransactionsFragment;
import com.appultra45pro.dailyworth.fragments.InsightsFragment;

public class FragmentAdapter extends FragmentStateAdapter {

    public FragmentAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new DashboardFragment();
            case 1: return new IncomeFragment();
            case 2: return new ExpenseFragment();
            case 3: return new TransactionsFragment();
            case 4: return new InsightsFragment();
            default: return new DashboardFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 5;
    }
}
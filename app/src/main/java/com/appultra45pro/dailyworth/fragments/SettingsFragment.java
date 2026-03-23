package com.appultra45pro.dailyworth.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.appultra45pro.dailyworth.R;
import com.appultra45pro.dailyworth.database.AppDatabase;

public class SettingsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        Button btnResetData = view.findViewById(R.id.btnResetData);

        btnResetData.setOnClickListener(v -> {
            new AlertDialog.Builder(getContext())
                    .setTitle("Reset All Data")
                    .setMessage("This will permanently delete all income and expense records. This action cannot be undone.")
                    .setPositiveButton("Reset", (dialog, which) -> {
                        resetAllData();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });

        return view;
    }

    private void resetAllData() {
        AppDatabase.databaseWriteExecutor.execute(() -> {
            AppDatabase.getDatabase(requireContext()).clearAllTables();
            if (isAdded()) {
                requireActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "All data has been reset", Toast.LENGTH_SHORT).show();
                });
            }
        });
    }
}
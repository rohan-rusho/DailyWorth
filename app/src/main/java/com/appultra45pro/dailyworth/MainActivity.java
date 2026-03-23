package com.appultra45pro.dailyworth;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.appultra45pro.dailyworth.adapter.FragmentAdapter;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private ViewPager2 viewPager;
    private BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewPager = findViewById(R.id.viewPager);
        bottomNavigationView = findViewById(R.id.bottomNavigation);

        if (viewPager == null || bottomNavigationView == null) {
            return;
        }

        FragmentAdapter adapter = new FragmentAdapter(this);
        viewPager.setAdapter(adapter);

        // Standard Bottom Navigation Setup
        bottomNavigationView.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_dashboard) {
                if (viewPager.getCurrentItem() != 0) viewPager.setCurrentItem(0, false);
            } else if (itemId == R.id.nav_income) {
                if (viewPager.getCurrentItem() != 1) viewPager.setCurrentItem(1, false);
            } else if (itemId == R.id.nav_expense) {
                if (viewPager.getCurrentItem() != 2) viewPager.setCurrentItem(2, false);
            } else if (itemId == R.id.nav_transactions) {
                if (viewPager.getCurrentItem() != 3) viewPager.setCurrentItem(3, false);
            } else if (itemId == R.id.nav_more) {
                if (viewPager.getCurrentItem() != 4) viewPager.setCurrentItem(4, false);
            }
            return true;
        });

        // Sync ViewPager with Bottom Navigation
        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                super.onPageSelected(position);
                int[] menuIds = {R.id.nav_dashboard, R.id.nav_income, R.id.nav_expense, R.id.nav_transactions, R.id.nav_more};
                if (position < menuIds.length) {
                    if (bottomNavigationView.getSelectedItemId() != menuIds[position]) {
                        bottomNavigationView.setSelectedItemId(menuIds[position]);
                    }
                }
            }
        });

        // Smooth transformer for premium feel
        viewPager.setPageTransformer((page, position) -> {
            float absPos = Math.abs(position);
            page.setAlpha(1.0f - absPos);
            float scale = 0.9f + (1.0f - absPos) * 0.1f;
            page.setScaleX(scale);
            page.setScaleY(scale);
        });
        
        // Ensure status bar is clear and visible (Light Theme)
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
    }
}
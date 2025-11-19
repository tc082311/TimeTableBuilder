package com.example.timetablebuilder;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import android.os.Bundle;
import android.view.MenuItem;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class DashboardActivity extends AppCompatActivity {

    BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        bottomNav = findViewById(R.id.bottomNav);

        // Load default fragment
        loadFragment(new com.example.timetablebuilder.HomeFragment());

        bottomNav.setOnItemSelectedListener(item -> {
            Fragment fragment = null;

            int id = item.getItemId();

            if (id == R.id.nav_home) {
                fragment = new com.example.timetablebuilder.HomeFragment();

            } else if (id == R.id.nav_timetable) {
                fragment = new com.example.timetablebuilder.TimetableFragment();

            } else if (id == R.id.nav_faculty) {
                fragment = new com.example.timetablebuilder.FacultyFragment();

            } else if (id == R.id.nav_profile) {
                fragment = new com.example.timetablebuilder.ProfileFragment();
            }

            if (fragment != null) {
                loadFragment(fragment);
                return true;
            }

            return false;
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.containerFrame, fragment)
                .commit();
    }
}

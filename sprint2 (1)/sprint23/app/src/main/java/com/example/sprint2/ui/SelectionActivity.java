package com.example.sprint2.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.example.sprint2.R;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class SelectionActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_selection);

        // 1. Programming Language Button Listeners
        findViewById(R.id.btnJava).setOnClickListener(v -> goToTopicSelection("Java"));
        findViewById(R.id.btnPython).setOnClickListener(v -> goToTopicSelection("Python"));
        findViewById(R.id.btnCpp).setOnClickListener(v -> goToTopicSelection("C++"));
        findViewById(R.id.btnCSharp).setOnClickListener(v -> goToTopicSelection("C#"));
        findViewById(R.id.btnJS).setOnClickListener(v -> goToTopicSelection("JavaScript"));

        // 2. Bottom Navigation Logic
        BottomNavigationView bottomNav = findViewById(R.id.bottom_navigation);
        bottomNav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_leaderboard) {
                startActivity(new Intent(this, LeaderboardActivity.class));
                return true;
            } else if (id == R.id.nav_profile) {
                startActivity(new Intent(this, ProfileActivity.class));
                return true;
            }
            return id == R.id.nav_home;
        });
    }

    private void goToTopicSelection(String codingLanguage) {
        // This takes the user to the Topic Selection screen
        Intent intent = new Intent(SelectionActivity.this, TopicActivity.class);
        intent.putExtra("TECH_STACK", codingLanguage);
        startActivity(intent);
    }
}
package com.example.sprint2.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.sprint2.R;

public class TopicActivity extends AppCompatActivity {

    private String selectedLanguage;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_topic);

        // 1. Get the language passed from SelectionActivity
        selectedLanguage = getIntent().getStringExtra("TECH_STACK");
        if (selectedLanguage == null) selectedLanguage = "Java"; // Fallback

        // 2. Update the Title
        TextView tvTitle = findViewById(R.id.tvTopicTitle);
        tvTitle.setText(selectedLanguage + " Topics");

        // 3. Set up button clicks to go to QuizActivity
        findViewById(R.id.btnTopic1).setOnClickListener(v -> startQuiz("Basics"));
        findViewById(R.id.btnTopic2).setOnClickListener(v -> startQuiz("Loops"));
        findViewById(R.id.btnTopic3).setOnClickListener(v -> startQuiz("Functions"));
        findViewById(R.id.btnTopic4).setOnClickListener(v -> startQuiz("Advanced"));
    }

    private void startQuiz(String topicName) {
        // Create the Intent to move to QuizActivity
        Intent intent = new Intent(TopicActivity.this, QuizActivity.class);

        // Pass the crucial data for the AI to use
        intent.putExtra("TECH_STACK", selectedLanguage);
        intent.putExtra("TOPIC", topicName);

        startActivity(intent);
    }
}
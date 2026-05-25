package com.example.sprint2.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter; // Added for the ListView
import androidx.appcompat.app.AppCompatActivity;
import com.example.sprint2.databinding.ActivityTopicListBinding;

import java.util.ArrayList;

public class TopicListScreen extends AppCompatActivity {
    private ActivityTopicListBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTopicListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 1. Setup the ListView (since your XML uses lvTopics)
        setupTopicList();

        // 2. Setup the FAB (since your XML uses fbAddTopic)
        binding.fbAddTopic.setOnClickListener(v -> {
            // Logic to add a new topic
        });
    }

    private void setupTopicList() {
        ArrayList<String> topics = new ArrayList<>();
        topics.add("Basics");
        topics.add("Loops");
        topics.add("Arrays");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, topics);

        binding.lvTopics.setAdapter(adapter);

        binding.lvTopics.setOnItemClickListener((parent, view, position, id) -> {
            String selectedTopic = topics.get(position);
            openQuiz(selectedTopic.toLowerCase(), selectedTopic);
        });
    }

    private void openQuiz(String id, String name) {
        Intent intent = new Intent(this, QuizActivity.class);
        intent.putExtra("TOPIC_ID", id);
        intent.putExtra("TOPIC_NAME", name);
        startActivity(intent);
    }
}
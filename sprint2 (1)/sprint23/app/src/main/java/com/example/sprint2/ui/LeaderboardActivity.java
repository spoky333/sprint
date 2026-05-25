package com.example.sprint2.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.sprint2.adapter.LeaderboardAdapter;
import com.example.sprint2.databinding.ActivityLeaderboardBinding;
import com.example.sprint2.model.UserProfile;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;

import java.util.ArrayList;
import java.util.List;

public class LeaderboardActivity extends AppCompatActivity {

    private ActivityLeaderboardBinding binding;
    private FirebaseFirestore db;
    private LeaderboardAdapter adapter;
    private List<UserProfile> userList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Initialize ViewBinding
        binding = ActivityLeaderboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // 2. Initialize Firebase and List
        db = FirebaseFirestore.getInstance();
        userList = new ArrayList<>();

        // 3. Setup the UI components
        setupRecyclerView();

        // 4. Fetch data from the Cloud
        loadLeaderboardData();

        // 5. Back Button logic (Matches the ID in the XML we created)
        if (binding.btnBack != null) {
            binding.btnBack.setOnClickListener(v -> finish());
        }
    }

    private void setupRecyclerView() {
        // LinearManager makes it a vertical list
        binding.rvLeaderboard.setLayoutManager(new LinearLayoutManager(this));
        binding.rvLeaderboard.setHasFixedSize(true);

        // Initialize adapter with the empty list first
        adapter = new LeaderboardAdapter(userList);
        binding.rvLeaderboard.setAdapter(adapter);
    }

    private void loadLeaderboardData() {
        // Show loading spinner while fetching
        if (binding.progressBar != null) {
            binding.progressBar.setVisibility(View.VISIBLE);
        }

        // Query Firestore: "users" collection, descending order by level, top 10 only
        db.collection("users")
                .orderBy("level", Query.Direction.DESCENDING)
                .limit(10)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    // Hide loading spinner
                    if (binding.progressBar != null) {
                        binding.progressBar.setVisibility(View.GONE);
                    }

                    if (!queryDocumentSnapshots.isEmpty()) {
                        userList.clear();
                        // Convert Firestore documents directly into UserProfile objects
                        userList.addAll(queryDocumentSnapshots.toObjects(UserProfile.class));

                        // Tell the adapter the data has changed so it refreshes the list
                        adapter.notifyDataSetChanged();
                    } else {
                        Toast.makeText(this, "No players found yet!", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(e -> {
                    if (binding.progressBar != null) {
                        binding.progressBar.setVisibility(View.GONE);
                    }
                    Toast.makeText(this, "Cloud Error: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }
}
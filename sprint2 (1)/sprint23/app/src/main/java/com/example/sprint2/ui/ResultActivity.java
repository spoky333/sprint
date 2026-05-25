package com.example.sprint2.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.sprint2.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FieldValue;

public class ResultActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private FirebaseAuth mAuth;
    private TextView tvFinalScore;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        db = FirebaseFirestore.getInstance();
        mAuth = FirebaseAuth.getInstance();

        tvFinalScore = findViewById(R.id.tvFinalScore);
        Button btnPlayAgain = findViewById(R.id.btnPlayAgain);
        Button btnGoHome = findViewById(R.id.btnGoHome);

        int scoreReceived = getIntent().getIntExtra("TOTAL_SCORE", 0);
        tvFinalScore.setText("Score: " + scoreReceived);

        // SYNC TO CLOUD
        updateUserScoreInFirebase(scoreReceived);

        btnPlayAgain.setOnClickListener(v -> {
            startActivity(new Intent(this, SelectionActivity.class));
            finish();
        });

        btnGoHome.setOnClickListener(v -> {
            startActivity(new Intent(this, SelectionActivity.class));
            finish();
        });
    }

    private void updateUserScoreInFirebase(int newPoints) {
        if (mAuth.getCurrentUser() == null) return;

        String userId = mAuth.getCurrentUser().getUid();
        DocumentReference userRef = db.collection("users").document(userId);

        // This line is "Magic": increment() adds the new score to the old one
        // directly on the server, so you don't have to fetch it first!
        userRef.update("totalScore", FieldValue.increment(newPoints))
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(this, "Score Synced to Cloud!", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    // If the document doesn't exist yet (first time playing), we create it
                    userRef.set(new java.util.HashMap<String, Object>() {{
                        put("totalScore", newPoints);
                        put("email", mAuth.getCurrentUser().getEmail());
                    }});
                });
    }
}
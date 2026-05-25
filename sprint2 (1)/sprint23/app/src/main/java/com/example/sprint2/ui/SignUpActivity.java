package com.example.sprint2.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.sprint2.databinding.ActivitySignupBinding;
import com.example.sprint2.model.UserProfile;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class SignUpActivity extends AppCompatActivity {
    private ActivitySignupBinding binding;
    private FirebaseAuth mAuth;
    private FirebaseFirestore db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySignupBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        mAuth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        binding.btnCreateAccount.setOnClickListener(v -> {
            String email = binding.etEmail.getText().toString().trim();
            String password = binding.etPassword.getText().toString().trim();

            if (email.isEmpty() || password.length() < 6) {
                Toast.makeText(this, "Enter a valid email and 6+ char password", Toast.LENGTH_SHORT).show();
                return;
            }

            mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    String uid = mAuth.getCurrentUser().getUid();
                    // Initialize user stats in Firestore
                    UserProfile profile = new UserProfile(email, 0, 1, 1);

                    db.collection("users").document(uid).set(profile)
                            .addOnSuccessListener(aVoid -> {
                                startActivity(new Intent(this, SelectionActivity.class));
                                finish();
                            });
                } else {
                    // This will show the specific reason (e.g., "Configuration Not Found")
                    String errorMsg = task.getException() != null ? task.getException().getMessage() : "Unknown Error";
                    Toast.makeText(this, "Auth Failed: " + errorMsg, Toast.LENGTH_LONG).show();
                }
            });
        });

        binding.tvloginredirect.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }
}
package com.example.sprint2.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.example.sprint2.R;
import com.example.sprint2.util.PrefsManager;

public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        PrefsManager prefs = new PrefsManager(this);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent;
            // Route based on login state
            if (prefs.isLoggedIn()) {
                intent = new Intent(SplashActivity.this, SelectionActivity.class);
            } else {
                intent = new Intent(SplashActivity.this, LoginActivity.class);
            }
            startActivity(intent);
            finish();
        }, 2000); // 2-second delay for your animations
    }
}
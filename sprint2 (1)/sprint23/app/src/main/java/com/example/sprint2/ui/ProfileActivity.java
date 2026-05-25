package com.example.sprint2.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.example.sprint2.databinding.ActivityProfileBinding;
import com.example.sprint2.util.PrefsHelper;

public class ProfileActivity extends AppCompatActivity {
    private ActivityProfileBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityProfileBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.tvLvlTitle.setText("Level " + PrefsHelper.getLevel(this) + " Master");
        binding.xpBarLarge.setProgress(PrefsHelper.getXp(this));
    }
}
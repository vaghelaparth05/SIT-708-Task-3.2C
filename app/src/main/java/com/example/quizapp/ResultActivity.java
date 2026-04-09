package com.example.quizapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class ResultActivity extends AppCompatActivity {

    private TextView tvResultMessage, tvScore;
    private Button btnNewQuiz, btnFinish;
    private Switch switchTheme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.applySavedTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvResultMessage = findViewById(R.id.tvResultMessage);
        tvScore = findViewById(R.id.tvScore);
        btnNewQuiz = findViewById(R.id.btnNewQuiz);
        btnFinish = findViewById(R.id.btnFinish);
        switchTheme = findViewById(R.id.switchTheme);

        String userName = getIntent().getStringExtra("user_name");
        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 0);

        if (userName == null || userName.trim().isEmpty()) {
            userName = "User";
        }

        tvResultMessage.setText("Congratulations " + userName + "!");
        tvScore.setText("Your score: " + score + "/" + total);

        int currentMode = AppCompatDelegate.getDefaultNightMode();
        switchTheme.setChecked(currentMode == AppCompatDelegate.MODE_NIGHT_YES);

        switchTheme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            ThemeManager.saveTheme(ResultActivity.this, isChecked);
            ThemeManager.applySavedTheme(ResultActivity.this);
        });

        btnNewQuiz.setOnClickListener(v -> {
            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        btnFinish.setOnClickListener(v -> {
            finishAffinity();
        });
    }
}
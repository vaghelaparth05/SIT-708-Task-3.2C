package com.example.quizapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class MainActivity extends AppCompatActivity {

    private EditText etName;
    private Button btnStart;
    private Switch switchTheme;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.applySavedTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        btnStart = findViewById(R.id.btnStart);
        switchTheme = findViewById(R.id.switchTheme);

        SharedPreferences prefs = getSharedPreferences("QuizAppPrefs", MODE_PRIVATE);
        String savedName = prefs.getString("user_name", "");
        etName.setText(savedName);

        int currentMode = AppCompatDelegate.getDefaultNightMode();
        switchTheme.setChecked(currentMode == AppCompatDelegate.MODE_NIGHT_YES);

        switchTheme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            ThemeManager.saveTheme(MainActivity.this, isChecked);
            ThemeManager.applySavedTheme(MainActivity.this);
        });

        btnStart.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();

            prefs.edit().putString("user_name", name).apply();

            Intent intent = new Intent(MainActivity.this, QuizActivity.class);
            intent.putExtra("user_name", name);
            startActivity(intent);
        });
    }
}
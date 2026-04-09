package com.example.quizapp;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

import com.example.quizapp.model.Question;

import java.util.ArrayList;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private TextView tvQuestion, tvProgressText;
    private RadioGroup radioGroupOptions;
    private RadioButton rbOption1, rbOption2, rbOption3, rbOption4;
    private Button btnSubmit, btnNext;
    private ProgressBar progressBar;
    private Switch switchTheme;

    private List<Question> questionList;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private boolean answered = false;
    private String userName = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeManager.applySavedTheme(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvQuestion = findViewById(R.id.tvQuestion);
        tvProgressText = findViewById(R.id.tvProgressText);
        radioGroupOptions = findViewById(R.id.radioGroupOptions);
        rbOption1 = findViewById(R.id.rbOption1);
        rbOption2 = findViewById(R.id.rbOption2);
        rbOption3 = findViewById(R.id.rbOption3);
        rbOption4 = findViewById(R.id.rbOption4);
        btnSubmit = findViewById(R.id.btnSubmit);
        btnNext = findViewById(R.id.btnNext);
        progressBar = findViewById(R.id.progressBar);
        switchTheme = findViewById(R.id.switchTheme);

        userName = getIntent().getStringExtra("user_name");
        if (userName == null) {
            userName = "";
        }

        int currentMode = AppCompatDelegate.getDefaultNightMode();
        switchTheme.setChecked(currentMode == AppCompatDelegate.MODE_NIGHT_YES);

        switchTheme.setOnCheckedChangeListener((buttonView, isChecked) -> {
            ThemeManager.saveTheme(QuizActivity.this, isChecked);
            ThemeManager.applySavedTheme(QuizActivity.this);
        });

        questionList = new ArrayList<>();
        loadQuestions();

        progressBar.setMax(questionList.size());

        showQuestion();

        btnSubmit.setOnClickListener(v -> {
            if (answered) {
                return;
            }

            int selectedId = radioGroupOptions.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(QuizActivity.this, "Please select an answer", Toast.LENGTH_SHORT).show();
                return;
            }

            checkAnswer(selectedId);
        });

        btnNext.setOnClickListener(v -> {
            currentQuestionIndex++;

            if (currentQuestionIndex < questionList.size()) {
                showQuestion();
            } else {
                Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
                intent.putExtra("user_name", userName);
                intent.putExtra("score", score);
                intent.putExtra("total", questionList.size());
                startActivity(intent);
                finish();
            }
        });
    }

    private void loadQuestions() {
        questionList.add(new Question(
                "Android apps are mainly written in which languages?",
                new String[]{"Java and Kotlin", "Python and PHP", "C and C++", "Ruby and Swift"},
                0
        ));

        questionList.add(new Question(
                "Which component is used to display a selectable list of options?",
                new String[]{"TextView", "Button", "RadioGroup", "ImageView"},
                2
        ));

        questionList.add(new Question(
                "What file is commonly used to design Android screen layouts?",
                new String[]{"styles.css", "layout.xml", "index.html", "app.json"},
                1
        ));

        questionList.add(new Question(
                "Which class helps move from one activity to another?",
                new String[]{"Bundle", "Intent", "ContextMenu", "FragmentManager"},
                1
        ));

        questionList.add(new Question(
                "What does a ProgressBar show in this quiz app?",
                new String[]{"Battery level", "Question difficulty", "Quiz progress", "Network speed"},
                2
        ));
    }

    private void showQuestion() {
        answered = false;

        Question currentQuestion = questionList.get(currentQuestionIndex);

        tvQuestion.setText(currentQuestion.getQuestionText());
        rbOption1.setText(currentQuestion.getOptions()[0]);
        rbOption2.setText(currentQuestion.getOptions()[1]);
        rbOption3.setText(currentQuestion.getOptions()[2]);
        rbOption4.setText(currentQuestion.getOptions()[3]);

        radioGroupOptions.clearCheck();
        resetOptionStyles();
        setOptionsEnabled(true);

        btnSubmit.setEnabled(true);
        btnNext.setEnabled(false);

        progressBar.setProgress(currentQuestionIndex);
        tvProgressText.setText("Question " + (currentQuestionIndex + 1) + " of " + questionList.size());
    }

    private void checkAnswer(int selectedId) {
        answered = true;

        Question currentQuestion = questionList.get(currentQuestionIndex);
        int selectedIndex = -1;

        if (selectedId == R.id.rbOption1) selectedIndex = 0;
        else if (selectedId == R.id.rbOption2) selectedIndex = 1;
        else if (selectedId == R.id.rbOption3) selectedIndex = 2;
        else if (selectedId == R.id.rbOption4) selectedIndex = 3;

        RadioButton selectedButton = findViewById(selectedId);
        RadioButton correctButton = getRadioButtonByIndex(currentQuestion.getCorrectAnswerIndex());

        if (selectedIndex == currentQuestion.getCorrectAnswerIndex()) {
            score++;
            correctButton.setBackgroundColor(Color.parseColor("#4CAF50"));
            correctButton.setTextColor(Color.WHITE);
        } else {
            selectedButton.setBackgroundColor(Color.parseColor("#F44336"));
            selectedButton.setTextColor(Color.WHITE);

            correctButton.setBackgroundColor(Color.parseColor("#4CAF50"));
            correctButton.setTextColor(Color.WHITE);
        }

        setOptionsEnabled(false);
        btnSubmit.setEnabled(false);
        btnNext.setEnabled(true);

        progressBar.setProgress(currentQuestionIndex + 1);
        tvProgressText.setText("Completed: " + (currentQuestionIndex + 1) + "/" + questionList.size());
    }

    private RadioButton getRadioButtonByIndex(int index) {
        switch (index) {
            case 0:
                return rbOption1;
            case 1:
                return rbOption2;
            case 2:
                return rbOption3;
            default:
                return rbOption4;
        }
    }

    private void setOptionsEnabled(boolean enabled) {
        rbOption1.setEnabled(enabled);
        rbOption2.setEnabled(enabled);
        rbOption3.setEnabled(enabled);
        rbOption4.setEnabled(enabled);
    }

    private void resetOptionStyles() {
        RadioButton[] buttons = {rbOption1, rbOption2, rbOption3, rbOption4};

        for (RadioButton button : buttons) {
            button.setBackgroundResource(android.R.color.transparent);
            button.setTextColor(getResources().getColor(android.R.color.primary_text_light));
        }
    }
}
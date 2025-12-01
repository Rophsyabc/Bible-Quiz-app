package com.gransoar.biblequiz;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MinimalBibleQuiz extends Activity {
    
    private String[] questions = {
        "Who built the ark?",
        "How many days did God create the world?",
        "Who was swallowed by a great fish?",
        "What is the shortest verse in the Bible?",
        "How many apostles did Jesus choose?"
    };
    
    private String[][] options = {
        {"Moses", "Abraham", "Noah", "David"},
        {"5", "6", "7", "8"},
        {"Jonah", "Job", "Joshua", "Jeremiah"},
        {"Rejoice always", "Jesus wept", "God is love", "Pray continually"},
        {"10", "11", "12", "13"}
    };
    
    private int[] correctAnswers = {2, 1, 0, 1, 2}; // Index of correct answer
    
    private int currentQuestion = 0;
    private int score = 0;
    private TextView questionText;
    private Button[] optionButtons = new Button[4];
    private TextView scoreText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Create simple UI
        LinearLayout mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setBackgroundColor(Color.parseColor("#2c5282"));
        mainLayout.setPadding(30, 50, 30, 50);
        
        // Title
        TextView title = new TextView(this);
        title.setText("📖 BIBLE QUIZ - MINIMAL MODE");
        title.setTextColor(Color.WHITE);
        title.setTextSize(20);
        title.setGravity(android.view.Gravity.CENTER);
        title.setPadding(10, 20, 10, 30);
        
        // Score
        scoreText = new TextView(this);
        scoreText.setText("Score: 0/5");
        scoreText.setTextColor(Color.WHITE);
        scoreText.setTextSize(16);
        scoreText.setGravity(android.view.Gravity.CENTER);
        scoreText.setPadding(10, 10, 10, 20);
        
        // Question
        questionText = new TextView(this);
        questionText.setTextColor(Color.WHITE);
        questionText.setTextSize(18);
        questionText.setPadding(20, 20, 20, 30);
        
        // Option buttons
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new Button(this);
            optionButtons[i].setTextColor(Color.BLACK);
            optionButtons[i].setBackgroundColor(Color.parseColor("#d4af37"));
            optionButtons[i].setPadding(20, 15, 20, 15);
            optionButtons[i].setTextSize(14);
            
            final int answerIndex = i;
            optionButtons[i].setOnClickListener(v -> checkAnswer(answerIndex));
        }
        
        // Restart button
        Button restartBtn = new Button(this);
        restartBtn.setText("RESTART QUIZ");
        restartBtn.setTextColor(Color.WHITE);
        restartBtn.setBackgroundColor(Color.parseColor("#1a365d"));
        restartBtn.setPadding(20, 15, 20, 15);
        restartBtn.setOnClickListener(v -> restartQuiz());
        
        // Add all views
        mainLayout.addView(title);
        mainLayout.addView(scoreText);
        mainLayout.addView(questionText);
        for (Button btn : optionButtons) {
            mainLayout.addView(btn);
        }
        mainLayout.addView(restartBtn);
        
        setContentView(mainLayout);
        
        // Load first question
        loadQuestion();
        
        Toast.makeText(this, "Bible Quiz is working! ✅", Toast.LENGTH_LONG).show();
    }
    
    private void loadQuestion() {
        if (currentQuestion < questions.length) {
            questionText.setText("Question " + (currentQuestion + 1) + ": " + questions[currentQuestion]);
            for (int i = 0; i < 4; i++) {
                optionButtons[i].setText(options[currentQuestion][i]);
                optionButtons[i].setEnabled(true);
                optionButtons[i].setBackgroundColor(Color.parseColor("#d4af37"));
            }
        } else {
            showFinalScore();
        }
    }
    
    private void checkAnswer(int selectedAnswer) {
        // Disable all buttons
        for (Button btn : optionButtons) {
            btn.setEnabled(false);
        }
        
        if (selectedAnswer == correctAnswers[currentQuestion]) {
            score++;
            optionButtons[selectedAnswer].setBackgroundColor(Color.GREEN);
            Toast.makeText(this, "Correct! ✅", Toast.LENGTH_SHORT).show();
        } else {
            optionButtons[selectedAnswer].setBackgroundColor(Color.RED);
            optionButtons[correctAnswers[currentQuestion]].setBackgroundColor(Color.GREEN);
            Toast.makeText(this, "Wrong! The correct answer was: " + 
                options[currentQuestion][correctAnswers[currentQuestion]], Toast.LENGTH_LONG).show();
        }
        
        scoreText.setText("Score: " + score + "/5");
        
        // Move to next question after delay
        questionText.postDelayed(() -> {
            currentQuestion++;
            loadQuestion();
        }, 2000);
    }
    
    private void showFinalScore() {
        questionText.setText("🎉 QUIZ COMPLETE!\n\nFinal Score: " + score + "/5\n\n" +
            getScoreMessage(score));
        
        for (Button btn : optionButtons) {
            btn.setVisibility(android.view.View.GONE);
        }
        
        // Save high score
        SharedPreferences prefs = getSharedPreferences("BibleQuiz", MODE_PRIVATE);
        int highScore = prefs.getInt("high_score", 0);
        if (score > highScore) {
            prefs.edit().putInt("high_score", score).apply();
            Toast.makeText(this, "NEW HIGH SCORE! 🏆", Toast.LENGTH_LONG).show();
        }
    }
    
    private java.lang.String getScoreMessage(int score) {
        switch (score) {
            case 5: return "Perfect! You know your Bible! 🌟";
            case 4: return "Excellent! Great Bible knowledge! 📚";
            case 3: return "Good job! Keep studying! 👍";
            case 2: return "Not bad! Room for improvement! 📖";
            case 1: return "Keep trying! Practice makes perfect! 💪";
            default: return "Don't give up! Every expert was once a beginner! 🙏";
        }
    }
    
    private void restartQuiz() {
        currentQuestion = 0;
        score = 0;
        scoreText.setText("Score: 0/5");
        
        for (Button btn : optionButtons) {
            btn.setVisibility(android.view.View.VISIBLE);
        }
        
        loadQuestion();
    }
}
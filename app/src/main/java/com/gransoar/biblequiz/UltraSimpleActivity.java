package com.gransoar.biblequiz;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class UltraSimpleActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Create the most basic possible UI programmatically
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setBackgroundColor(Color.BLUE);
        
        // Title
        TextView title = new TextView(this);
        title.setText("Bible Quiz - Ultra Simple Mode");
        title.setTextColor(Color.WHITE);
        title.setTextSize(24);
        title.setPadding(20, 100, 20, 50);
        
        // Status
        TextView status = new TextView(this);
        status.setText("If you can see this, the app is working!\nThis is the most basic mode possible.");
        status.setTextColor(Color.WHITE);
        status.setTextSize(16);
        status.setPadding(20, 20, 20, 50);
        
        // Start button
        Button startBtn = new Button(this);
        startBtn.setText("START BIBLE QUIZ");
        startBtn.setTextSize(18);
        startBtn.setPadding(30, 20, 30, 20);
        
        // Add all views
        layout.addView(title);
        layout.addView(status);
        layout.addView(startBtn);
        
        // Simple click listener
        startBtn.setOnClickListener(v -> {
            // Try to start quiz, but handle any errors
            try {
                Intent intent = new Intent(this, MinimalBibleQuiz.class);
                startActivity(intent);
            } catch (Exception e) {
                // If MainActivity fails, show error
                status.setText("MainActivity error: " + e.getMessage() + "\nBut the app core is working!");
            }
        });
        
        setContentView(layout);
    }
}
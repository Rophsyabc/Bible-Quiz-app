package com.gransoar.biblequiz;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CrashProofActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            // Create a simple programmatic layout to avoid any XML issues
            LinearLayout mainLayout = new LinearLayout(this);
            mainLayout.setOrientation(LinearLayout.VERTICAL);
            mainLayout.setBackgroundColor(Color.parseColor("#2c5282"));
            mainLayout.setPadding(50, 150, 50, 150);
            
            // Title
            TextView title = new TextView(this);
            title.setText("📖 Bible Quiz");
            title.setTextColor(Color.WHITE);
            title.setTextSize(32);
            title.setGravity(android.view.Gravity.CENTER);
            title.setPadding(20, 40, 20, 40);
            
            // Start button
            Button startButton = new Button(this);
            startButton.setText("START QUIZ");
            startButton.setTextColor(Color.WHITE);
            startButton.setBackgroundColor(Color.parseColor("#d4af37"));
            startButton.setTextSize(20);
            startButton.setPadding(40, 30, 40, 30);
            
            // Version info
            TextView versionText = new TextView(this);
            versionText.setText("Crash-Proof Mode\nIf you see this, the app is working!");
            versionText.setTextColor(Color.WHITE);
            versionText.setTextSize(14);
            versionText.setGravity(android.view.Gravity.CENTER);
            versionText.setPadding(20, 40, 20, 20);
            
            // Add views to layout
            mainLayout.addView(title);
            mainLayout.addView(startButton);
            mainLayout.addView(versionText);
            
            // Set click listener
            startButton.setOnClickListener(v -> {
                try {
                    Intent intent = new Intent(this, MinimalBibleQuiz.class);
                    startActivity(intent);
                } catch (Exception e) {
                    Toast.makeText(this, "Starting simple mode: " + e.getMessage(), Toast.LENGTH_LONG).show();
                }
            });
            
            setContentView(mainLayout);
            
            Toast.makeText(this, "Bible Quiz loaded successfully!", Toast.LENGTH_SHORT).show();
            
        } catch (Exception e) {
            // If even this fails, show a minimal error message
            TextView errorText = new TextView(this);
            errorText.setText("Critical Error: " + e.getMessage() + "\n\nPlease check app permissions and try again.");
            errorText.setTextColor(Color.RED);
            errorText.setTextSize(16);
            errorText.setPadding(30, 100, 30, 100);
            setContentView(errorText);
        }
    }
}
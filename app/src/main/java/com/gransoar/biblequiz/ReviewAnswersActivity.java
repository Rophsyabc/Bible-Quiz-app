package com.gransoar.biblequiz;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import java.util.ArrayList;

public class ReviewAnswersActivity extends AppCompatActivity {
    
    private LinearLayout reviewContainer;
    private Button backButton;
    private TextView titleText;
    private ArrayList<String> reviewData;
    private SoundManager soundManager;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // Create layout programmatically
        ScrollView scrollView = new ScrollView(this);
        scrollView.setBackgroundColor(Color.parseColor("#667eea"));
        scrollView.setPadding(32, 32, 32, 32);
        
        LinearLayout mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        
        // Title
        titleText = new TextView(this);
        titleText.setText("📝 Review Your Answers");
        titleText.setTextSize(24);
        titleText.setTextColor(Color.WHITE);
        titleText.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        titleParams.setMargins(0, 0, 0, 40);
        titleText.setLayoutParams(titleParams);
        mainLayout.addView(titleText);
        
        // Review container
        reviewContainer = new LinearLayout(this);
        reviewContainer.setOrientation(LinearLayout.VERTICAL);
        mainLayout.addView(reviewContainer);
        
        // Back button
        backButton = new Button(this);
        backButton.setText("Back to Results");
        backButton.setTextSize(18);
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        buttonParams.setMargins(0, 40, 0, 0);
        backButton.setLayoutParams(buttonParams);
        mainLayout.addView(backButton);
        
        scrollView.addView(mainLayout);
        setContentView(scrollView);
        
        soundManager = SoundManager.getInstance(this);
        
        // Get review data
        reviewData = getIntent().getStringArrayListExtra("reviewData");
        
        if (reviewData != null) {
            displayReview();
        }
        
        backButton.setOnClickListener(v -> {
            soundManager.playClickSound();
            finish();
        });
    }
    
    private void displayReview() {
        int questionNum = 1;
        
        for (String data : reviewData) {
            String[] parts = data.split("\\|\\|\\|");
            if (parts.length >= 4) {
                String question = parts[0];
                String userAnswer = parts[1];
                String correctAnswer = parts[2];
                boolean isCorrect = parts[3].equals("1");
                
                addReviewCard(questionNum, question, userAnswer, correctAnswer, isCorrect);
                questionNum++;
            }
        }
    }
    
    private void addReviewCard(int num, String question, String userAnswer, 
                                String correctAnswer, boolean isCorrect) {
        CardView card = new CardView(this);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(0, 0, 0, 24);
        card.setLayoutParams(cardParams);
        card.setRadius(16);
        card.setCardElevation(8);
        card.setContentPadding(24, 24, 24, 24);
        
        if (isCorrect) {
            card.setCardBackgroundColor(Color.parseColor("#E8F5E9")); // Light green
        } else {
            card.setCardBackgroundColor(Color.parseColor("#FFEBEE")); // Light red
        }
        
        LinearLayout cardContent = new LinearLayout(this);
        cardContent.setOrientation(LinearLayout.VERTICAL);
        
        // Question number and status
        TextView headerText = new TextView(this);
        headerText.setText("Question " + num + " " + (isCorrect ? "✓" : "✗"));
        headerText.setTextSize(18);
        headerText.setTextColor(isCorrect ? Color.parseColor("#4CAF50") : Color.parseColor("#F44336"));
        headerText.setTypeface(null, android.graphics.Typeface.BOLD);
        LinearLayout.LayoutParams headerParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        headerParams.setMargins(0, 0, 0, 16);
        headerText.setLayoutParams(headerParams);
        cardContent.addView(headerText);
        
        // Question text
        TextView questionText = new TextView(this);
        questionText.setText(question);
        questionText.setTextSize(16);
        questionText.setTextColor(Color.parseColor("#212121"));
        LinearLayout.LayoutParams questionParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        questionParams.setMargins(0, 0, 0, 16);
        questionText.setLayoutParams(questionParams);
        cardContent.addView(questionText);
        
        // User answer
        TextView userAnswerText = new TextView(this);
        userAnswerText.setText("Your Answer: " + userAnswer);
        userAnswerText.setTextSize(15);
        userAnswerText.setTextColor(isCorrect ? Color.parseColor("#4CAF50") : Color.parseColor("#F44336"));
        LinearLayout.LayoutParams userParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        userParams.setMargins(0, 0, 0, 8);
        userAnswerText.setLayoutParams(userParams);
        cardContent.addView(userAnswerText);
        
        // Correct answer (if wrong)
        if (!isCorrect) {
            TextView correctAnswerText = new TextView(this);
            correctAnswerText.setText("Correct Answer: " + correctAnswer);
            correctAnswerText.setTextSize(15);
            correctAnswerText.setTextColor(Color.parseColor("#4CAF50"));
            correctAnswerText.setTypeface(null, android.graphics.Typeface.BOLD);
            cardContent.addView(correctAnswerText);
        }
        
        card.addView(cardContent);
        reviewContainer.addView(card);
    }
}

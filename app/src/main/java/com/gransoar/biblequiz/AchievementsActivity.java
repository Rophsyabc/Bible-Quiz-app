package com.gransoar.biblequiz;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.List;

public class AchievementsActivity extends AppCompatActivity {

    private TextView progressText;
    private TextView percentageText;
    private ProgressBar overallProgressBar;
    private LinearLayout achievementsContainer;
    private Button backButton;
    
    private AchievementManager achievementManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_achievements);
        
        // Initialize views
        progressText = findViewById(R.id.progressText);
        percentageText = findViewById(R.id.percentageText);
        overallProgressBar = findViewById(R.id.overallProgressBar);
        achievementsContainer = findViewById(R.id.achievementsContainer);
        backButton = findViewById(R.id.backButton);
        
        // Initialize achievement manager
        achievementManager = AchievementManager.getInstance(this);
        
        // Setup back button
        backButton.setOnClickListener(v -> finish());
        
        // Load and display achievements
        displayAchievements();
    }
    
    private void displayAchievements() {
        List<Achievement> achievements = achievementManager.getAllAchievements();
        int unlockedCount = achievementManager.getUnlockedCount();
        int totalCount = achievementManager.getTotalCount();
        
        // Update progress
        progressText.setText(unlockedCount + " / " + totalCount + " Unlocked");
        int percentage = totalCount > 0 ? (unlockedCount * 100) / totalCount : 0;
        percentageText.setText(percentage + "% Complete");
        overallProgressBar.setProgress(percentage);
        
        // Display each achievement
        achievementsContainer.removeAllViews();
        for (Achievement achievement : achievements) {
            achievementsContainer.addView(createAchievementCard(achievement));
        }
    }
    
    private View createAchievementCard(Achievement achievement) {
        // Create card
        CardView card = new CardView(this);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(0, 0, 0, 24);
        card.setLayoutParams(cardParams);
        card.setRadius(16 * getResources().getDisplayMetrics().density);
        card.setCardElevation(4 * getResources().getDisplayMetrics().density);
        card.setCardBackgroundColor(achievement.isUnlocked() ? Color.WHITE : Color.parseColor("#F5F5F5"));
        
        // Container layout
        LinearLayout container = new LinearLayout(this);
        container.setOrientation(LinearLayout.HORIZONTAL);
        container.setPadding(
            (int)(20 * getResources().getDisplayMetrics().density),
            (int)(20 * getResources().getDisplayMetrics().density),
            (int)(20 * getResources().getDisplayMetrics().density),
            (int)(20 * getResources().getDisplayMetrics().density)
        );
        container.setGravity(Gravity.CENTER_VERTICAL);
        
        // Icon
        TextView icon = new TextView(this);
        LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(
            (int)(48 * getResources().getDisplayMetrics().density),
            (int)(48 * getResources().getDisplayMetrics().density)
        );
        iconParams.setMargins(0, 0, (int)(16 * getResources().getDisplayMetrics().density), 0);
        icon.setLayoutParams(iconParams);
        icon.setText(achievement.getIcon());
        icon.setTextSize(32);
        icon.setGravity(Gravity.CENTER);
        if (!achievement.isUnlocked()) {
            icon.setAlpha(0.3f);
        }
        container.addView(icon);
        
        // Text container
        LinearLayout textContainer = new LinearLayout(this);
        LinearLayout.LayoutParams textParams = new LinearLayout.LayoutParams(
            0,
            LinearLayout.LayoutParams.WRAP_CONTENT,
            1f
        );
        textContainer.setLayoutParams(textParams);
        textContainer.setOrientation(LinearLayout.VERTICAL);
        
        // Title
        TextView title = new TextView(this);
        title.setText(achievement.getTitle());
        title.setTextSize(16);
        title.setTextColor(achievement.isUnlocked() ? Color.parseColor("#2c5282") : Color.parseColor("#999999"));
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        textContainer.addView(title);
        
        // Description
        TextView description = new TextView(this);
        description.setText(achievement.getDescription());
        description.setTextSize(14);
        description.setTextColor(Color.parseColor("#666666"));
        LinearLayout.LayoutParams descParams = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.WRAP_CONTENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        descParams.setMargins(0, (int)(4 * getResources().getDisplayMetrics().density), 0, 0);
        description.setLayoutParams(descParams);
        textContainer.addView(description);
        
        // Progress bar for locked achievements
        if (!achievement.isUnlocked() && achievement.getCurrentProgress() > 0) {
            ProgressBar progressBar = new ProgressBar(this, null, android.R.attr.progressBarStyleHorizontal);
            LinearLayout.LayoutParams progressParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                (int)(8 * getResources().getDisplayMetrics().density)
            );
            progressParams.setMargins(0, (int)(8 * getResources().getDisplayMetrics().density), 0, 0);
            progressBar.setLayoutParams(progressParams);
            progressBar.setMax(100);
            progressBar.setProgress(achievement.getProgressPercentage());
            textContainer.addView(progressBar);
            
            // Progress text
            TextView progressText = new TextView(this);
            progressText.setText(achievement.getCurrentProgress() + " / " + achievement.getTargetValue());
            progressText.setTextSize(12);
            progressText.setTextColor(Color.parseColor("#999999"));
            LinearLayout.LayoutParams progressTextParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            );
            progressTextParams.setMargins(0, (int)(4 * getResources().getDisplayMetrics().density), 0, 0);
            progressText.setLayoutParams(progressTextParams);
            textContainer.addView(progressText);
        }
        
        container.addView(textContainer);
        
        // Status indicator
        if (achievement.isUnlocked()) {
            TextView status = new TextView(this);
            status.setText("✓");
            status.setTextSize(24);
            status.setTextColor(Color.parseColor("#4CAF50"));
            status.setTypeface(null, android.graphics.Typeface.BOLD);
            container.addView(status);
        }
        
        card.addView(container);
        return card;
    }
}

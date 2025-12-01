package com.gransoar.biblequiz;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;

public class ResultActivity extends AppCompatActivity {

    private TextView resultTitle, scoreText, percentageText, performanceText;
    private TextView categoryText, detailsText;
    private CardView resultCard, statsCard;
    private Button homeButton, retryButton, shareButton, reviewButton;
    private AdView bannerAd;
    private InterstitialAd interstitialAd;
    
    private int score, totalQuestions;
    private String category;
    private SharedPreferences prefs;
    private MediaPlayer celebrationSound, applauseSound;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);
        
        // Get data from intent
        score = getIntent().getIntExtra("score", 0);
        totalQuestions = getIntent().getIntExtra("totalQuestions", 10);
        category = getIntent().getStringExtra("category");
        
        // Track achievements
        trackAchievements();
        
        prefs = getSharedPreferences("BibleQuizPrefs", MODE_PRIVATE);
        
        initializeUI();
        initializeAds();
        setupSounds();
        displayResults();
        setupClickListeners();
        
        // Animate entrance
        animateResults();
    }

    private void initializeUI() {
        resultTitle = findViewById(R.id.resultTitle);
        scoreText = findViewById(R.id.scoreText);
        percentageText = findViewById(R.id.percentageText);
        performanceText = findViewById(R.id.performanceText);
        categoryText = findViewById(R.id.categoryText);
        detailsText = findViewById(R.id.detailsText);
        
        resultCard = findViewById(R.id.resultCard);
        statsCard = findViewById(R.id.statsCard);
        
        homeButton = findViewById(R.id.homeButton);
        retryButton = findViewById(R.id.retryButton);
        shareButton = findViewById(R.id.shareButton);
        
        // Check if review button exists in layout (optional button)
        try {
            int reviewButtonId = getResources().getIdentifier("reviewButton", "id", getPackageName());
            if (reviewButtonId != 0) {
                reviewButton = findViewById(reviewButtonId);
                if (reviewButton != null && getIntent().getBooleanExtra("showReview", false)) {
                    reviewButton.setVisibility(View.VISIBLE);
                }
            }
        } catch (Exception e) {
            // Review button not in layout, continue without it
        }
        
        bannerAd = findViewById(R.id.adView);
    }

    private void initializeAds() {
        MobileAds.initialize(this, initializationStatus -> {
            loadBannerAd();
            loadInterstitialAd();
        });
    }

    private void loadBannerAd() {
        AdRequest adRequest = new AdRequest.Builder().build();
        bannerAd.loadAd(adRequest);
    }

    private void loadInterstitialAd() {
        AdRequest adRequest = new AdRequest.Builder().build();
        InterstitialAd.load(this, "ca-app-pub-3940256099942544/1033173712", adRequest,
            new InterstitialAdLoadCallback() {
                @Override
                public void onAdLoaded(InterstitialAd ad) {
                    interstitialAd = ad;
                }
                
                @Override
                public void onAdFailedToLoad(LoadAdError loadAdError) {
                    interstitialAd = null;
                }
            });
    }

    private void setupSounds() {
        try {
            // TODO: Add custom sound files to res/raw folder
            celebrationSound = null; // MediaPlayer.create(this, R.raw.celebration_sound);
            applauseSound = null; // MediaPlayer.create(this, R.raw.applause_sound);
        } catch (Exception e) {
            // Handle gracefully
        }
    }

    private void displayResults() {
        // Calculate percentage
        float percentage = (float) score / (totalQuestions * 60) * 100; // Assuming max 60 points per question
        
        // Set basic info
        scoreText.setText(String.valueOf(score));
        percentageText.setText(String.format("%.1f%%", percentage));
        categoryText.setText(category);
        
        // Determine performance level and message
        String performanceLevel = getPerformanceLevel(percentage);
        String performanceMessage = getPerformanceMessage(percentage);
        String performanceEmoji = getPerformanceEmoji(percentage);
        
        resultTitle.setText(performanceEmoji + " " + performanceLevel);
        performanceText.setText(performanceMessage);
        
        // Set details
        int correctAnswers = Math.round(score / 40f); // Estimate based on average score per question
        detailsText.setText(String.format(
            "Correct Answers: %d/%d\nTime Bonus: Included\nCategory: %s", 
            correctAnswers, totalQuestions, category
        ));
        
        // Set card colors based on performance
        setCardColors(percentage);
        
        // Check for new high score
        checkHighScore();
        
        // Play celebration sound
        if (percentage >= 70) {
            playSound(celebrationSound);
        } else if (percentage >= 50) {
            playSound(applauseSound);
        }
    }

    private String getPerformanceLevel(float percentage) {
        if (percentage >= 90) return "EXCELLENT!";
        else if (percentage >= 80) return "GREAT JOB!";
        else if (percentage >= 70) return "WELL DONE!";
        else if (percentage >= 60) return "GOOD EFFORT!";
        else if (percentage >= 50) return "KEEP TRYING!";
        else return "PRACTICE MORE!";
    }

    private String getPerformanceMessage(float percentage) {
        if (percentage >= 90) return "Outstanding Bible knowledge! You're truly blessed with wisdom! 🌟";
        else if (percentage >= 80) return "Impressive! Your Bible study is paying off! 📚";
        else if (percentage >= 70) return "Good work! Keep reading and learning! 👍";
        else if (percentage >= 60) return "Not bad! There's room for growth in God's Word! 📖";
        else if (percentage >= 50) return "Keep studying! Every expert was once a beginner! 💪";
        else return "Don't give up! Seek and you shall find wisdom! 🙏";
    }

    private String getPerformanceEmoji(float percentage) {
        if (percentage >= 90) return "🏆";
        else if (percentage >= 80) return "🥇";
        else if (percentage >= 70) return "🥈";
        else if (percentage >= 60) return "🥉";
        else if (percentage >= 50) return "📚";
        else return "💪";
    }

    private void setCardColors(float percentage) {
        int cardColor, textColor;
        
        if (percentage >= 80) {
            cardColor = Color.parseColor("#4CAF50"); // Green
            textColor = Color.WHITE;
        } else if (percentage >= 60) {
            cardColor = Color.parseColor("#FF9800"); // Orange
            textColor = Color.WHITE;
        } else {
            cardColor = Color.parseColor("#2196F3"); // Blue
            textColor = Color.WHITE;
        }
        
        resultCard.setCardBackgroundColor(cardColor);
        resultTitle.setTextColor(textColor);
        scoreText.setTextColor(textColor);
        percentageText.setTextColor(textColor);
    }

    private void checkHighScore() {
        int previousBest = prefs.getInt("high_score_" + category.replace(" ", "_"), 0);
        
        if (score > previousBest) {
            prefs.edit().putInt("high_score_" + category.replace(" ", "_"), score).apply();
            
            // Show new high score animation
            TextView newHighScore = new TextView(this);
            newHighScore.setText("🎉 NEW HIGH SCORE! 🎉");
            newHighScore.setTextColor(Color.parseColor("#FFD700"));
            newHighScore.setTextSize(16);
            newHighScore.setTextAlignment(View.TEXT_ALIGNMENT_CENTER);
            
            ((LinearLayout) resultCard.getParent()).addView(newHighScore, 1);
            
            // Animate
            ScaleAnimation scaleAnim = new ScaleAnimation(
                0f, 1.2f, 0f, 1.2f,
                Animation.RELATIVE_TO_SELF, 0.5f,
                Animation.RELATIVE_TO_SELF, 0.5f
            );
            scaleAnim.setDuration(1000);
            scaleAnim.setRepeatMode(Animation.REVERSE);
            scaleAnim.setRepeatCount(3);
            newHighScore.startAnimation(scaleAnim);
            
            Toast.makeText(this, "🏆 Congratulations! New High Score!", Toast.LENGTH_LONG).show();
        }
    }

    private void setupClickListeners() {
        homeButton.setOnClickListener(v -> {
            // Show ad before going home
            if (interstitialAd != null) {
                interstitialAd.show(this);
                interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                    @Override
                    public void onAdDismissedFullScreenContent() {
                        goHome();
                    }
                });
            } else {
                goHome();
            }
        });
        
        retryButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra("category", category);
            startActivity(intent);
            finish();
        });
        
        shareButton.setOnClickListener(v -> shareResults());
        
        // Review button
        if (reviewButton != null) {
            reviewButton.setOnClickListener(v -> {
                Intent intent = new Intent(this, ReviewAnswersActivity.class);
                intent.putStringArrayListExtra("reviewData", getIntent().getStringArrayListExtra("reviewData"));
                startActivity(intent);
            });
        }
    }

    private void goHome() {
        Intent intent = new Intent(this, HomeActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }

    private void shareResults() {
        float percentage = (float) score / (totalQuestions * 60) * 100;
        String shareText = String.format(
            "🎉 I just scored %d points (%.1f%%) in the %s Bible Quiz! 📖✨\n\n" +
            "Test your Biblical knowledge too! #BibleQuiz #Faith #Knowledge",
            score, percentage, category
        );
        
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
        startActivity(Intent.createChooser(shareIntent, "Share your results"));
    }
    
    private void trackAchievements() {
        GameStatsManager statsManager = GameStatsManager.getInstance(this);
        AchievementManager achievementManager = AchievementManager.getInstance(this);
        
        int gamesPlayed = statsManager.getTotalGames();
        int perfectScores = statsManager.getPerfectScores();
        int currentStreak = statsManager.getCurrentStreak();
        int totalScore = statsManager.getTotalScore();
        float accuracy = statsManager.getAccuracy();
        int quizDuration = getIntent().getIntExtra("quizDuration", 0);
        
        achievementManager.trackCategoryCompletion(category);
        int completedCategories = achievementManager.getCompletedCategoriesCount();
        
        achievementManager.checkAchievements(
            gamesPlayed, perfectScores, currentStreak, score, 
            totalScore, accuracy, completedCategories, quizDuration
        );
        
        // Track daily challenge completion
        boolean isDailyChallenge = getIntent().getBooleanExtra("isDailyChallenge", false);
        if (isDailyChallenge) {
            DailyChallengeManager dailyChallengeManager = DailyChallengeManager.getInstance(this);
            dailyChallengeManager.completeDailyChallenge(score);
        }
    }

    private void animateResults() {
        // Initial state
        resultCard.setAlpha(0f);
        statsCard.setAlpha(0f);
        resultCard.setScaleX(0.5f);
        resultCard.setScaleY(0.5f);
        
        // Animate entrance
        resultCard.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(800)
            .start();
            
        statsCard.animate()
            .alpha(1f)
            .setDuration(1000)
            .setStartDelay(400)
            .start();
        
        // Bounce animation for score
        scoreText.animate()
            .scaleX(1.2f)
            .scaleY(1.2f)
            .setDuration(300)
            .withEndAction(() -> 
                scoreText.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(200)
                    .start()
            )
            .setStartDelay(1000)
            .start();
    }

    private void playSound(MediaPlayer sound) {
        if (sound != null && prefs.getBoolean("sound_enabled", true)) {
            try {
                sound.start();
            } catch (Exception e) {
                // Handle gracefully
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (celebrationSound != null) celebrationSound.release();
        if (applauseSound != null) applauseSound.release();
    }
}
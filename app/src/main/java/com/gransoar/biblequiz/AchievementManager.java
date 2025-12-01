package com.gransoar.biblequiz;

import android.content.Context;
import android.content.SharedPreferences;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

public class AchievementManager {
    private static AchievementManager instance;
    private SharedPreferences prefs;
    private Context context;
    private List<Achievement> achievements;
    
    private AchievementManager(Context context) {
        this.context = context.getApplicationContext();
        this.prefs = context.getSharedPreferences("BibleQuizAchievements", Context.MODE_PRIVATE);
        initializeAchievements();
    }
    
    public static synchronized AchievementManager getInstance(Context context) {
        if (instance == null) {
            instance = new AchievementManager(context);
        }
        return instance;
    }
    
    private void initializeAchievements() {
        achievements = new ArrayList<>();
        
        // First Steps
        achievements.add(new Achievement(
            "first_quiz", 
            "First Steps", 
            "Complete your first quiz", 
            "🎯", 
            1
        ));
        
        // Quiz Completions
        achievements.add(new Achievement(
            "quiz_10", 
            "Getting Started", 
            "Complete 10 quizzes", 
            "📚", 
            10
        ));
        
        achievements.add(new Achievement(
            "quiz_50", 
            "Bible Student", 
            "Complete 50 quizzes", 
            "📖", 
            50
        ));
        
        achievements.add(new Achievement(
            "quiz_100", 
            "Bible Scholar", 
            "Complete 100 quizzes", 
            "🎓", 
            100
        ));
        
        // Perfect Scores
        achievements.add(new Achievement(
            "perfect_1", 
            "Perfectionist", 
            "Get 1 perfect score", 
            "⭐", 
            1
        ));
        
        achievements.add(new Achievement(
            "perfect_5", 
            "Master", 
            "Get 5 perfect scores", 
            "🌟", 
            5
        ));
        
        achievements.add(new Achievement(
            "perfect_10", 
            "Flawless", 
            "Get 10 perfect scores", 
            "✨", 
            10
        ));
        
        // Win Streaks
        achievements.add(new Achievement(
            "streak_3", 
            "On Fire", 
            "Win 3 quizzes in a row", 
            "🔥", 
            3
        ));
        
        achievements.add(new Achievement(
            "streak_5", 
            "Unstoppable", 
            "Win 5 quizzes in a row", 
            "⚡", 
            5
        ));
        
        achievements.add(new Achievement(
            "streak_10", 
            "Legendary", 
            "Win 10 quizzes in a row", 
            "👑", 
            10
        ));
        
        // High Scores
        achievements.add(new Achievement(
            "score_500", 
            "High Scorer", 
            "Reach 500 points in one quiz", 
            "💯", 
            500
        ));
        
        achievements.add(new Achievement(
            "score_800", 
            "Expert", 
            "Reach 800 points in one quiz", 
            "🏆", 
            800
        ));
        
        // Total Points
        achievements.add(new Achievement(
            "total_5000", 
            "Point Collector", 
            "Earn 5000 total points", 
            "💰", 
            5000
        ));
        
        achievements.add(new Achievement(
            "total_10000", 
            "Point Master", 
            "Earn 10000 total points", 
            "💎", 
            10000
        ));
        
        // Category Mastery
        achievements.add(new Achievement(
            "all_categories", 
            "Explorer", 
            "Complete at least one quiz in every category", 
            "🗺️", 
            12
        ));
        
        // Accuracy
        achievements.add(new Achievement(
            "accuracy_90", 
            "Sharp Mind", 
            "Maintain 90% accuracy over 10 games", 
            "🎯", 
            90
        ));
        
        // Speed
        achievements.add(new Achievement(
            "speed_demon", 
            "Speed Demon", 
            "Complete a quiz in under 2 minutes", 
            "⚡", 
            120
        ));
        
        // Load saved progress
        loadAchievementProgress();
    }
    
    private void loadAchievementProgress() {
        for (Achievement achievement : achievements) {
            boolean unlocked = prefs.getBoolean(achievement.getId() + "_unlocked", false);
            int progress = prefs.getInt(achievement.getId() + "_progress", 0);
            achievement.setUnlocked(unlocked);
            achievement.setCurrentProgress(progress);
        }
    }
    
    private void saveAchievementProgress(Achievement achievement) {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean(achievement.getId() + "_unlocked", achievement.isUnlocked());
        editor.putInt(achievement.getId() + "_progress", achievement.getCurrentProgress());
        editor.apply();
    }
    
    public List<Achievement> getAllAchievements() {
        return new ArrayList<>(achievements);
    }
    
    public List<Achievement> getUnlockedAchievements() {
        List<Achievement> unlocked = new ArrayList<>();
        for (Achievement achievement : achievements) {
            if (achievement.isUnlocked()) {
                unlocked.add(achievement);
            }
        }
        return unlocked;
    }
    
    public int getUnlockedCount() {
        return getUnlockedAchievements().size();
    }
    
    public int getTotalCount() {
        return achievements.size();
    }
    
    // Check achievements after each game
    public void checkAchievements(int gamesPlayed, int perfectScores, int currentStreak, 
                                   int score, int totalScore, float accuracy, 
                                   int completedCategories, int quizDuration) {
        checkAndUnlock("first_quiz", gamesPlayed, "Congratulations! First quiz completed! 🎯");
        checkAndUnlock("quiz_10", gamesPlayed, "10 quizzes completed! 📚");
        checkAndUnlock("quiz_50", gamesPlayed, "50 quizzes! You're a Bible Student! 📖");
        checkAndUnlock("quiz_100", gamesPlayed, "100 quizzes! Bible Scholar unlocked! 🎓");
        
        checkAndUnlock("perfect_1", perfectScores, "Perfect score! ⭐");
        checkAndUnlock("perfect_5", perfectScores, "5 perfect scores! Master! 🌟");
        checkAndUnlock("perfect_10", perfectScores, "10 perfect scores! Flawless! ✨");
        
        checkAndUnlock("streak_3", currentStreak, "3-game win streak! 🔥");
        checkAndUnlock("streak_5", currentStreak, "5-game win streak! Unstoppable! ⚡");
        checkAndUnlock("streak_10", currentStreak, "10-game win streak! Legendary! 👑");
        
        checkAndUnlock("score_500", score, "500+ points in one quiz! 💯");
        checkAndUnlock("score_800", score, "800+ points! Expert! 🏆");
        
        checkAndUnlock("total_5000", totalScore, "5000 total points! 💰");
        checkAndUnlock("total_10000", totalScore, "10000 total points! 💎");
        
        checkAndUnlock("all_categories", completedCategories, "All categories explored! 🗺️");
        
        if (gamesPlayed >= 10) {
            checkAndUnlock("accuracy_90", (int)accuracy, "90% accuracy! Sharp Mind! 🎯");
        }
        
        if (quizDuration > 0 && quizDuration <= 120) {
            checkAndUnlock("speed_demon", 120 - quizDuration, "Completed in under 2 minutes! Speed Demon! ⚡");
        }
    }
    
    private void checkAndUnlock(String achievementId, int currentValue, String message) {
        Achievement achievement = findAchievementById(achievementId);
        if (achievement != null && !achievement.isUnlocked()) {
            achievement.setCurrentProgress(currentValue);
            
            if (currentValue >= achievement.getTargetValue()) {
                achievement.setUnlocked(true);
                saveAchievementProgress(achievement);
                showAchievementUnlocked(achievement, message);
            } else {
                saveAchievementProgress(achievement);
            }
        }
    }
    
    private Achievement findAchievementById(String id) {
        for (Achievement achievement : achievements) {
            if (achievement.getId().equals(id)) {
                return achievement;
            }
        }
        return null;
    }
    
    private void showAchievementUnlocked(Achievement achievement, String message) {
        Toast.makeText(context, 
            achievement.getIcon() + " Achievement Unlocked!\n" + message, 
            Toast.LENGTH_LONG).show();
    }
    
    public void trackCategoryCompletion(String category) {
        String key = "category_" + category + "_completed";
        if (!prefs.getBoolean(key, false)) {
            prefs.edit().putBoolean(key, true).apply();
        }
    }
    
    public int getCompletedCategoriesCount() {
        int count = 0;
        String[] categories = {"genesis", "exodus", "psalms", "proverbs", "kings", 
                               "matthew", "john", "acts", "romans", "corinthians", 
                               "revelation", "prophecy"};
        for (String category : categories) {
            if (prefs.getBoolean("category_" + category + "_completed", false)) {
                count++;
            }
        }
        return count;
    }
}

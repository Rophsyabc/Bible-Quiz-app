package com.gransoar.biblequiz;

import android.content.Context;
import android.content.SharedPreferences;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Random;

public class DailyChallengeManager {
    private static DailyChallengeManager instance;
    private SharedPreferences prefs;
    private static final String PREFS_NAME = "DailyChallengePrefs";
    private static final String LAST_CHALLENGE_DATE = "last_challenge_date";
    private static final String CHALLENGE_COMPLETED = "challenge_completed";
    private static final String CHALLENGE_CATEGORY = "challenge_category";
    private static final String CHALLENGE_DIFFICULTY = "challenge_difficulty";
    private static final String CHALLENGE_SCORE = "challenge_score";
    private static final String TOTAL_CHALLENGES = "total_challenges";
    private static final String CHALLENGE_STREAK = "challenge_streak";
    private static final String BEST_STREAK = "best_streak";
    
    private String[] categories = {"genesis", "exodus", "psalms", "proverbs", "kings", 
                                   "matthew", "john", "acts", "romans", "corinthians", 
                                   "revelation", "prophecy"};
    private String[] difficulties = {"Easy", "Medium", "Hard"};
    
    private DailyChallengeManager(Context context) {
        prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }
    
    public static synchronized DailyChallengeManager getInstance(Context context) {
        if (instance == null) {
            instance = new DailyChallengeManager(context);
        }
        return instance;
    }
    
    public boolean isDailyChallengeAvailable() {
        String today = getTodayDate();
        String lastDate = prefs.getString(LAST_CHALLENGE_DATE, "");
        return !today.equals(lastDate);
    }
    
    public boolean isDailyChallengeCompleted() {
        String today = getTodayDate();
        String lastDate = prefs.getString(LAST_CHALLENGE_DATE, "");
        boolean completed = prefs.getBoolean(CHALLENGE_COMPLETED, false);
        return today.equals(lastDate) && completed;
    }
    
    public DailyChallenge getTodayChallenge() {
        String today = getTodayDate();
        String lastDate = prefs.getString(LAST_CHALLENGE_DATE, "");
        
        // Generate new challenge if date changed
        if (!today.equals(lastDate)) {
            generateNewChallenge(today);
        }
        
        String category = prefs.getString(CHALLENGE_CATEGORY, "genesis");
        String difficulty = prefs.getString(CHALLENGE_DIFFICULTY, "Medium");
        int bestScore = prefs.getInt(CHALLENGE_SCORE, 0);
        boolean completed = prefs.getBoolean(CHALLENGE_COMPLETED, false);
        
        return new DailyChallenge(category, difficulty, bestScore, completed, today);
    }
    
    private void generateNewChallenge(String date) {
        // Use date as seed for consistent daily challenges
        Random random = new Random(date.hashCode());
        
        String category = categories[random.nextInt(categories.length)];
        String difficulty = difficulties[random.nextInt(difficulties.length)];
        
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(LAST_CHALLENGE_DATE, date);
        editor.putString(CHALLENGE_CATEGORY, category);
        editor.putString(CHALLENGE_DIFFICULTY, difficulty);
        editor.putBoolean(CHALLENGE_COMPLETED, false);
        editor.putInt(CHALLENGE_SCORE, 0);
        editor.apply();
    }
    
    public void completeDailyChallenge(int score) {
        SharedPreferences.Editor editor = prefs.edit();
        editor.putBoolean(CHALLENGE_COMPLETED, true);
        
        // Update best score for today's challenge
        int currentBest = prefs.getInt(CHALLENGE_SCORE, 0);
        if (score > currentBest) {
            editor.putInt(CHALLENGE_SCORE, score);
        }
        
        // Update total challenges
        int totalChallenges = prefs.getInt(TOTAL_CHALLENGES, 0);
        editor.putInt(TOTAL_CHALLENGES, totalChallenges + 1);
        
        // Update streak
        int currentStreak = prefs.getInt(CHALLENGE_STREAK, 0);
        currentStreak++;
        editor.putInt(CHALLENGE_STREAK, currentStreak);
        
        int bestStreak = prefs.getInt(BEST_STREAK, 0);
        if (currentStreak > bestStreak) {
            editor.putInt(BEST_STREAK, currentStreak);
        }
        
        editor.apply();
    }
    
    public void breakStreak() {
        prefs.edit().putInt(CHALLENGE_STREAK, 0).apply();
    }
    
    public int getCurrentStreak() {
        return prefs.getInt(CHALLENGE_STREAK, 0);
    }
    
    public int getBestStreak() {
        return prefs.getInt(BEST_STREAK, 0);
    }
    
    public int getTotalChallenges() {
        return prefs.getInt(TOTAL_CHALLENGES, 0);
    }
    
    private String getTodayDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        return sdf.format(new Date());
    }
    
    public String getCategoryDisplayName(String category) {
        switch (category.toLowerCase()) {
            case "genesis": return "📖 Genesis";
            case "exodus": return "🔥 Exodus";
            case "psalms": return "🎵 Psalms";
            case "proverbs": return "💡 Proverbs";
            case "kings": return "👑 1 Kings";
            case "matthew": return "❤️ Matthew";
            case "john": return "✝️ John";
            case "acts": return "⚡ Acts";
            case "romans": return "📜 Romans";
            case "corinthians": return "💝 1 Corinthians";
            case "revelation": return "🌟 Revelation";
            case "prophecy": return "🔮 Prophecy";
            default: return category;
        }
    }
    
    public static class DailyChallenge {
        private String category;
        private String difficulty;
        private int bestScore;
        private boolean completed;
        private String date;
        
        public DailyChallenge(String category, String difficulty, int bestScore, boolean completed, String date) {
            this.category = category;
            this.difficulty = difficulty;
            this.bestScore = bestScore;
            this.completed = completed;
            this.date = date;
        }
        
        public String getCategory() {
            return category;
        }
        
        public String getDifficulty() {
            return difficulty;
        }
        
        public int getBestScore() {
            return bestScore;
        }
        
        public boolean isCompleted() {
            return completed;
        }
        
        public String getDate() {
            return date;
        }
    }
}

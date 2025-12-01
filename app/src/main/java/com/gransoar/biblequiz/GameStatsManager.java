package com.gransoar.biblequiz;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Map;

public class GameStatsManager {
    private static GameStatsManager instance;
    private Context context;
    private SharedPreferences prefs;
    
    private static final String PREFS_NAME = "BibleQuizStats";
    private static final String TOTAL_GAMES_KEY = "total_games";
    private static final String TOTAL_CORRECT_KEY = "total_correct";
    private static final String TOTAL_QUESTIONS_KEY = "total_questions";
    private static final String HIGH_SCORE_PREFIX = "high_score_";
    private static final String GAMES_PLAYED_PREFIX = "games_played_";
    private static final String PERFECT_SCORES_KEY = "perfect_scores";
    private static final String CURRENT_STREAK_KEY = "current_streak";
    private static final String BEST_STREAK_KEY = "best_streak";
    
    private GameStatsManager(Context context) {
        this.context = context.getApplicationContext();
        this.prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }
    
    public static synchronized GameStatsManager getInstance(Context context) {
        if (instance == null) {
            instance = new GameStatsManager(context);
        }
        return instance;
    }
    
    public void recordGameResult(String category, int score, int totalQuestions, boolean isPerfect) {
        SharedPreferences.Editor editor = prefs.edit();
        
        // Update totals
        int totalGames = prefs.getInt(TOTAL_GAMES_KEY, 0);
        int totalCorrect = prefs.getInt(TOTAL_CORRECT_KEY, 0);
        int totalQuestionsAnswered = prefs.getInt(TOTAL_QUESTIONS_KEY, 0);
        
        editor.putInt(TOTAL_GAMES_KEY, totalGames + 1);
        editor.putInt(TOTAL_CORRECT_KEY, totalCorrect + score);
        editor.putInt(TOTAL_QUESTIONS_KEY, totalQuestionsAnswered + totalQuestions);
        
        // Update category stats
        String categoryKey = category.toLowerCase();
        int currentHighScore = prefs.getInt(HIGH_SCORE_PREFIX + categoryKey, 0);
        if (score > currentHighScore) {
            editor.putInt(HIGH_SCORE_PREFIX + categoryKey, score);
        }
        
        int gamesPlayed = prefs.getInt(GAMES_PLAYED_PREFIX + categoryKey, 0);
        editor.putInt(GAMES_PLAYED_PREFIX + categoryKey, gamesPlayed + 1);
        
        // Update perfect scores
        if (isPerfect) {
            int perfectScores = prefs.getInt(PERFECT_SCORES_KEY, 0);
            editor.putInt(PERFECT_SCORES_KEY, perfectScores + 1);
        }
        
        // Update streak
        int currentStreak = prefs.getInt(CURRENT_STREAK_KEY, 0);
        int bestStreak = prefs.getInt(BEST_STREAK_KEY, 0);
        
        if (score >= totalQuestions * 0.7) { // 70% or better continues streak
            currentStreak++;
            editor.putInt(CURRENT_STREAK_KEY, currentStreak);
            
            if (currentStreak > bestStreak) {
                editor.putInt(BEST_STREAK_KEY, currentStreak);
            }
        } else {
            editor.putInt(CURRENT_STREAK_KEY, 0);
        }
        
        editor.apply();
    }
    
    public int getTotalGames() {
        return prefs.getInt(TOTAL_GAMES_KEY, 0);
    }
    
    public int getTotalCorrect() {
        return prefs.getInt(TOTAL_CORRECT_KEY, 0);
    }
    
    public int getTotalQuestions() {
        return prefs.getInt(TOTAL_QUESTIONS_KEY, 0);
    }
    
    public float getAccuracy() {
        int total = getTotalQuestions();
        if (total == 0) return 0;
        return (getTotalCorrect() * 100.0f) / total;
    }
    
    public int getHighScore(String category) {
        return prefs.getInt(HIGH_SCORE_PREFIX + category.toLowerCase(), 0);
    }
    
    public int getGamesPlayed(String category) {
        return prefs.getInt(GAMES_PLAYED_PREFIX + category.toLowerCase(), 0);
    }
    
    public int getPerfectScores() {
        return prefs.getInt(PERFECT_SCORES_KEY, 0);
    }
    
    public int getCurrentStreak() {
        return prefs.getInt(CURRENT_STREAK_KEY, 0);
    }
    
    public int getBestStreak() {
        return prefs.getInt(BEST_STREAK_KEY, 0);
    }
    
    public int getTotalScore() {
        return prefs.getInt("total_score", 0);
    }
    
    public Map<String, Integer> getAllHighScores() {
        Map<String, Integer> highScores = new HashMap<>();
        String[] categories = {"genesis", "exodus", "psalms", "proverbs", "kings", 
                              "matthew", "john", "acts", "romans", "corinthians", 
                              "revelation", "prophecy"};
        
        for (String category : categories) {
            int score = getHighScore(category);
            if (score > 0) {
                highScores.put(category, score);
            }
        }
        
        return highScores;
    }
    
    public void resetStats() {
        prefs.edit().clear().apply();
    }
}

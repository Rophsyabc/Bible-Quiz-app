package com.gransoar.biblequiz;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.Ignore;

@Entity(tableName = "scores")
public class Score {
    @PrimaryKey(autoGenerate = true)
    private int id;
    private String playerName;
    private int score;
    private String category;
    private long timestamp;
    private int totalQuestions;
    private int correctAnswers;
    private int timeBonus;
    private String difficulty;

    // Constructor (ignored by Room, use full constructor instead)
    @Ignore
    public Score(String playerName, int score, String category, long timestamp) {
        this.playerName = playerName;
        this.score = score;
        this.category = category;
        this.timestamp = timestamp;
    }

    // Full constructor
    public Score(String playerName, int score, String category, long timestamp, 
                int totalQuestions, int correctAnswers, int timeBonus, String difficulty) {
        this.playerName = playerName;
        this.score = score;
        this.category = category;
        this.timestamp = timestamp;
        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
        this.timeBonus = timeBonus;
        this.difficulty = difficulty;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getPlayerName() { return playerName; }
    public void setPlayerName(String playerName) { this.playerName = playerName; }

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public int getTotalQuestions() { return totalQuestions; }
    public void setTotalQuestions(int totalQuestions) { this.totalQuestions = totalQuestions; }

    public int getCorrectAnswers() { return correctAnswers; }
    public void setCorrectAnswers(int correctAnswers) { this.correctAnswers = correctAnswers; }

    public int getTimeBonus() { return timeBonus; }
    public void setTimeBonus(int timeBonus) { this.timeBonus = timeBonus; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }

    // Helper method to calculate percentage
    public float getPercentage() {
        return totalQuestions > 0 ? (float) correctAnswers / totalQuestions * 100 : 0;
    }
}
package com.gransoar.biblequiz;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ScoreDao {

    @Query("SELECT * FROM scores ORDER BY score DESC")
    List<Score> getAllScores();

    @Query("SELECT * FROM scores ORDER BY score DESC LIMIT :limit")
    List<Score> getTopScores(int limit);

    @Query("SELECT * FROM scores WHERE category = :category ORDER BY score DESC")
    List<Score> getScoresByCategory(String category);

    @Query("SELECT * FROM scores WHERE playerName = :playerName ORDER BY score DESC")
    List<Score> getScoresByPlayer(String playerName);

    @Query("SELECT MAX(score) FROM scores WHERE playerName = :playerName")
    int getHighScoreByPlayer(String playerName);

    @Query("SELECT AVG(score) FROM scores WHERE playerName = :playerName")
    float getAverageScoreByPlayer(String playerName);

    @Query("SELECT MAX(score) FROM scores WHERE category = :category")
    int getHighScoreByCategory(String category);

    @Query("SELECT AVG(score) FROM scores WHERE category = :category")
    float getAverageScoreByCategory(String category);

    @Query("SELECT * FROM scores WHERE timestamp >= :startTime ORDER BY score DESC")
    List<Score> getRecentScores(long startTime);

    @Insert
    void insertScore(Score score);

    @Insert
    void insertScores(List<Score> scores);

    @Update
    void updateScore(Score score);

    @Delete
    void deleteScore(Score score);

    @Query("DELETE FROM scores")
    void deleteAllScores();

    @Query("SELECT COUNT(*) FROM scores")
    int getScoreCount();

    @Query("SELECT COUNT(*) FROM scores WHERE playerName = :playerName")
    int getGameCountByPlayer(String playerName);

    @Query("SELECT SUM(score) FROM scores WHERE playerName = :playerName")
    int getTotalScoreByPlayer(String playerName);
}
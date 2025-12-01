package com.gransoar.biblequiz;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaPlayer;
import android.util.Log;

public class SoundManager {
    private static SoundManager instance;
    private Context context;
    private MediaPlayer correctSound;
    private MediaPlayer wrongSound;
    private MediaPlayer completionSound;
    private MediaPlayer clickSound;
    private MediaPlayer timerTickSound;
    private boolean soundEnabled = true;
    
    private static final String PREFS_NAME = "BibleQuizPrefs";
    private static final String SOUND_ENABLED_KEY = "sound_enabled";
    
    private SoundManager(Context context) {
        this.context = context.getApplicationContext();
        loadPreferences();
        initializeSounds();
    }
    
    public static synchronized SoundManager getInstance(Context context) {
        if (instance == null) {
            instance = new SoundManager(context);
        }
        return instance;
    }
    
    private void loadPreferences() {
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        soundEnabled = prefs.getBoolean(SOUND_ENABLED_KEY, true);
    }
    
    private void initializeSounds() {
        try {
            correctSound = MediaPlayer.create(context, R.raw.correct_answer);
            wrongSound = MediaPlayer.create(context, R.raw.wrong_answer);
            completionSound = MediaPlayer.create(context, R.raw.level_complete);
            clickSound = MediaPlayer.create(context, R.raw.button_click);
        } catch (Exception e) {
            Log.e("SoundManager", "Error initializing sounds: " + e.getMessage());
        }
    }
    
    public void playCorrectSound() {
        playSound(correctSound);
    }
    
    public void playWrongSound() {
        playSound(wrongSound);
    }
    
    public void playCompletionSound() {
        playSound(completionSound);
    }
    
    public void playClickSound() {
        playSound(clickSound);
    }
    
    private void playSound(MediaPlayer sound) {
        if (soundEnabled && sound != null) {
            try {
                if (sound.isPlaying()) {
                    sound.seekTo(0);
                } else {
                    sound.start();
                }
            } catch (Exception e) {
                Log.e("SoundManager", "Error playing sound: " + e.getMessage());
            }
        }
    }
    
    public void setSoundEnabled(boolean enabled) {
        this.soundEnabled = enabled;
        SharedPreferences prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        prefs.edit().putBoolean(SOUND_ENABLED_KEY, enabled).apply();
    }
    
    public boolean isSoundEnabled() {
        return soundEnabled;
    }
    
    public void release() {
        releaseMediaPlayer(correctSound);
        releaseMediaPlayer(wrongSound);
        releaseMediaPlayer(completionSound);
        releaseMediaPlayer(clickSound);
        releaseMediaPlayer(timerTickSound);
    }
    
    private void releaseMediaPlayer(MediaPlayer player) {
        if (player != null) {
            try {
                player.release();
            } catch (Exception e) {
                Log.e("SoundManager", "Error releasing media player: " + e.getMessage());
            }
        }
    }
}

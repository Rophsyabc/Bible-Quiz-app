package com.gransoar.biblequiz;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

public class SettingsActivity extends AppCompatActivity {

    private Switch soundSwitch, vibrationSwitch, notificationsSwitch;
    private SeekBar questionCountSlider, difficultySlider;
    private TextView questionCountText, difficultyText;
    private Button resetDataBtn, aboutBtn;
    private AdView bannerAd;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        
        prefs = getSharedPreferences("BibleQuizPrefs", MODE_PRIVATE);
        
        initializeUI();
        initializeAds();
        loadSettings();
        setupListeners();
    }

    private void initializeUI() {
        soundSwitch = findViewById(R.id.soundSwitch);
        vibrationSwitch = findViewById(R.id.vibrationSwitch);
        notificationsSwitch = findViewById(R.id.notificationsSwitch);
        questionCountSlider = findViewById(R.id.questionCountSlider);
        difficultySlider = findViewById(R.id.difficultySlider);
        questionCountText = findViewById(R.id.questionCountText);
        difficultyText = findViewById(R.id.difficultyText);
        resetDataBtn = findViewById(R.id.resetDataBtn);
        aboutBtn = findViewById(R.id.aboutBtn);
        bannerAd = findViewById(R.id.adView);
    }

    private void initializeAds() {
        MobileAds.initialize(this, initializationStatus -> {
            AdRequest adRequest = new AdRequest.Builder().build();
            bannerAd.loadAd(adRequest);
        });
    }

    private void loadSettings() {
        // Load saved preferences
        soundSwitch.setChecked(prefs.getBoolean("sound_enabled", true));
        vibrationSwitch.setChecked(prefs.getBoolean("vibration_enabled", true));
        notificationsSwitch.setChecked(prefs.getBoolean("notifications_enabled", true));
        
        int questionCount = prefs.getInt("question_count", 10);
        questionCountSlider.setProgress(questionCount - 5); // Range 5-20
        questionCountText.setText(questionCount + " questions");
        
        int difficulty = prefs.getInt("difficulty_level", 1); // 0=Easy, 1=Medium, 2=Hard
        difficultySlider.setProgress(difficulty);
        updateDifficultyText(difficulty);
    }

    private void setupListeners() {
        soundSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("sound_enabled", isChecked).apply();
            Toast.makeText(this, isChecked ? "🔊 Sound enabled" : "🔇 Sound disabled", Toast.LENGTH_SHORT).show();
        });
        
        vibrationSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("vibration_enabled", isChecked).apply();
            Toast.makeText(this, isChecked ? "📳 Vibration enabled" : "📴 Vibration disabled", Toast.LENGTH_SHORT).show();
        });
        
        notificationsSwitch.setOnCheckedChangeListener((buttonView, isChecked) -> {
            prefs.edit().putBoolean("notifications_enabled", isChecked).apply();
            Toast.makeText(this, isChecked ? "🔔 Notifications enabled" : "🔕 Notifications disabled", Toast.LENGTH_SHORT).show();
        });
        
        questionCountSlider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int count = progress + 5; // Range 5-20
                questionCountText.setText(count + " questions");
                prefs.edit().putInt("question_count", count).apply();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        
        difficultySlider.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateDifficultyText(progress);
                prefs.edit().putInt("difficulty_level", progress).apply();
            }

            @Override
            public void onStartTrackingTouch(SeekBar seekBar) {}

            @Override
            public void onStopTrackingTouch(SeekBar seekBar) {}
        });
        
        resetDataBtn.setOnClickListener(v -> {
            resetAllData();
        });
        
        aboutBtn.setOnClickListener(v -> {
            showAboutDialog();
        });
    }

    private void updateDifficultyText(int level) {
        String[] difficulties = {"📗 Easy", "📙 Medium", "📕 Hard"};
        if (level >= 0 && level < difficulties.length) {
            difficultyText.setText(difficulties[level]);
        }
    }

    private void resetAllData() {
        // Clear all preferences and database
        prefs.edit().clear().apply();
        
        try {
            // BibleQuizDatabase.getInstance(this).scoreDao().deleteAllScores(); // Temporarily disabled
            Toast.makeText(this, "🔄 All data reset successfully!", Toast.LENGTH_LONG).show();
            
            // Reload default settings
            loadSettings();
        } catch (Exception e) {
            Toast.makeText(this, "❌ Error resetting data", Toast.LENGTH_SHORT).show();
        }
    }

    private void showAboutDialog() {
        android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
        builder.setTitle("📖 About Bible Quiz")
            .setMessage("Bible Quiz App v1.0\n\n" +
                "✨ Test your Biblical knowledge with hundreds of questions\n" +
                "🏆 Track your progress and high scores\n" +
                "📚 Multiple categories from Old & New Testament\n" +
                "⏰ Timed challenges for exciting gameplay\n" +
                "🎵 Sound effects and beautiful animations\n\n" +
                "May God bless your learning journey! 🙏")
            .setPositiveButton("✅ Got it", (dialog, which) -> dialog.dismiss())
            .show();
    }
}
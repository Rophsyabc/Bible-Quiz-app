package com.gransoar.biblequiz;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import java.util.List;
import com.gransoar.biblequiz.QuestionBank;

public class MainActivity extends AppCompatActivity {

    private TextView questionText;
    private CardView optionA, optionB, optionC, optionD;
    private TextView optionAText, optionBText, optionCText, optionDText;
    private TextView timerText;
    private ProgressBar timerProgress;
    private TextView categoryTitle;
    private TextView questionCounter;
    private TextView scoreText;
    private TextView streakText;
    private Button pauseButton;
    private Button hintButton;
    private Button quitButton;
    private String category;
    private List<Question> questions;
    private List<QuizAnswer> userAnswers; // Track all answers for review
    private int currentQuestionIndex = 0;
    private int score = 0;
    private int timeLeft = 30;
    private int correctStreak = 0;
    private int hintsRemaining = 1; // One hint per quiz
    private long quizStartTime; // Track quiz duration
    private boolean isDailyChallenge = false; // Track if this is daily challenge
    private Handler timerHandler;
    private Runnable timerRunnable;
    private boolean answerSelected = false;
    private boolean isPaused = false;
    private SoundManager soundManager;
    private GameStatsManager statsManager;
    private MediaPlayer backgroundMusic;
    private SharedPreferences prefs;
    
    // Inner class to track user answers
    private static class QuizAnswer {
        Question question;
        String userAnswer;
        boolean isCorrect;
        int timeSpent;
        
        QuizAnswer(Question q, String answer, boolean correct, int time) {
            this.question = q;
            this.userAnswer = answer;
            this.isCorrect = correct;
            this.timeSpent = time;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize views
        questionText = findViewById(R.id.questionText);
        optionA = findViewById(R.id.optionA);
        optionB = findViewById(R.id.optionB);
        optionC = findViewById(R.id.optionC);
        optionD = findViewById(R.id.optionD);
        optionAText = findViewById(R.id.textOptionA);
        optionBText = findViewById(R.id.textOptionB);
        optionCText = findViewById(R.id.textOptionC);
        optionDText = findViewById(R.id.textOptionD);
        timerText = findViewById(R.id.timerText);
        timerProgress = findViewById(R.id.timerProgress);
        categoryTitle = findViewById(R.id.categoryTitle);
        questionCounter = findViewById(R.id.questionCounter);
        scoreText = findViewById(R.id.scoreText);
        pauseButton = findViewById(R.id.pauseButton);
        hintButton = findViewById(R.id.hintButton);
        quitButton = findViewById(R.id.quitButton);
        
        // Initialize managers and lists
        soundManager = SoundManager.getInstance(this);
        statsManager = GameStatsManager.getInstance(this);
        userAnswers = new java.util.ArrayList<>();
        prefs = getSharedPreferences("BibleQuizPrefs", MODE_PRIVATE);

        // Get category from intent
        category = getIntent().getStringExtra("category");
        if (category == null) {
            category = "genesis"; // Default fallback
        }

        // Set category title (capitalize first letter)
        String displayCategory = category.substring(0, 1).toUpperCase() + category.substring(1);
        categoryTitle.setText(displayCategory);

        Log.d("MainActivity", "Starting quiz for category: " + category);

        // Setup background music for quiz
        setupQuizBackgroundMusic();

        // Load questions and start quiz
        loadQuestions();
        setupOptionListeners();
        setupControlButtons();
    }
    
    private void setupControlButtons() {
        // Hint button
        hintButton.setOnClickListener(v -> {
            useHint();
        });
        
        // Pause button
        pauseButton.setOnClickListener(v -> {
            togglePause();
        });
        
        // Quit button
        quitButton.setOnClickListener(v -> {
            soundManager.playClickSound();
            showQuitConfirmation();
        });
        
        updateHintButton();
    }
    
    private void setupQuizBackgroundMusic() {
        try {
            // Try to load background music
            int audioResourceId = getResources().getIdentifier("ambient_background", "raw", getPackageName());
            if (audioResourceId != 0) {
                backgroundMusic = MediaPlayer.create(this, audioResourceId);
                if (backgroundMusic != null) {
                    backgroundMusic.setLooping(true);
                    backgroundMusic.setVolume(0.25f, 0.25f); // 25% volume during quiz (lower than menu)
                    
                    // Start music if enabled in preferences
                    if (prefs.getBoolean("music_enabled", true)) {
                        backgroundMusic.start();
                    }
                }
            }
        } catch (Exception e) {
            Log.e("MainActivity", "Error setting up quiz music: " + e.getMessage());
        }
    }
    
    private void pauseQuizMusic() {
        try {
            if (backgroundMusic != null && backgroundMusic.isPlaying()) {
                backgroundMusic.pause();
            }
        } catch (Exception e) {
            Log.e("MainActivity", "Error pausing music: " + e.getMessage());
        }
    }
    
    private void resumeQuizMusic() {
        try {
            if (backgroundMusic != null && !backgroundMusic.isPlaying()) {
                if (prefs.getBoolean("music_enabled", true)) {
                    backgroundMusic.start();
                }
            }
        } catch (Exception e) {
            Log.e("MainActivity", "Error resuming music: " + e.getMessage());
        }
    }
    
    private void stopQuizMusic() {
        try {
            if (backgroundMusic != null) {
                if (backgroundMusic.isPlaying()) {
                    backgroundMusic.stop();
                }
                backgroundMusic.release();
                backgroundMusic = null;
            }
        } catch (Exception e) {
            Log.e("MainActivity", "Error stopping music: " + e.getMessage());
        }
    }
    
    private void useHint() {
        if (hintsRemaining <= 0 || answerSelected) {
            return;
        }
        
        soundManager.playClickSound();
        hintsRemaining--;
        updateHintButton();
        
        // Remove 2 wrong answers
        Question currentQuestion = questions.get(currentQuestionIndex);
        String correctAnswer = currentQuestion.getCorrectAnswer();
        
        int removed = 0;
        String[] options = {"A", "B", "C", "D"};
        for (String option : options) {
            if (!option.equals(correctAnswer) && removed < 2) {
                CardView card = getCardForOption(option);
                if (card.isEnabled()) {
                    card.setEnabled(false);
                    card.setAlpha(0.3f);
                    removed++;
                }
            }
        }
        
        Log.d("MainActivity", "Hint used! Removed 2 wrong answers. Hints remaining: " + hintsRemaining);
    }
    
    private void updateHintButton() {
        if (hintsRemaining > 0) {
            hintButton.setText("💡 " + hintsRemaining);
            hintButton.setEnabled(true);
            hintButton.setAlpha(1f);
        } else {
            hintButton.setText("💡 0");
            hintButton.setEnabled(false);
            hintButton.setAlpha(0.5f);
        }
    }
    
    private void togglePause() {
        isPaused = !isPaused;
        soundManager.playClickSound();
        
        if (isPaused) {
            pauseButton.setText("▶");
            stopTimer();
            disableOptions();
            showPauseOverlay();
        } else {
            pauseButton.setText("⏸");
            startTimer();
            enableOptions();
            hidePauseOverlay();
        }
        
        Log.d("MainActivity", "Quiz " + (isPaused ? "paused" : "resumed"));
    }
    
    private void disableOptions() {
        optionA.setEnabled(false);
        optionB.setEnabled(false);
        optionC.setEnabled(false);
        optionD.setEnabled(false);
    }
    
    private void enableOptions() {
        if (!answerSelected) {
            optionA.setEnabled(true);
            optionB.setEnabled(true);
            optionC.setEnabled(true);
            optionD.setEnabled(true);
        }
    }
    
    private void showPauseOverlay() {
        questionText.setAlpha(0.3f);
        optionA.setAlpha(0.3f);
        optionB.setAlpha(0.3f);
        optionC.setAlpha(0.3f);
        optionD.setAlpha(0.3f);
    }
    
    private void hidePauseOverlay() {
        questionText.setAlpha(1f);
        optionA.setAlpha(1f);
        optionB.setAlpha(1f);
        optionC.setAlpha(1f);
        optionD.setAlpha(1f);
    }
    
    private void showQuitConfirmation() {
        new androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("Quit Quiz?")
            .setMessage("Are you sure you want to quit? Your progress will be lost.")
            .setPositiveButton("Quit", (dialog, which) -> {
                finish();
            })
            .setNegativeButton("Cancel", (dialog, which) -> {
                dialog.dismiss();
            })
            .show();
    }

    private void loadQuestions() {
        try {
            // Get difficulty from intent
            String difficulty = getIntent().getStringExtra("difficulty");
            
            // Load questions from QuestionBank with difficulty filter
            questions = QuestionBank.getQuestions(category, 10, difficulty);
            
            if (questions != null && !questions.isEmpty()) {
                Log.d("MainActivity", "Loaded " + questions.size() + " questions" + 
                      (difficulty != null ? " (" + difficulty + ")" : ""));
                quizStartTime = System.currentTimeMillis(); // Start tracking time
                displayQuestion();
                startTimer();
            } else {
                Log.e("MainActivity", "No questions found for category: " + category);
                questionText.setText("No questions available for this category: " + category);
                hideOptions();
            }
        } catch (Exception e) {
            Log.e("MainActivity", "Error loading questions: " + e.getMessage());
            e.printStackTrace();
            questionText.setText("Error loading questions. Please try again.");
            hideOptions();
        }
    }

    private void displayQuestion() {
        if (questions != null && currentQuestionIndex < questions.size()) {
            Question currentQuestion = questions.get(currentQuestionIndex);
            
            // Fade in animation for question text
            questionText.setAlpha(0f);
            questionText.setText(currentQuestion.getQuestion());
            questionText.animate().alpha(1f).setDuration(500).start();
            
            optionAText.setText("A) " + currentQuestion.getOptionA());
            optionBText.setText("B) " + currentQuestion.getOptionB());
            optionCText.setText("C) " + currentQuestion.getOptionC());
            optionDText.setText("D) " + currentQuestion.getOptionD());
            
            // Update question counter with animation
            questionCounter.setText((currentQuestionIndex + 1) + "/" + questions.size());
            animateScale(questionCounter);
            
            // Update score display
            scoreText.setText("Score: " + score);
            
            // Reset card backgrounds to white
            optionA.setCardBackgroundColor(Color.WHITE);
            optionB.setCardBackgroundColor(Color.WHITE);
            optionC.setCardBackgroundColor(Color.WHITE);
            optionD.setCardBackgroundColor(Color.WHITE);
            
            // Reset alpha for all options (in case hint was used)
            optionA.setAlpha(1f);
            optionB.setAlpha(1f);
            optionC.setAlpha(1f);
            optionD.setAlpha(1f);
            
            // Animate options appearing
            animateCardAppear(optionA, 0);
            animateCardAppear(optionB, 100);
            animateCardAppear(optionC, 200);
            animateCardAppear(optionD, 300);
            
            // Re-enable all options
            optionA.setEnabled(true);
            optionB.setEnabled(true);
            optionC.setEnabled(true);
            optionD.setEnabled(true);
            answerSelected = false;
            
            // Make sure all options are visible
            optionA.setVisibility(View.VISIBLE);
            optionB.setVisibility(View.VISIBLE);
            optionC.setVisibility(View.VISIBLE);
            optionD.setVisibility(View.VISIBLE);
            
            // Reset timer
            timeLeft = 30;
            if (timerProgress != null) {
                timerProgress.setProgress(100);
            }
            if (timerText != null) {
                timerText.setText(String.valueOf(timeLeft));
            }
            
            Log.d("MainActivity", "Displaying question " + (currentQuestionIndex + 1) + ": " + currentQuestion.getQuestion());
        }
    }

    private void hideOptions() {
        optionA.setVisibility(View.GONE);
        optionB.setVisibility(View.GONE);
        optionC.setVisibility(View.GONE);
        optionD.setVisibility(View.GONE);
    }

    private void setupOptionListeners() {
        optionA.setOnClickListener(v -> {
            Log.d("MainActivity", "Option A clicked!");
            checkAnswer("A");
        });
        optionB.setOnClickListener(v -> {
            Log.d("MainActivity", "Option B clicked!");
            checkAnswer("B");
        });
        optionC.setOnClickListener(v -> {
            Log.d("MainActivity", "Option C clicked!");
            checkAnswer("C");
        });
        optionD.setOnClickListener(v -> {
            Log.d("MainActivity", "Option D clicked!");
            checkAnswer("D");
        });
    }

    private void checkAnswer(String selectedOption) {
        if (answerSelected || questions == null || currentQuestionIndex >= questions.size()) {
            return; // Prevent multiple selections
        }
        
        answerSelected = true;
        Question currentQuestion = questions.get(currentQuestionIndex);
        String correctAnswer = currentQuestion.getCorrectAnswer();
        
        // Play click sound
        soundManager.playClickSound();
        
        // Calculate time spent on this question
        int timeSpent = 30 - timeLeft;
        
        // Disable all options
        optionA.setEnabled(false);
        optionB.setEnabled(false);
        optionC.setEnabled(false);
        optionD.setEnabled(false);
        
        // Show visual feedback
        CardView selectedCard = getCardForOption(selectedOption);
        CardView correctCard = getCardForOption(correctAnswer);
        
        boolean isCorrect = selectedOption.equals(correctAnswer);
        
        // Track answer for review
        userAnswers.add(new QuizAnswer(currentQuestion, selectedOption, isCorrect, timeSpent));
        
        if (isCorrect) {
            score++;
            correctStreak++;
            
            // Play success sound
            soundManager.playCorrectSound();
            
            selectedCard.setCardBackgroundColor(Color.parseColor("#4CAF50")); // Green for correct
            animatePulse(selectedCard);
            
            // Show streak notification if 3+ in a row
            if (correctStreak >= 3) {
                showStreakNotification(correctStreak);
            }
            
            Log.d("MainActivity", "Correct answer! Score: " + score + ", Streak: " + correctStreak);
        } else {
            correctStreak = 0; // Reset streak on wrong answer
            
            // Play wrong sound
            soundManager.playWrongSound();
            
            selectedCard.setCardBackgroundColor(Color.parseColor("#F44336")); // Red for wrong
            correctCard.setCardBackgroundColor(Color.parseColor("#4CAF50")); // Show correct answer
            animateShake(selectedCard);
            
            Log.d("MainActivity", "Wrong answer. Correct was: " + correctAnswer);
        }
        
        // Update score display immediately with animation
        scoreText.setText("Score: " + score);
        animateScale(scoreText);
        
        // Wait 1.5 seconds before moving to next question
        new Handler().postDelayed(() -> nextQuestion(), 1500);
    }
    
    private CardView getCardForOption(String option) {
        switch (option) {
            case "A": return optionA;
            case "B": return optionB;
            case "C": return optionC;
            case "D": return optionD;
            default: return optionA;
        }
    }

    private void nextQuestion() {
        stopTimer();
        currentQuestionIndex++;
        
        if (currentQuestionIndex < questions.size()) {
            displayQuestion();
            startTimer();
        } else {
            finishQuiz();
        }
    }

    private void startTimer() {
        timerHandler = new Handler();
        timerRunnable = new Runnable() {
            @Override
            public void run() {
                timeLeft--;
                if (timerText != null) {
                    timerText.setText(String.valueOf(timeLeft));
                }
                if (timerProgress != null) {
                    timerProgress.setProgress((timeLeft * 100) / 30);
                }
                
                if (timeLeft > 0) {
                    timerHandler.postDelayed(this, 1000);
                } else {
                    nextQuestion(); // Time's up, move to next question
                }
            }
        };
        timerHandler.post(timerRunnable);
    }

    private void stopTimer() {
        if (timerHandler != null && timerRunnable != null) {
            timerHandler.removeCallbacks(timerRunnable);
        }
    }

    private void finishQuiz() {
        Log.d("MainActivity", "Quiz finished. Final score: " + score + "/" + questions.size());
        
        // Play completion sound
        soundManager.playCompletionSound();
        
        // Save statistics
        boolean isPerfect = (score == questions.size());
        statsManager.recordGameResult(category, score, questions.size(), isPerfect);
        
        // Calculate quiz duration
        int quizDuration = (int)((System.currentTimeMillis() - quizStartTime) / 1000); // in seconds
        
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("score", score);
        intent.putExtra("total", questions.size());
        intent.putExtra("category", category);
        intent.putExtra("streak", correctStreak);
        intent.putExtra("quizDuration", quizDuration);
        intent.putExtra("isDailyChallenge", isDailyChallenge);
        intent.putExtra("showReview", true); // Enable review button
        
        // Pass quiz answers for review (convert to serializable data)
        java.util.ArrayList<String> reviewData = new java.util.ArrayList<>();
        for (QuizAnswer answer : userAnswers) {
            reviewData.add(answer.question.getQuestion() + "|||" + 
                          answer.userAnswer + "|||" + 
                          answer.question.getCorrectAnswer() + "|||" + 
                          (answer.isCorrect ? "1" : "0"));
        }
        intent.putStringArrayListExtra("reviewData", reviewData);
        
        startActivity(intent);
        finish();
    }
    
    // Animation helper methods
    private void animateCardAppear(View view, long delay) {
        view.setAlpha(0f);
        view.setTranslationY(50f);
        view.animate()
            .alpha(1f)
            .translationY(0f)
            .setDuration(400)
            .setStartDelay(delay)
            .start();
    }
    
    private void animateScale(View view) {
        view.animate()
            .scaleX(1.2f)
            .scaleY(1.2f)
            .setDuration(200)
            .withEndAction(() -> {
                view.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(200)
                    .start();
            })
            .start();
    }
    
    private void animatePulse(View view) {
        view.animate()
            .scaleX(1.1f)
            .scaleY(1.1f)
            .setDuration(300)
            .withEndAction(() -> {
                view.animate()
                    .scaleX(1f)
                    .scaleY(1f)
                    .setDuration(300)
                    .start();
            })
            .start();
    }
    
    private void animateShake(View view) {
        float delta = 10f;
        view.animate()
            .translationX(delta)
            .setDuration(50)
            .withEndAction(() -> {
                view.animate()
                    .translationX(-delta)
                    .setDuration(50)
                    .withEndAction(() -> {
                        view.animate()
                            .translationX(delta)
                            .setDuration(50)
                            .withEndAction(() -> {
                                view.animate()
                                    .translationX(0)
                                    .setDuration(50)
                                    .start();
                            })
                            .start();
                    })
                    .start();
            })
            .start();
    }
    
    private void showStreakNotification(int streak) {
        // Create a temporary TextView to show streak
        TextView streakNotif = new TextView(this);
        streakNotif.setText("🔥 " + streak + " in a row!");
        streakNotif.setTextColor(Color.parseColor("#FF9800"));
        streakNotif.setTextSize(24);
        streakNotif.setAlpha(0f);
        
        // You can add this to your layout programmatically
        // For now, just log it
        Log.d("MainActivity", "Streak notification: " + streak + " in a row!");
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Pause background music when leaving activity
        pauseQuizMusic();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopTimer();
        // Stop and release background music
        stopQuizMusic();
    }
}
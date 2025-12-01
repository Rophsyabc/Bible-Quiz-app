package com.gransoar.biblequiz;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.core.view.GravityCompat;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.ads.rewarded.RewardItem;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.android.material.navigation.NavigationView;

public class HomeActivity extends AppCompatActivity {

    // AdMob components
    private AdView bannerAd;
    private InterstitialAd interstitialAd;
    private RewardedAd rewardedAd;
    private int interstitialRetryCount = 0;
    private int rewardedRetryCount = 0;
    private int bannerRetryCount = 0;
    private static final int MAX_RETRY_COUNT = 3;
    
    // Ad Unit IDs - Production
    private static final String BANNER_AD_UNIT = "ca-app-pub-7906373519359356/7972217721";
    private static final String INTERSTITIAL_AD_UNIT = "ca-app-pub-7906373519359356/6767765500";
    private static final String REWARDED_AD_UNIT = "ca-app-pub-7906373519359356/4660369112";
    
    // Test Ad Unit IDs (guaranteed to work - use as fallback)
    private static final String TEST_BANNER = "ca-app-pub-3940256099942544/6300978111";
    private static final String TEST_INTERSTITIAL = "ca-app-pub-3940256099942544/1033173712";
    private static final String TEST_REWARDED = "ca-app-pub-3940256099942544/5224354917";
    
    // Flag to track if we should use test ads
    private boolean useTestAds = false;
    
    // Ad response tracking for analytics
    private long interstitialLoadStart = 0;
    private long rewardedLoadStart = 0;
    private long bannerLoadStart = 0;
    private boolean isLoadingInterstitial = false;
    private boolean isLoadingRewarded = false;
    private boolean isLoadingBanner = false;
    
    // Network connectivity check
    private boolean isNetworkAvailable = true;

    // UI Components
    private TextView titleText;
    private TextView subtitleText;
    private GridLayout categoriesGrid;
    private Button settingsBtn, scoresBtn, achievementsBtn;
    private CardView statsLayout;
    private TextView totalScoreText, gamesPlayedText, averageScoreText;
    private RadioGroup difficultyRadioGroup;
    
    // Daily challenge
    private CardView dailyChallengeCard;
    private TextView dailyChallengeCategory, dailyChallengeDifficulty, dailyChallengeStatus, dailyChallengeStreak;
    private Button startDailyChallengeBtn;
    private DailyChallengeManager dailyChallengeManager;
    
    // Navigation Drawer
    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Button menuButton;
    
    // Data
    private SharedPreferences prefs;
    private MediaPlayer clickSound, successSound, backgroundMusic;
    
    // Categories with emojis matching your HTML design
    // Array structure: [emoji, display_name, description, category_key]
    private String[][] categories = {
        {"🎲", "🎲 Mixed Mode", "Random questions from all categories", "mixed"},
        {"📖", "📖 Genesis", "The beginning of all things", "genesis"},
        {"🔥", "🔥 Exodus", "The great deliverance from Egypt", "exodus"},
        {"🎵", "🎵 Psalms", "Songs and prayers of worship", "psalms"},
        {"💡", "💡 Proverbs", "Wisdom and life lessons", "proverbs"},
        {"👑", "👑 1 Kings", "Royal history & kingdoms", "kings"},
        {"❤️", "❤️ Matthew", "The Gospel of the King", "matthew"},
        {"✝️", "✝️ John", "The Gospel of love", "john"},
        {"⚡", "⚡ Acts", "Birth of the early church", "acts"},
        {"📜", "📜 Romans", "The Gospel explained", "romans"},
        {"💝", "💝 1 Corinthians", "Love and spiritual gifts", "corinthians"},
        {"🌟", "🌟 Revelation", "The end times revealed", "revelation"},
        {"🔮", "🔮 Prophecy", "Prophets and their messages", "prophecy"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        
        // Initialize preferences
        prefs = getSharedPreferences("BibleQuizPrefs", MODE_PRIVATE);
        
        // Initialize AdMob
        initializeAds();
        
        // Initialize UI
        initializeUI();
        
        // Initialize difficulty selector
        difficultyRadioGroup = findViewById(R.id.difficultyRadioGroup);
        
        // Initialize daily challenge
        dailyChallengeManager = DailyChallengeManager.getInstance(this);
        setupDailyChallenge();
        
        // Setup navigation drawer
        setupNavigationDrawer();
        
        // Load user statistics
        loadUserStats();
        
        // Setup sound effects
        setupSounds();
        
        // Setup background music
        setupBackgroundMusic();
        
        // Animate entrance
        animateEntrance();
        
        Toast.makeText(this, "Welcome to Bible Quiz! 📖✨", Toast.LENGTH_SHORT).show();
    }

    private void initializeAds() {
        MobileAds.initialize(this, new OnInitializationCompleteListener() {
            @Override
            public void onInitializationComplete(InitializationStatus initializationStatus) {
                loadBannerAd();
                loadInterstitialAd();
                loadRewardedAd();
            }
        });
    }

    private void loadBannerAd() {
        try {
            if (isLoadingBanner) return; // Prevent duplicate loading
            
            isLoadingBanner = true;
            bannerLoadStart = System.currentTimeMillis();
            
            bannerAd = findViewById(R.id.adView);
            if (bannerAd != null) {
                AdRequest adRequest = new AdRequest.Builder().build();
                bannerAd.loadAd(adRequest);
                
                bannerAd.setAdListener(new com.google.android.gms.ads.AdListener() {
                    @Override
                    public void onAdLoaded() {
                        isLoadingBanner = false;
                        bannerRetryCount = 0;
                        long loadTime = System.currentTimeMillis() - bannerLoadStart;
                        android.util.Log.d("AdMob", "✅ Banner ad loaded successfully in " + loadTime + "ms");
                    }
                    
                    @Override
                    public void onAdFailedToLoad(LoadAdError loadAdError) {
                        isLoadingBanner = false;
                        bannerRetryCount++;
                        
                        android.util.Log.e("AdMob", "❌ Banner ad failed: " + loadAdError.getMessage() + 
                                          " (Code: " + loadAdError.getCode() + ", Retry: " + bannerRetryCount + ")");
                        
                        // Code 3 = NO_FILL (no ads available)
                        if (loadAdError.getCode() == 3 && bannerRetryCount >= 2 && !useTestAds) {
                            // After 2 retries with no fill, switch to test ads
                            android.util.Log.w("AdMob", "⚠️ Switching to test banner ads (no inventory)");
                            Toast.makeText(HomeActivity.this, "Using test ads (low inventory)", 
                                         Toast.LENGTH_SHORT).show();
                            useTestAds = true;
                            bannerRetryCount = 0;
                            // Reload with test ads
                            new Handler().postDelayed(() -> {
                                if (!isLoadingBanner) {
                                    loadBannerAdWithTestId();
                                }
                            }, 1000);
                        } else if (bannerRetryCount < MAX_RETRY_COUNT) {
                            // Normal retry with adaptive delay
                            int delayMs = (loadAdError.getCode() == 3) ? 5000 : 3000;
                            new Handler().postDelayed(() -> {
                                if (bannerAd != null && !isLoadingBanner) {
                                    loadBannerAd();
                                }
                            }, delayMs);
                        } else {
                            Toast.makeText(HomeActivity.this, "Banner ads unavailable", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
            } else {
                android.util.Log.e("AdMob", "❌ Banner AdView not found in layout!");
                Toast.makeText(this, "AdView not found in layout", Toast.LENGTH_SHORT).show();
            }
        } catch (Exception e) {
            isLoadingBanner = false;
            android.util.Log.e("AdMob", "❌ Banner exception: " + e.getMessage());
        }
    }
    
    private void loadBannerAdWithTestId() {
        try {
            if (isLoadingBanner) return;
            
            isLoadingBanner = true;
            android.util.Log.d("AdMob", "🔄 Loading TEST banner ad...");
            
            // Remove old ad view and create new one with test ID
            bannerAd = findViewById(R.id.adView);
            if (bannerAd != null) {
                // Need to recreate with test ID programmatically
                AdRequest adRequest = new AdRequest.Builder().build();
                bannerAd.setAdUnitId(TEST_BANNER);
                bannerAd.loadAd(adRequest);
                
                bannerAd.setAdListener(new com.google.android.gms.ads.AdListener() {
                    @Override
                    public void onAdLoaded() {
                        isLoadingBanner = false;
                        android.util.Log.d("AdMob", "✅ TEST Banner ad loaded successfully");
                    }
                    
                    @Override
                    public void onAdFailedToLoad(LoadAdError error) {
                        isLoadingBanner = false;
                        android.util.Log.e("AdMob", "❌ Even test banner failed: " + error.getMessage());
                    }
                });
            }
        } catch (Exception e) {
            isLoadingBanner = false;
            android.util.Log.e("AdMob", "❌ Test banner exception: " + e.getMessage());
        }
    }

    private void loadInterstitialAd() {
        if (isLoadingInterstitial) return;
        
        isLoadingInterstitial = true;
        interstitialLoadStart = System.currentTimeMillis();
        
        // Determine which ad unit to use
        String adUnitId = useTestAds ? TEST_INTERSTITIAL : INTERSTITIAL_AD_UNIT;
        android.util.Log.d("AdMob", "🔄 Loading interstitial ad..." + (useTestAds ? " (TEST MODE)" : ""));
        
        AdRequest adRequest = new AdRequest.Builder().build();
        InterstitialAd.load(this, adUnitId, adRequest,
            new InterstitialAdLoadCallback() {
                @Override
                public void onAdLoaded(InterstitialAd ad) {
                    isLoadingInterstitial = false;
                    interstitialAd = ad;
                    interstitialRetryCount = 0;
                    
                    long loadTime = System.currentTimeMillis() - interstitialLoadStart;
                    android.util.Log.d("AdMob", "✅ Interstitial ad loaded in " + loadTime + "ms" + (useTestAds ? " (TEST)" : ""));
                    
                    if (useTestAds) {
                        Toast.makeText(HomeActivity.this, "Using test interstitial ads", Toast.LENGTH_SHORT).show();
                    }
                    
                    interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                        @Override
                        public void onAdDismissedFullScreenContent() {
                            android.util.Log.d("AdMob", "Interstitial dismissed");
                            interstitialAd = null;
                            new Handler().postDelayed(() -> loadInterstitialAd(), 500);
                        }
                        
                        @Override
                        public void onAdFailedToShowFullScreenContent(com.google.android.gms.ads.AdError adError) {
                            android.util.Log.e("AdMob", "Interstitial failed to show: " + adError.getMessage());
                            interstitialAd = null;
                            new Handler().postDelayed(() -> loadInterstitialAd(), 1000);
                        }
                    });
                }
                
                @Override
                public void onAdFailedToLoad(LoadAdError loadAdError) {
                    isLoadingInterstitial = false;
                    interstitialAd = null;
                    interstitialRetryCount++;
                    
                    android.util.Log.e("AdMob", "❌ Interstitial failed: " + loadAdError.getMessage() + 
                                      " (Code: " + loadAdError.getCode() + ", Retry: " + interstitialRetryCount + ")");
                    
                    // Code 3 = NO_FILL: Switch to test ads after 2 retries
                    if (loadAdError.getCode() == 3 && interstitialRetryCount >= 2 && !useTestAds) {
                        android.util.Log.w("AdMob", "⚠️ No fill for interstitial - switching to TEST ads");
                        Toast.makeText(HomeActivity.this, "Using test ads (low inventory)", Toast.LENGTH_LONG).show();
                        useTestAds = true;
                        interstitialRetryCount = 0;
                        new Handler().postDelayed(() -> loadInterstitialAd(), 2000);
                        return;
                    }
                    
                    // Regular retry logic
                    if (interstitialRetryCount < MAX_RETRY_COUNT) {
                        long baseDelay = (loadAdError.getCode() == 3) ? 5000 : 3000;
                        long jitter = (long) (Math.random() * 500);
                        long delayMillis = baseDelay + jitter;
                        android.util.Log.d("AdMob", "🔄 Retrying interstitial in " + delayMillis + "ms...");
                        new Handler().postDelayed(() -> loadInterstitialAd(), delayMillis);
                    } else {
                        android.util.Log.e("AdMob", "❌ Max interstitial retries reached");
                        Toast.makeText(HomeActivity.this, "Interstitial ads temporarily unavailable", Toast.LENGTH_SHORT).show();
                    }
                }
            });
    }

    private void loadRewardedAd() {
        if (isLoadingRewarded) return;
        
        isLoadingRewarded = true;
        rewardedLoadStart = System.currentTimeMillis();
        
        // Determine which ad unit to use
        String adUnitId = useTestAds ? TEST_REWARDED : REWARDED_AD_UNIT;
        android.util.Log.d("AdMob", "🔄 Loading rewarded ad..." + (useTestAds ? " (TEST MODE)" : ""));
        
        AdRequest adRequest = new AdRequest.Builder().build();
        RewardedAd.load(this, adUnitId, adRequest,
            new RewardedAdLoadCallback() {
                @Override
                public void onAdLoaded(RewardedAd ad) {
                    isLoadingRewarded = false;
                    rewardedAd = ad;
                    rewardedRetryCount = 0;
                    
                    long loadTime = System.currentTimeMillis() - rewardedLoadStart;
                    android.util.Log.d("AdMob", "✅ Rewarded ad loaded in " + loadTime + "ms" + (useTestAds ? " (TEST)" : ""));
                    
                    if (useTestAds) {
                        Toast.makeText(HomeActivity.this, "Using test rewarded ads", Toast.LENGTH_SHORT).show();
                    }
                }
                
                @Override
                public void onAdFailedToLoad(LoadAdError loadAdError) {
                    isLoadingRewarded = false;
                    rewardedAd = null;
                    rewardedRetryCount++;
                    
                    android.util.Log.e("AdMob", "❌ Rewarded failed: " + loadAdError.getMessage() + 
                                      " (Code: " + loadAdError.getCode() + ", Retry: " + rewardedRetryCount + ")");
                    
                    // Code 3 = NO_FILL: Switch to test ads after 2 retries
                    if (loadAdError.getCode() == 3 && rewardedRetryCount >= 2 && !useTestAds) {
                        android.util.Log.w("AdMob", "⚠️ No fill for rewarded - switching to TEST ads");
                        Toast.makeText(HomeActivity.this, "Using test ads (low inventory)", Toast.LENGTH_LONG).show();
                        useTestAds = true;
                        rewardedRetryCount = 0;
                        new Handler().postDelayed(() -> loadRewardedAd(), 2000);
                        return;
                    }
                    
                    // Regular retry logic
                    if (rewardedRetryCount < MAX_RETRY_COUNT) {
                        long baseDelay = (loadAdError.getCode() == 3) ? 5000 : 4000;
                        baseDelay = baseDelay * Math.min(rewardedRetryCount, 2);
                        long jitter = (long) (Math.random() * 800);
                        long delayMillis = Math.min(baseDelay + jitter, 16000);
                        
                        android.util.Log.d("AdMob", "🔄 Retrying rewarded in " + delayMillis + "ms...");
                        new Handler().postDelayed(() -> loadRewardedAd(), delayMillis);
                    } else {
                        android.util.Log.e("AdMob", "❌ Max rewarded retries reached");
                        Toast.makeText(HomeActivity.this, "Rewarded ads temporarily unavailable", Toast.LENGTH_SHORT).show();
                    }
                }
            });
    }
    
    private void showBonusDialog() {
        try {
            android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
            builder.setTitle("🎁 Bonus & Achievements");
            
            // Create a custom message layout
            LinearLayout layout = new LinearLayout(this);
            layout.setOrientation(LinearLayout.VERTICAL);
            layout.setPadding(50, 40, 50, 40);
            
            TextView messageView = new TextView(this);
            messageView.setText("Choose what you'd like to do:\n\n" +
                    "🎬 Watch a short ad and earn 100 bonus points!\n\n" +
                    "🏆 View your achievements and progress\n\n" +
                    "Current Total Score: " + prefs.getInt("total_score", 0));
            messageView.setTextSize(16);
            messageView.setTextColor(Color.parseColor("#333333"));
            layout.addView(messageView);
            
            builder.setView(layout);
            builder.setCancelable(true);
            
            builder.setPositiveButton("🎬 Watch Ad & Earn Points", (dialog, which) -> {
                try {
                    dialog.dismiss();
                    new Handler().postDelayed(() -> {
                        try {
                            showRewardedAd();
                        } catch (Exception e) {
                            Toast.makeText(HomeActivity.this, "Unable to load ad", Toast.LENGTH_SHORT).show();
                        }
                    }, 300);
                } catch (Exception e) {
                    Toast.makeText(HomeActivity.this, "Error occurred", Toast.LENGTH_SHORT).show();
                }
            });
            
            builder.setNegativeButton("🏆 View Achievements", (dialog, which) -> {
                try {
                    dialog.dismiss();
                    new Handler().postDelayed(() -> {
                        try {
                            startActivity(new Intent(HomeActivity.this, AchievementsActivity.class));
                        } catch (Exception e) {
                            Toast.makeText(HomeActivity.this, "Unable to open achievements", Toast.LENGTH_SHORT).show();
                        }
                    }, 300);
                } catch (Exception e) {
                    Toast.makeText(HomeActivity.this, "Error occurred", Toast.LENGTH_SHORT).show();
                }
            });
            
            builder.setNeutralButton("Cancel", (dialog, which) -> dialog.dismiss());
            
            android.app.AlertDialog dialog = builder.create();
            dialog.show();
            
            // Make sure buttons are visible and clickable - with delay
            new Handler().postDelayed(() -> {
                try {
                    if (dialog.getButton(android.app.AlertDialog.BUTTON_POSITIVE) != null) {
                        dialog.getButton(android.app.AlertDialog.BUTTON_POSITIVE).setTextColor(Color.parseColor("#4CAF50"));
                    }
                    if (dialog.getButton(android.app.AlertDialog.BUTTON_NEGATIVE) != null) {
                        dialog.getButton(android.app.AlertDialog.BUTTON_NEGATIVE).setTextColor(Color.parseColor("#2196F3"));
                    }
                } catch (Exception e) {
                    // Ignore button color errors
                }
            }, 100);
        } catch (Exception e) {
            Toast.makeText(this, "Unable to show dialog", Toast.LENGTH_SHORT).show();
        }
    }
    
    private void showRewardedAd() {
        if (rewardedAd != null) {
            try {
                long adShowStart = System.currentTimeMillis(); // Track show time
                
                rewardedAd.show(HomeActivity.this, new OnUserEarnedRewardListener() {
                    @Override
                    public void onUserEarnedReward(RewardItem rewardItem) {
                        long adShowDuration = System.currentTimeMillis() - adShowStart;
                        // Log ad show duration for analytics
                        
                        // User earned reward - give bonus points
                        int bonusPoints = 100;
                        int currentScore = prefs.getInt("total_score", 0);
                        prefs.edit().putInt("total_score", currentScore + bonusPoints).apply();
                        
                        Toast.makeText(HomeActivity.this, 
                            "🎁 Bonus! You earned " + bonusPoints + " points!", 
                            Toast.LENGTH_LONG).show();
                        
                        playSuccessSound();
                        loadUserStats();
                        
                        // Show achievements after earning bonus with faster response
                        new Handler().postDelayed(() -> {
                            try {
                                startActivity(new Intent(HomeActivity.this, AchievementsActivity.class));
                            } catch (Exception e) {
                                // Handle activity start error
                            }
                        }, 1500); // Reduced from 2000ms for better responsiveness
                        
                        // Load next rewarded ad asynchronously
                        new Handler().postDelayed(() -> loadRewardedAd(), 100);
                    }
                });
            
                // Set fullscreen callback
                rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                    @Override
                    public void onAdDismissedFullScreenContent() {
                        // Ad dismissed - load next ad with optimized timing
                        rewardedAd = null;
                        new Handler().postDelayed(() -> loadRewardedAd(), 200);
                    }
                    
                    @Override
                    public void onAdFailedToShowFullScreenContent(com.google.android.gms.ads.AdError adError) {
                        // Ad failed to show - open achievements anyway for better UX
                        rewardedAd = null;
                        Toast.makeText(HomeActivity.this, "Ad not available - opening Achievements", Toast.LENGTH_SHORT).show();
                        
                        // Show achievements immediately without delay
                        try {
                            startActivity(new Intent(HomeActivity.this, AchievementsActivity.class));
                        } catch (Exception e) {
                            // Handle activity start error
                        }
                        
                        // Retry loading in background after show failure
                        new Handler().postDelayed(() -> loadRewardedAd(), 2000);
                    }
                });
            } catch (Exception e) {
                // Handle ad show exception gracefully
                rewardedAd = null;
                Toast.makeText(this, "Opening Achievements...", Toast.LENGTH_SHORT).show();
                try {
                    startActivity(new Intent(this, AchievementsActivity.class));
                } catch (Exception ex) {
                    // Handle activity start error
                }
                // Retry loading with delay
                new Handler().postDelayed(() -> loadRewardedAd(), 1500);
            }
        } else {
            // No ad available - show dialog to try again or view achievements
            android.app.AlertDialog.Builder builder = new android.app.AlertDialog.Builder(this);
            builder.setTitle("⏳ Loading Bonus Ad");
            
            LinearLayout layout = new LinearLayout(this);
            layout.setOrientation(LinearLayout.VERTICAL);
            layout.setPadding(50, 40, 50, 40);
            
            TextView messageView = new TextView(this);
            messageView.setText("The bonus ad is still loading...\n\n" +
                    "Ads usually take 5-10 seconds to load when you first open the app.\n\n" +
                    "You can:\n" +
                    "• Wait a moment and try again\n" +
                    "• View your achievements now");
            messageView.setTextSize(15);
            messageView.setTextColor(Color.parseColor("#555555"));
            layout.addView(messageView);
            
            builder.setView(layout);
            builder.setCancelable(true);
            
            builder.setPositiveButton("🏆 View Achievements Now", (dialog, which) -> {
                dialog.dismiss();
                new Handler().postDelayed(() -> 
                    startActivity(new Intent(this, AchievementsActivity.class)), 200);
            });
            
            builder.setNegativeButton("⏳ Wait & Try Again", (dialog, which) -> {
                dialog.dismiss();
                Toast.makeText(this, "Ad will be ready in a moment...", Toast.LENGTH_SHORT).show();
                loadRewardedAd();
            });
            
            builder.setNeutralButton("Cancel", (dialog, which) -> dialog.dismiss());
            
            android.app.AlertDialog dialog = builder.create();
            dialog.show();
            
            // Color the buttons
            dialog.getButton(android.app.AlertDialog.BUTTON_POSITIVE).setTextColor(Color.parseColor("#4CAF50"));
            dialog.getButton(android.app.AlertDialog.BUTTON_NEGATIVE).setTextColor(Color.parseColor("#FF9800"));
        }
    }

    private void initializeUI() {
        titleText = findViewById(R.id.titleText);
        subtitleText = findViewById(R.id.subtitleText);
        categoriesGrid = findViewById(R.id.categoriesGrid);
        settingsBtn = findViewById(R.id.settingsBtn);
        scoresBtn = findViewById(R.id.scoresBtn);
        achievementsBtn = findViewById(R.id.achievementsBtn);
        statsLayout = findViewById(R.id.statsLayout);
        totalScoreText = findViewById(R.id.totalScoreText);
        gamesPlayedText = findViewById(R.id.gamesPlayedText);
        averageScoreText = findViewById(R.id.averageScoreText);

        // Create category cards dynamically
        createCategoryCards();
        
        // Setup button listeners
        setupButtonListeners();
    }

    private void createCategoryCards() {
        categoriesGrid.removeAllViews();
        
        for (int i = 0; i < categories.length; i++) {
            CardView categoryCard = createCategoryCard(i);
            categoriesGrid.addView(categoryCard);
        }
    }

    private CardView createCategoryCard(int index) {
        CardView card = new CardView(this);
        
        // Card layout parameters (2 columns)
        GridLayout.LayoutParams cardParams = new GridLayout.LayoutParams();
        cardParams.width = 0;
        cardParams.height = GridLayout.LayoutParams.WRAP_CONTENT;
        cardParams.columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f);
        cardParams.setMargins(12, 12, 12, 12);
        card.setLayoutParams(cardParams);
        
        // Enhanced card styling
        card.setCardElevation(12f);
        card.setRadius(24f);
        card.setCardBackgroundColor(Color.WHITE);
        card.setMaxCardElevation(16f);
        card.setUseCompatPadding(true);
        
        // Create card content
        LinearLayout cardContent = new LinearLayout(this);
        cardContent.setOrientation(LinearLayout.VERTICAL);
        cardContent.setPadding(20, 36, 20, 36);
        cardContent.setGravity(android.view.Gravity.CENTER);
        
        // Create varied gradient backgrounds for visual appeal
        String[][] gradientColors = {
            {"#667eea", "#764ba2"}, // Purple
            {"#f093fb", "#f5576c"}, // Pink-Red
            {"#4facfe", "#00f2fe"}, // Blue
            {"#43e97b", "#38f9d7"}, // Green-Cyan
            {"#fa709a", "#fee140"}, // Pink-Yellow
            {"#30cfd0", "#330867"}, // Cyan-Purple
            {"#a8edea", "#fed6e3"}, // Light Cyan-Pink
            {"#ff9a56", "#ff6a88"}, // Orange-Pink
            {"#fbc2eb", "#a6c1ee"}, // Light Purple
            {"#fdcbf1", "#e6dee9"}, // Pink-Gray
            {"#a1c4fd", "#c2e9fb"}, // Light Blue
            {"#d299c2", "#fef9d7"}, // Purple-Yellow
            {"#89f7fe", "#66a6ff"}  // Cyan-Blue
        };
        
        int colorIndex = index % gradientColors.length;
        GradientDrawable gradient = new GradientDrawable();
        gradient.setColors(new int[]{
            Color.parseColor(gradientColors[colorIndex][0]), 
            Color.parseColor(gradientColors[colorIndex][1])
        });
        gradient.setOrientation(GradientDrawable.Orientation.TL_BR);
        gradient.setCornerRadius(24f);
        cardContent.setBackground(gradient);
        
        // Emoji icon with shadow effect
        TextView emoji = new TextView(this);
        emoji.setText(categories[index][0]);
        emoji.setTextSize(52);
        emoji.setGravity(android.view.Gravity.CENTER);
        emoji.setShadowLayer(8f, 0f, 4f, Color.parseColor("#40000000"));
        
        // Category title with enhanced styling
        TextView title = new TextView(this);
        title.setText(categories[index][1]);
        title.setTextSize(19);
        title.setTextColor(Color.WHITE);
        title.setTypeface(null, android.graphics.Typeface.BOLD);
        title.setGravity(android.view.Gravity.CENTER);
        title.setPadding(0, 20, 0, 10);
        title.setShadowLayer(4f, 0f, 2f, Color.parseColor("#60000000"));
        
        // Category description with improved readability
        TextView description = new TextView(this);
        description.setText(categories[index][2]);
        description.setTextSize(13);
        description.setTextColor(Color.parseColor("#F5F5F5"));
        description.setGravity(android.view.Gravity.CENTER);
        description.setPadding(8, 0, 8, 0);
        description.setAlpha(0.95f);
        description.setLineSpacing(4f, 1f);
        
        // Add views to card
        cardContent.addView(emoji);
        cardContent.addView(title);
        cardContent.addView(description);
        card.addView(cardContent);
        
        // Set click listener
        final int categoryIndex = index;
        card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playClickSound();
                
                // Show interstitial ad occasionally
                if (categoryIndex % 3 == 0 && interstitialAd != null) {
                    try {
                        interstitialAd.show(HomeActivity.this);
                        interstitialAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                            @Override
                            public void onAdDismissedFullScreenContent() {
                                interstitialAd = null;
                                startQuiz(categoryIndex);
                                loadInterstitialAd();
                            }
                            
                            @Override
                            public void onAdFailedToShowFullScreenContent(com.google.android.gms.ads.AdError adError) {
                                interstitialAd = null;
                                startQuiz(categoryIndex);
                                loadInterstitialAd();
                            }
                        });
                    } catch (Exception e) {
                        startQuiz(categoryIndex);
                        loadInterstitialAd();
                    }
                } else {
                    startQuiz(categoryIndex);
                    if (interstitialAd == null) {
                        loadInterstitialAd();
                    }
                }
            }
        });
        
        return card;
    }

    private void setupButtonListeners() {
        settingsBtn.setOnClickListener(v -> {
            playClickSound();
            startActivity(new Intent(this, SettingsActivity.class));
        });
        
        scoresBtn.setOnClickListener(v -> {
            playClickSound();
            startActivity(new Intent(this, ScoreActivity.class));
        });
        
        achievementsBtn.setOnClickListener(v -> {
            playClickSound();
            showBonusDialog();
        });
    }

    private void startQuiz(int categoryIndex) {
        Intent intent = new Intent(this, MainActivity.class);
        // Pass the reliable category key (index 3) instead of display name (index 1)
        intent.putExtra("category", categories[categoryIndex][3]); // Use category key
        intent.putExtra("category_display", categories[categoryIndex][1]); // Also pass display name
        intent.putExtra("category_index", categoryIndex);
        
        // Get selected difficulty
        String difficulty = null;
        int selectedId = difficultyRadioGroup.getCheckedRadioButtonId();
        if (selectedId == R.id.easyRadio) {
            difficulty = "Easy";
        } else if (selectedId == R.id.mediumRadio) {
            difficulty = "Medium";
        } else if (selectedId == R.id.hardRadio) {
            difficulty = "Hard";
        }
        intent.putExtra("difficulty", difficulty);
        
        startActivity(intent);
    }
    
    private void setupDailyChallenge() {
        dailyChallengeCard = findViewById(R.id.dailyChallengeCard);
        dailyChallengeCategory = findViewById(R.id.dailyChallengeCategory);
        dailyChallengeDifficulty = findViewById(R.id.dailyChallengeDifficulty);
        dailyChallengeStatus = findViewById(R.id.dailyChallengeStatus);
        dailyChallengeStreak = findViewById(R.id.dailyChallengeStreak);
        startDailyChallengeBtn = findViewById(R.id.startDailyChallengeBtn);
        
        DailyChallengeManager.DailyChallenge challenge = dailyChallengeManager.getTodayChallenge();
        
        // Update UI
        dailyChallengeCategory.setText(dailyChallengeManager.getCategoryDisplayName(challenge.getCategory()));
        dailyChallengeDifficulty.setText("Difficulty: " + challenge.getDifficulty());
        dailyChallengeStreak.setText("🔥 " + dailyChallengeManager.getCurrentStreak());
        
        if (challenge.isCompleted()) {
            startDailyChallengeBtn.setText("COMPLETED ✓");
            startDailyChallengeBtn.setEnabled(false);
            startDailyChallengeBtn.setAlpha(0.6f);
            dailyChallengeStatus.setText("Best Score: " + challenge.getBestScore() + " • Come back tomorrow!");
        } else {
            startDailyChallengeBtn.setText("START CHALLENGE");
            startDailyChallengeBtn.setEnabled(true);
            startDailyChallengeBtn.setAlpha(1f);
            dailyChallengeStatus.setText("Complete today's challenge!");
        }
        
        startDailyChallengeBtn.setOnClickListener(v -> {
            playClickSound();
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra("category", challenge.getCategory());
            intent.putExtra("category_display", dailyChallengeManager.getCategoryDisplayName(challenge.getCategory()));
            intent.putExtra("difficulty", challenge.getDifficulty());
            intent.putExtra("isDailyChallenge", true);
            startActivity(intent);
        });
    }
    
    private void setupNavigationDrawer() {
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        menuButton = findViewById(R.id.menuButton);
        
        // Open drawer on menu button click
        menuButton.setOnClickListener(v -> {
            playClickSound();
            drawerLayout.openDrawer(GravityCompat.START);
        });
        
        // Handle navigation item clicks
        navigationView.setNavigationItemSelectedListener(item -> {
            int id = item.getItemId();
            
            if (id == R.id.nav_home) {
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (id == R.id.nav_daily_challenge) {
                // Scroll to daily challenge card
                dailyChallengeCard.requestFocus();
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (id == R.id.nav_achievements) {
                showBonusDialog();
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (id == R.id.nav_statistics) {
                startActivity(new Intent(this, ScoreActivity.class));
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (id == R.id.nav_settings) {
                showSettingsDialog();
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (id == R.id.nav_share) {
                shareApp();
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (id == R.id.nav_about) {
                showAboutDialog();
                drawerLayout.closeDrawer(GravityCompat.START);
            }
            
            return true;
        });
    }
    
    private void showSettingsDialog() {
        boolean soundEnabled = prefs.getBoolean("sound_enabled", true);
        
        new androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("⚙️ Settings")
            .setMessage("Sound Effects: " + (soundEnabled ? "ON" : "OFF"))
            .setPositiveButton("Toggle Sound", (dialog, which) -> {
                boolean newState = !soundEnabled;
                prefs.edit().putBoolean("sound_enabled", newState).apply();
                Toast.makeText(this, "Sound " + (newState ? "enabled" : "disabled"), Toast.LENGTH_SHORT).show();
            })
            .setNegativeButton("Close", null)
            .show();
    }
    
    private void shareApp() {
        Intent shareIntent = new Intent(Intent.ACTION_SEND);
        shareIntent.setType("text/plain");
        shareIntent.putExtra(Intent.EXTRA_SUBJECT, "Bible Quiz App");
        shareIntent.putExtra(Intent.EXTRA_TEXT, 
            "Test your Biblical knowledge with Bible Quiz! 📖\n\n" +
            "Features:\n" +
            "✅ 50+ questions per category\n" +
            "✅ Daily challenges with streaks\n" +
            "✅ 17 achievements to unlock\n" +
            "✅ Multiple difficulty levels\n\n" +
            "Download now and challenge yourself!");
        startActivity(Intent.createChooser(shareIntent, "Share Bible Quiz"));
    }
    
    private void showAboutDialog() {
        new androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("ℹ️ About Bible Quiz")
            .setMessage(
                "📖 Bible Quiz v1.0\n\n" +
                "Test your knowledge of the Holy Bible with challenging quizzes from 12 different categories.\n\n" +
                "Features:\n" +
                "• 50+ questions per category\n" +
                "• Easy, Medium, Hard difficulty levels\n" +
                "• Daily challenges with streaks\n" +
                "• 17 achievements to unlock\n" +
                "• Mixed mode for variety\n" +
                "• Hint system and answer review\n\n" +
                "May God bless your learning journey! 🙏"
            )
            .setPositiveButton("OK", null)
            .show();
    }

    private void loadUserStats() {
        int totalScore = prefs.getInt("total_score", 0);
        int gamesPlayed = prefs.getInt("games_played", 0);
        float averageScore = gamesPlayed > 0 ? (float) totalScore / gamesPlayed : 0f;
        
        totalScoreText.setText(String.valueOf(totalScore));
        gamesPlayedText.setText(String.valueOf(gamesPlayed));
        averageScoreText.setText(String.format("%.1f", averageScore));
    }

    private void setupSounds() {
        try {
            // TODO: Add custom sound files to res/raw folder
            clickSound = null; // MediaPlayer.create(this, R.raw.click_sound);
            successSound = null; // MediaPlayer.create(this, R.raw.success_sound);
        } catch (Exception e) {
            // Handle sound loading gracefully
        }
    }

    private void setupBackgroundMusic() {
        try {
            // Create background music player
            // Note: Add R.raw.ambient_background file (MP3/OGG) when available
            // For now, gracefully skip if audio file doesn't exist
            int audioResourceId = getResources().getIdentifier("ambient_background", "raw", getPackageName());
            if (audioResourceId != 0) {
                backgroundMusic = MediaPlayer.create(this, audioResourceId);
                if (backgroundMusic != null) {
                    backgroundMusic.setLooping(true);
                    backgroundMusic.setVolume(0.3f, 0.3f); // 30% volume (lower than SFX)
                    
                    // Start playing if music is enabled in settings
                    if (prefs.getBoolean("music_enabled", true)) {
                        backgroundMusic.start();
                    }
                }
            }
        } catch (Exception e) {
            // Background music is optional, gracefully handle if not available
        }
    }

    private void resumeBackgroundMusic() {
        try {
            if (backgroundMusic != null && !backgroundMusic.isPlaying()) {
                if (prefs.getBoolean("music_enabled", true)) {
                    backgroundMusic.start();
                }
            }
        } catch (Exception e) {
            // Handle gracefully
        }
    }

    private void pauseBackgroundMusic() {
        try {
            if (backgroundMusic != null && backgroundMusic.isPlaying()) {
                backgroundMusic.pause();
            }
        } catch (Exception e) {
            // Handle gracefully
        }
    }

    public void toggleBackgroundMusic() {
        try {
            boolean musicEnabled = prefs.getBoolean("music_enabled", true);
            prefs.edit().putBoolean("music_enabled", !musicEnabled).apply();
            
            if (backgroundMusic != null) {
                if (!musicEnabled) {
                    // Music was disabled, now enable it
                    backgroundMusic.start();
                } else {
                    // Music was enabled, now disable it
                    backgroundMusic.pause();
                }
            }
        } catch (Exception e) {
            // Handle gracefully
        }
    }

    private void playClickSound() {
        if (clickSound != null && prefs.getBoolean("sound_enabled", true)) {
            try {
                clickSound.start();
            } catch (Exception e) {
                // Handle playback gracefully
            }
        }
    }
    
    private void playSuccessSound() {
        if (successSound != null && prefs.getBoolean("sound_enabled", true)) {
            try {
                successSound.start();
            } catch (Exception e) {
                // Handle playback gracefully
            }
        }
    }

    private void animateEntrance() {
        // Simple fade-in animation
        titleText.setAlpha(0f);
        subtitleText.setAlpha(0f);
        categoriesGrid.setAlpha(0f);
        
        titleText.animate().alpha(1f).setDuration(800);
        subtitleText.animate().alpha(1f).setDuration(1000).setStartDelay(200);
        categoriesGrid.animate().alpha(1f).setDuration(1200).setStartDelay(400);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadUserStats(); // Refresh stats when returning from quiz
        
        // Resume background music
        resumeBackgroundMusic();
        
        // Resume banner ad first
        if (bannerAd != null) {
            bannerAd.resume();
        }
        
        // Smart ad preloading on resume
        // Load interstitial immediately if not loaded
        if (interstitialAd == null && !isLoadingInterstitial) {
            interstitialRetryCount = 0;
            // Short delay to prevent UI blocking
            new Handler().postDelayed(() -> loadInterstitialAd(), 100);
        }
        
        // Load rewarded ad with slightly longer delay (higher priority than interstitial)
        if (rewardedAd == null && !isLoadingRewarded) {
            rewardedRetryCount = 0;
            new Handler().postDelayed(() -> loadRewardedAd(), 300);
        }
    }
    
    @Override
    protected void onPause() {
        // Pause background music
        pauseBackgroundMusic();
        
        // Pause banner ad to save resources
        if (bannerAd != null) {
            bannerAd.pause();
        }
        super.onPause();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        
        // Stop and release background music
        try {
            if (backgroundMusic != null) {
                if (backgroundMusic.isPlaying()) {
                    backgroundMusic.stop();
                }
                backgroundMusic.release();
                backgroundMusic = null;
            }
        } catch (Exception e) {
            // Handle gracefully
        }
        
        // Cancel any pending ad loads to prevent memory leaks
        isLoadingBanner = false;
        isLoadingInterstitial = false;
        isLoadingRewarded = false;
        
        // Properly destroy banner ad
        if (bannerAd != null) {
            try {
                bannerAd.destroy();
            } catch (Exception e) {
                // Handle destroy error
            }
            bannerAd = null;
        }
        
        // Release interstitial and rewarded ad references
        interstitialAd = null;
        rewardedAd = null;
        
        // Release audio resources
        if (clickSound != null) {
            try {
                clickSound.release();
            } catch (Exception e) {
                // Handle release error
            }
            clickSound = null;
        }
        if (successSound != null) {
            try {
                successSound.release();
            } catch (Exception e) {
                // Handle release error
            }
            successSound = null;
        }
    }
}
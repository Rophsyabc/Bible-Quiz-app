package com.gransoar.biblequiz;

import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;

import java.util.ArrayList;
import java.util.List;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ScoreActivity extends AppCompatActivity {

    private RecyclerView recyclerViewScores;
    private TextView emptyText;
    private Button clearScoresBtn;
    private AdView bannerAd;
    // private BibleQuizDatabase database; // Temporarily disabled
    private ScoreAdapter adapter;
    private List<Score> scoreList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);
        
        initializeUI();
        initializeAds();
        setupRecyclerView();
        loadScores();
    }

    private void initializeUI() {
        recyclerViewScores = findViewById(R.id.recyclerViewScores);
        emptyText = findViewById(R.id.emptyText);
        clearScoresBtn = findViewById(R.id.clearScoresBtn);
        bannerAd = findViewById(R.id.adView);
        
        // database = BibleQuizDatabase.getInstance(this); // Temporarily disabled
        
        clearScoresBtn.setOnClickListener(v -> {
            clearAllScores();
        });
    }

    private void initializeAds() {
        MobileAds.initialize(this, initializationStatus -> {
            AdRequest adRequest = new AdRequest.Builder().build();
            bannerAd.loadAd(adRequest);
        });
    }

    private void setupRecyclerView() {
        scoreList = new ArrayList<>();
        adapter = new ScoreAdapter(scoreList);
        recyclerViewScores.setLayoutManager(new LinearLayoutManager(this));
        recyclerViewScores.setAdapter(adapter);
    }

    private void loadScores() {
        try {
            // List<Score> scores = database.scoreDao().getTopScores(50); // Temporarily disabled
            List<Score> scores = new ArrayList<>(); // Temporary empty list
            scoreList.clear();
            scoreList.addAll(scores);
            adapter.notifyDataSetChanged();
            
            if (scoreList.isEmpty()) {
                recyclerViewScores.setVisibility(android.view.View.GONE);
                emptyText.setVisibility(android.view.View.VISIBLE);
            } else {
                recyclerViewScores.setVisibility(android.view.View.VISIBLE);
                emptyText.setVisibility(android.view.View.GONE);
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error loading scores", Toast.LENGTH_SHORT).show();
        }
    }

    private void clearAllScores() {
        try {
            // database.scoreDao().deleteAllScores(); // Temporarily disabled
            scoreList.clear();
            adapter.notifyDataSetChanged();
            recyclerViewScores.setVisibility(android.view.View.GONE);
            emptyText.setVisibility(android.view.View.VISIBLE);
            Toast.makeText(this, "All scores cleared! 🗑️", Toast.LENGTH_SHORT).show();
        } catch (Exception e) {
            Toast.makeText(this, "Error clearing scores", Toast.LENGTH_SHORT).show();
        }
    }

    private class ScoreAdapter extends RecyclerView.Adapter<ScoreAdapter.ScoreViewHolder> {
        private List<Score> scores;

        public ScoreAdapter(List<Score> scores) {
            this.scores = scores;
        }

        @Override
        public ScoreViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
            android.view.View itemView = getLayoutInflater().inflate(R.layout.item_score, parent, false);
            
            // Add margin to the card
            RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(
                RecyclerView.LayoutParams.MATCH_PARENT, 
                RecyclerView.LayoutParams.WRAP_CONTENT);
            layoutParams.setMargins(32, 16, 32, 16);
            itemView.setLayoutParams(layoutParams);
            
            return new ScoreViewHolder(itemView);
        }

        @Override
        public void onBindViewHolder(ScoreViewHolder holder, int position) {
            Score score = scores.get(position);
            
            // Find views using findViewById
            TextView rankText = holder.itemView.findViewById(R.id.rankText);
            TextView scoreText = holder.itemView.findViewById(R.id.scoreText);
            TextView categoryText = holder.itemView.findViewById(R.id.categoryText);
            TextView dateText = holder.itemView.findViewById(R.id.dateText);
            
            // Set content
            rankText.setText("#" + (position + 1));
            scoreText.setText("Score: " + score.getScore());
            categoryText.setText("Category: " + score.getCategory());
            
            String dateStr = new SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
                .format(new Date(score.getTimestamp()));
            dateText.setText(dateStr);
        }

        @Override
        public int getItemCount() {
            return scores.size();
        }

        class ScoreViewHolder extends RecyclerView.ViewHolder {
            public ScoreViewHolder(android.view.View itemView) {
                super(itemView);
            }
        }
    }
}
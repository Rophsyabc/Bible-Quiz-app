package com.gransoar.biblequiz;

import android.app.Activity;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.os.Bundle;
import android.widget.ScrollView;
import android.widget.TextView;

public class DiagnosticActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try {
            // Create diagnostic display
            ScrollView scrollView = new ScrollView(this);
            TextView diagnosticText = new TextView(this);
            diagnosticText.setPadding(20, 20, 20, 20);
            diagnosticText.setTextSize(12);
            
            StringBuilder diagnostic = new StringBuilder();
            diagnostic.append("=== BIBLE QUIZ DIAGNOSTIC ===\n\n");
            diagnostic.append("✅ App Started Successfully!\n\n");
            
            // Device info
            diagnostic.append("📱 DEVICE INFO:\n");
            diagnostic.append("Android Version: ").append(Build.VERSION.RELEASE).append("\n");
            diagnostic.append("SDK Level: ").append(Build.VERSION.SDK_INT).append("\n");
            diagnostic.append("Device: ").append(Build.MANUFACTURER).append(" ").append(Build.MODEL).append("\n\n");
            
            // App info
            try {
                PackageInfo pInfo = getPackageManager().getPackageInfo(getPackageName(), 0);
                diagnostic.append("📦 APP INFO:\n");
                diagnostic.append("Version: ").append(pInfo.versionName).append("\n");
                diagnostic.append("Package: ").append(pInfo.packageName).append("\n\n");
            } catch (Exception e) {
                diagnostic.append("📦 APP INFO: Error getting package info\n\n");
            }
            
            // Test basic functionality
            diagnostic.append("🔧 FUNCTIONALITY TEST:\n");
            
            // Test class loading
            try {
                Class.forName("com.gransoar.biblequiz.MainActivity");
                diagnostic.append("✅ MainActivity class found\n");
            } catch (Exception e) {
                diagnostic.append("❌ MainActivity class error: ").append(e.getMessage()).append("\n");
            }
            
            try {
                Class.forName("com.gransoar.biblequiz.QuestionBank");
                diagnostic.append("✅ QuestionBank class found\n");
            } catch (Exception e) {
                diagnostic.append("❌ QuestionBank class error: ").append(e.getMessage()).append("\n");
            }
            
            diagnostic.append("\n🎯 NEXT STEPS:\n");
            diagnostic.append("If you can see this screen, the basic app is working!\n");
            diagnostic.append("Any crashes are likely in specific activities.\n\n");
            diagnostic.append("Tap anywhere to try starting the main quiz.\n");
            
            diagnosticText.setText(diagnostic.toString());
            scrollView.addView(diagnosticText);
            
            // Try to start main activity on tap
            diagnosticText.setOnClickListener(v -> {
                try {
                    android.content.Intent intent = new android.content.Intent(this, MinimalBibleQuiz.class);
                    startActivity(intent);
                } catch (Exception e) {
                    diagnosticText.append("\n\n❌ MAIN ACTIVITY ERROR:\n" + e.getMessage());
                }
            });
            
            setContentView(scrollView);
            
        } catch (Exception e) {
            // Last resort - show raw error
            TextView errorText = new TextView(this);
            errorText.setText("CRITICAL ERROR IN DIAGNOSTIC:\n" + e.toString());
            errorText.setPadding(20, 20, 20, 20);
            setContentView(errorText);
        }
    }
}
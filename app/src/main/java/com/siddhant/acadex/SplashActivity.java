package com.siddhant.acadex;

import android.content.Intent;
import android.graphics.drawable.AnimationDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class SplashActivity extends AppCompatActivity {

    private ImageView logoImage;
    private TextView appName, tagline, welcomeMessage;
    private ProgressBar loadingProgressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        logoImage = findViewById(R.id.logoImage);
        appName = findViewById(R.id.appName);
        tagline = findViewById(R.id.tagline);
        welcomeMessage = findViewById(R.id.welcomeMessage);
        loadingProgressBar = findViewById(R.id.loadingProgressBar);

        // Start animated background
        FrameLayout rootLayout = findViewById(R.id.rootLayout);
        AnimationDrawable animationDrawable = (AnimationDrawable) rootLayout.getBackground();
        animationDrawable.setEnterFadeDuration(1200);
        animationDrawable.setExitFadeDuration(1200);
        animationDrawable.start();

        // Animate logo: pop-in scale + fade-in
        logoImage.setScaleX(0.6f);
        logoImage.setScaleY(0.6f);
        logoImage.animate().alpha(1f).scaleX(1f).scaleY(1f).setDuration(1000).start();

        // Animate app name: fade-in + slide up
        appName.setTranslationY(50);
        appName.animate().alpha(1f).translationY(0).setDuration(900).setStartDelay(600).start();

        // Animate tagline: fade-in + slight slide up, delayed
        tagline.setTranslationY(30);
        tagline.animate().alpha(1f).translationY(0).setDuration(900).setStartDelay(1200).start();

        // Animate welcome message: fade-in + slight slide up, delayed more
        welcomeMessage.setTranslationY(30);
        welcomeMessage.animate().alpha(1f).translationY(0).setDuration(900).setStartDelay(1600).start();

        // Show progress bar after a small delay with fade-in
        loadingProgressBar.setAlpha(0f);
        loadingProgressBar.setVisibility(View.VISIBLE);
        loadingProgressBar.animate().alpha(0.8f).setDuration(700).setStartDelay(1800).start();

        // Move to next screen after 4 seconds
        new Handler().postDelayed(() -> {
            // Check if user is already logged in
            if (FirebaseAuth.getInstance().getCurrentUser() != null) {
                // User logged in -> go to Dashboard
                startActivity(new Intent(SplashActivity.this, DashboardActivity.class));
            } else {
                // No user logged in -> go to Login
                startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            }
            finish();
        }, 3500);
    }
}

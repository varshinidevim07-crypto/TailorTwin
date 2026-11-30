package com.example.tailortwin.auth;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;

import com.example.tailortwin.common.BaseActivity;
import com.example.tailortwin.dashboard.CustomerDashboardActivity;
import com.example.tailortwin.dashboard.TailorDashboardActivity;
import com.example.tailortwin.databinding.ActivitySplashBinding;
import com.example.tailortwin.models.User;
import com.example.tailortwin.utils.FirebaseAuthManager;

/**
 * SplashActivity presents TailorTwin branding and determines next navigation target
 * based on authenticated session state and user role.
 */
public class SplashActivity extends BaseActivity {

    private static final int SPLASH_DELAY_MS = 1500;
    private ActivitySplashBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySplashBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        // Apply smooth entrance fade animation to branding container
        Animation fadeIn = new AlphaAnimation(0f, 1f);
        fadeIn.setDuration(800);
        binding.layoutBranding.startAnimation(fadeIn);

        // Transition after branding pause
        new Handler(Looper.getMainLooper()).postDelayed(this::checkAuthAndNavigate, SPLASH_DELAY_MS);
    }

    private void checkAuthAndNavigate() {
        if (isFinishing()) return;

        FirebaseAuthManager authManager = FirebaseAuthManager.getInstance(this);

        if (authManager.isUserLoggedIn()) {
            User currentUser = authManager.getCurrentUser();
            if (currentUser != null && currentUser.isTailor()) {
                navigateTo(TailorDashboardActivity.class);
            } else {
                navigateTo(CustomerDashboardActivity.class);
            }
        } else {
            navigateTo(LoginActivity.class);
        }
    }

    private void navigateTo(Class<?> targetActivity) {
        Intent intent = new Intent(this, targetActivity);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        finish();
    }
}

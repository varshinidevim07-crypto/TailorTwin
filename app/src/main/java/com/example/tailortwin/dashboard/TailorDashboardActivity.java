package com.example.tailortwin.dashboard;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;

import com.example.tailortwin.R;
import com.example.tailortwin.auth.LoginActivity;
import com.example.tailortwin.common.BaseActivity;
import com.example.tailortwin.databinding.ActivityTailorDashboardBinding;
import com.example.tailortwin.models.User;
import com.example.tailortwin.tailor.CustomerDetailActivity;
import com.example.tailortwin.tailor.OrderListActivity;
import com.example.tailortwin.tailor.PatternReviewActivity;
import com.example.tailortwin.utils.FirebaseAuthManager;

/**
 * TailorDashboardActivity serves as the primary operational hub for Master Tailors.
 * Provides metrics overview, quick workflow entry points (orders, pattern reviews,
 * measurements, fabric estimation), and secure logout navigation.
 */
public class TailorDashboardActivity extends BaseActivity {

    private ActivityTailorDashboardBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityTailorDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loadTailorProfile();
        initListeners();
    }

    private void loadTailorProfile() {
        User user = sessionManager.getCurrentUser();
        if (user != null) {
            String name = user.getFullName();
            if (name != null && !name.isEmpty()) {
                binding.tvTailorName.setText("Hello, " + name);
            }
            if (user.getEmail() != null && !user.getEmail().isEmpty()) {
                binding.tvTailorEmail.setText(user.getEmail());
            }
        }
    }

    private void initListeners() {
        // Logout Button
        binding.btnLogout.setOnClickListener(v -> confirmLogout());

        // Quick Actions
        binding.cardActionOrders.setOnClickListener(v -> {
            Intent intent = new Intent(this, OrderListActivity.class);
            startActivity(intent);
        });

        binding.cardActionPatterns.setOnClickListener(v -> {
            Intent intent = new Intent(this, PatternReviewActivity.class);
            startActivity(intent);
        });

        binding.cardActionMeasurements.setOnClickListener(v -> {
            Intent intent = new Intent(this, CustomerDetailActivity.class);
            startActivity(intent);
        });

        binding.cardActionFabric.setOnClickListener(v -> showFabricEstimatorNotice());
    }

    private void confirmLogout() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.logout)
                .setMessage("Are you sure you want to log out of TailorTwin?")
                .setPositiveButton(R.string.logout, (dialog, which) -> {
                    FirebaseAuthManager.getInstance(this).logout();
                    Intent intent = new Intent(this, LoginActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                    finish();
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }

    private void showFabricEstimatorNotice() {
        new AlertDialog.Builder(this)
                .setTitle("Fabric Estimator")
                .setMessage("The automated fabric consumption calculator is integrated with Vaidehi's Python FastAPI backend algorithms. Coordinate with Vaidehi for real-time yardage API responses.")
                .setPositiveButton("OK", null)
                .show();
    }
}

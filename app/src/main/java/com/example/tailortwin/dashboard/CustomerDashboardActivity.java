package com.example.tailortwin.dashboard;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;

import com.example.tailortwin.R;
import com.example.tailortwin.auth.LoginActivity;
import com.example.tailortwin.common.BaseActivity;
import com.example.tailortwin.databinding.ActivityCustomerDashboardBinding;
import com.example.tailortwin.models.User;
import com.example.tailortwin.utils.FirebaseAuthManager;

/**
 * CustomerDashboardActivity serves as the home portal for customer users.
 * Provides integration entry points for Vaishnavi's CameraX photo capture
 * and measurement results display.
 */
public class CustomerDashboardActivity extends BaseActivity {

    private ActivityCustomerDashboardBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCustomerDashboardBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        loadCustomerProfile();
        initListeners();
    }

    private void loadCustomerProfile() {
        User user = sessionManager.getCurrentUser();
        if (user != null) {
            String name = user.getFullName();
            if (name != null && !name.isEmpty()) {
                binding.tvCustomerName.setText("Hello, " + name);
            }
            if (user.getEmail() != null && !user.getEmail().isEmpty()) {
                binding.tvCustomerEmail.setText(user.getEmail());
            }
        }
    }

    private void initListeners() {
        // Logout
        binding.btnCustomerLogout.setOnClickListener(v -> confirmLogout());

        // CameraX Body Scan Action (Vaishnavi's integration point)
        binding.btnStartScan.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("AI Body Scan (CameraX)")
                    .setMessage("The CameraX dual-angle photo capture interface is coordinated with Vaishnavi's module. Once Vaishnavi pushes CameraCaptureActivity, it will launch seamlessly from this button.")
                    .setPositiveButton("OK", null)
                    .show();
        });

        binding.cardCustomerFit.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("My Fit Profile")
                    .setMessage("Displays anthropometric body metrics extracted from photos and verified by the Master Tailor.")
                    .setPositiveButton("Close", null)
                    .show();
        });

        binding.cardCustomerOrders.setOnClickListener(v -> {
            new AlertDialog.Builder(this)
                    .setTitle("Track Orders")
                    .setMessage("Active custom tailoring orders tracked in real time via Vishnu's Firestore collection.")
                    .setPositiveButton("Close", null)
                    .show();
        });
    }

    private void confirmLogout() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.logout)
                .setMessage("Are you sure you want to log out?")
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
}

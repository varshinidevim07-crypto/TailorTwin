package com.example.tailortwin.auth;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;

import com.example.tailortwin.R;
import com.example.tailortwin.common.BaseActivity;
import com.example.tailortwin.dashboard.CustomerDashboardActivity;
import com.example.tailortwin.dashboard.TailorDashboardActivity;
import com.example.tailortwin.databinding.ActivityLoginBinding;
import com.example.tailortwin.databinding.DialogForgotPasswordBinding;
import com.example.tailortwin.models.User;
import com.example.tailortwin.utils.FirebaseAuthManager;
import com.example.tailortwin.utils.InputValidator;

/**
 * LoginActivity handles existing user sign in, client-side input validation,
 * password reset requests, and navigation to the registration screen.
 */
public class LoginActivity extends BaseActivity {

    private ActivityLoginBinding binding;
    private FirebaseAuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        authManager = FirebaseAuthManager.getInstance(this);

        initListeners();
    }

    private void initListeners() {
        binding.btnLogin.setOnClickListener(v -> performLogin());

        binding.tvForgotPassword.setOnClickListener(v -> showForgotPasswordDialog());

        binding.tvRegisterPrompt.setOnClickListener(v -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            startActivity(intent);
        });
    }

    private void performLogin() {
        // Clear previous error states
        binding.tilEmail.setError(null);
        binding.tilPassword.setError(null);

        String email = binding.etEmail.getText() != null ? binding.etEmail.getText().toString().trim() : "";
        String password = binding.etPassword.getText() != null ? binding.etPassword.getText().toString().trim() : "";

        boolean isValid = true;

        if (!InputValidator.isNotEmpty(email)) {
            binding.tilEmail.setError(getString(R.string.error_field_required));
            isValid = false;
        } else if (!InputValidator.isValidEmail(email)) {
            binding.tilEmail.setError(getString(R.string.error_invalid_email));
            isValid = false;
        }

        if (!InputValidator.isNotEmpty(password)) {
            binding.tilPassword.setError(getString(R.string.error_field_required));
            isValid = false;
        } else if (!InputValidator.isValidPassword(password)) {
            binding.tilPassword.setError(getString(R.string.error_password_too_short));
            isValid = false;
        }

        if (!isValid) {
            return;
        }

        showLoading(getString(R.string.loading));

        authManager.login(email, password, new FirebaseAuthManager.AuthCallback<User>() {
            @Override
            public void onSuccess(User user) {
                hideLoading();
                routeUserToDashboard(user);
            }

            @Override
            public void onError(String errorMessage) {
                hideLoading();
                showSnackbar(errorMessage != null ? errorMessage : getString(R.string.error_auth_failed));
            }
        });
    }

    private void showForgotPasswordDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        DialogForgotPasswordBinding dialogBinding = DialogForgotPasswordBinding.inflate(LayoutInflater.from(this));
        builder.setView(dialogBinding.getRoot());
        AlertDialog dialog = builder.create();

        // Pre-fill email if user already typed one
        String currentEmail = binding.etEmail.getText() != null ? binding.etEmail.getText().toString().trim() : "";
        if (!currentEmail.isEmpty()) {
            dialogBinding.etResetEmail.setText(currentEmail);
        }

        dialogBinding.btnCancelReset.setOnClickListener(v -> dialog.dismiss());

        dialogBinding.btnSendReset.setOnClickListener(v -> {
            String resetEmail = dialogBinding.etResetEmail.getText() != null ? dialogBinding.etResetEmail.getText().toString().trim() : "";
            if (!InputValidator.isValidEmail(resetEmail)) {
                dialogBinding.tilResetEmail.setError(getString(R.string.error_invalid_email));
                return;
            }
            dialogBinding.tilResetEmail.setError(null);
            dialog.dismiss();

            showLoading(getString(R.string.loading));
            authManager.sendPasswordReset(resetEmail, new FirebaseAuthManager.AuthCallback<Void>() {
                @Override
                public void onSuccess(Void result) {
                    hideLoading();
                    showSnackbar(getString(R.string.auth_reset_link_sent));
                }

                @Override
                public void onError(String errorMessage) {
                    hideLoading();
                    showSnackbar(errorMessage);
                }
            });
        });

        dialog.show();
    }

    private void routeUserToDashboard(User user) {
        Intent intent;
        if (user != null && user.isTailor()) {
            intent = new Intent(this, TailorDashboardActivity.class);
        } else {
            intent = new Intent(this, CustomerDashboardActivity.class);
        }
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        finish();
    }
}

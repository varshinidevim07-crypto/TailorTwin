package com.example.tailortwin.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.core.content.ContextCompat;

import com.example.tailortwin.R;
import com.example.tailortwin.common.BaseActivity;
import com.example.tailortwin.dashboard.CustomerDashboardActivity;
import com.example.tailortwin.dashboard.TailorDashboardActivity;
import com.example.tailortwin.databinding.ActivityRegisterBinding;
import com.example.tailortwin.models.User;
import com.example.tailortwin.utils.FirebaseAuthManager;
import com.example.tailortwin.utils.InputValidator;

/**
 * RegisterActivity facilitates new account registration, client-side data validation,
 * interactive role selection (Customer vs. Tailor), and profile initialization.
 */
public class RegisterActivity extends BaseActivity {

    private ActivityRegisterBinding binding;
    private FirebaseAuthManager authManager;
    private String selectedRole = User.ROLE_CUSTOMER; // Customer selected by default

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        authManager = FirebaseAuthManager.getInstance(this);

        updateRoleSelectionUI();
        initListeners();
    }

    private void initListeners() {
        // Role Selection Listeners
        binding.cardRoleCustomer.setOnClickListener(v -> {
            selectedRole = User.ROLE_CUSTOMER;
            updateRoleSelectionUI();
        });

        binding.cardRoleTailor.setOnClickListener(v -> {
            selectedRole = User.ROLE_TAILOR;
            updateRoleSelectionUI();
        });

        // Register Action
        binding.btnRegister.setOnClickListener(v -> performRegistration());

        // Navigation back to Login
        binding.tvLoginPrompt.setOnClickListener(v -> finish());
    }

    private void updateRoleSelectionUI() {
        int activeStrokeColor = ContextCompat.getColor(this, R.color.primary_accent);
        int inactiveStrokeColor = ContextCompat.getColor(this, R.color.border_color);

        if (User.ROLE_CUSTOMER.equalsIgnoreCase(selectedRole)) {
            // Customer Selected
            binding.cardRoleCustomer.setStrokeColor(activeStrokeColor);
            binding.cardRoleCustomer.setStrokeWidth(dpToPx(2));
            binding.innerRoleCustomer.setBackgroundResource(R.drawable.bg_role_card_selected);

            binding.cardRoleTailor.setStrokeColor(inactiveStrokeColor);
            binding.cardRoleTailor.setStrokeWidth(dpToPx(1));
            binding.innerRoleTailor.setBackgroundResource(R.drawable.bg_role_card_unselected);
        } else {
            // Tailor Selected
            binding.cardRoleTailor.setStrokeColor(activeStrokeColor);
            binding.cardRoleTailor.setStrokeWidth(dpToPx(2));
            binding.innerRoleTailor.setBackgroundResource(R.drawable.bg_role_card_selected);

            binding.cardRoleCustomer.setStrokeColor(inactiveStrokeColor);
            binding.cardRoleCustomer.setStrokeWidth(dpToPx(1));
            binding.innerRoleCustomer.setBackgroundResource(R.drawable.bg_role_card_unselected);
        }
    }

    private void performRegistration() {
        // Reset previous errors
        binding.tilName.setError(null);
        binding.tilEmail.setError(null);
        binding.tilPhone.setError(null);
        binding.tilPassword.setError(null);
        binding.tilConfirmPassword.setError(null);

        String fullName = binding.etName.getText() != null ? binding.etName.getText().toString().trim() : "";
        String email = binding.etEmail.getText() != null ? binding.etEmail.getText().toString().trim() : "";
        String phone = binding.etPhone.getText() != null ? binding.etPhone.getText().toString().trim() : "";
        String password = binding.etPassword.getText() != null ? binding.etPassword.getText().toString().trim() : "";
        String confirmPassword = binding.etConfirmPassword.getText() != null ? binding.etConfirmPassword.getText().toString().trim() : "";

        boolean isValid = true;

        if (!InputValidator.isNotEmpty(fullName)) {
            binding.tilName.setError(getString(R.string.error_field_required));
            isValid = false;
        }

        if (!InputValidator.isNotEmpty(email)) {
            binding.tilEmail.setError(getString(R.string.error_field_required));
            isValid = false;
        } else if (!InputValidator.isValidEmail(email)) {
            binding.tilEmail.setError(getString(R.string.error_invalid_email));
            isValid = false;
        }

        if (!InputValidator.isNotEmpty(phone)) {
            binding.tilPhone.setError(getString(R.string.error_field_required));
            isValid = false;
        } else if (!InputValidator.isValidPhone(phone)) {
            binding.tilPhone.setError(getString(R.string.error_invalid_phone));
            isValid = false;
        }

        if (!InputValidator.isNotEmpty(password)) {
            binding.tilPassword.setError(getString(R.string.error_field_required));
            isValid = false;
        } else if (!InputValidator.isValidPassword(password)) {
            binding.tilPassword.setError(getString(R.string.error_password_too_short));
            isValid = false;
        }

        if (!InputValidator.isNotEmpty(confirmPassword)) {
            binding.tilConfirmPassword.setError(getString(R.string.error_field_required));
            isValid = false;
        } else if (!InputValidator.doPasswordsMatch(password, confirmPassword)) {
            binding.tilConfirmPassword.setError(getString(R.string.error_passwords_do_not_match));
            isValid = false;
        }

        if (!InputValidator.isValidRole(selectedRole)) {
            showSnackbar(getString(R.string.error_role_required));
            isValid = false;
        }

        if (!isValid) {
            return;
        }

        showLoading(getString(R.string.loading));

        authManager.register(fullName, email, phone, password, selectedRole, new FirebaseAuthManager.AuthCallback<User>() {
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

    private int dpToPx(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }
}

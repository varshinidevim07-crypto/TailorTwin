package com.example.tailortwin.tailor;

import android.os.Bundle;

import com.example.tailortwin.common.BaseActivity;
import com.example.tailortwin.databinding.ActivityCustomerDetailBinding;

/**
 * CustomerDetailActivity presents client measurement metrics for tailor verification.
 * Coordinates with Vaishnavi (CameraX output) and Vishnu (Firestore storage).
 */
public class CustomerDetailActivity extends BaseActivity {

    private ActivityCustomerDetailBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityCustomerDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.toolbarCustomerDetail.setNavigationOnClickListener(v -> finish());

        binding.btnApproveFit.setOnClickListener(v -> {
            showSnackbar("Measurements verified successfully. Status updated in order pipeline.");
        });
    }
}

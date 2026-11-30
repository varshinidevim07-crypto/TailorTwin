package com.example.tailortwin.tailor;

import android.os.Bundle;

import com.example.tailortwin.common.BaseActivity;
import com.example.tailortwin.databinding.ActivityOrderListBinding;

/**
 * OrderListActivity provides the Tailor's view of active and historical orders.
 * Serves as the integration point for Vishnu's Firestore database records.
 */
public class OrderListActivity extends BaseActivity {

    private ActivityOrderListBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityOrderListBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.toolbarOrders.setNavigationOnClickListener(v -> finish());
    }
}

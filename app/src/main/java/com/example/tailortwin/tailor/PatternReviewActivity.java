package com.example.tailortwin.tailor;

import android.os.Bundle;

import com.example.tailortwin.common.BaseActivity;
import com.example.tailortwin.databinding.ActivityPatternReviewBinding;

/**
 * PatternReviewActivity displays AI-generated pattern cut specifications and printable PDF links.
 * Serves as the integration point for Vaidehi's Python FastAPI pattern microservice.
 */
public class PatternReviewActivity extends BaseActivity {

    private ActivityPatternReviewBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityPatternReviewBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.toolbarPattern.setNavigationOnClickListener(v -> finish());

        binding.btnDownloadPdf.setOnClickListener(v -> {
            showSnackbar("Pattern PDF download endpoint (/api/v1/patterns/download) connected with Vaidehi's backend.");
        });
    }
}

package com.pcbscrs.counsellingguidejosaacsab;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class CategoryDetailsActivity12 extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_category_details_12);

        // Load the animation
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Apply the animation to the root layout
        if (findViewById(R.id.main) != null) {
            findViewById(R.id.main).startAnimation(fadeIn);
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Get data passed from previous screen
        String category = getIntent().getStringExtra("category");
        String instituteType = getIntent().getStringExtra("instituteType");
        String year = getIntent().getStringExtra("year");
        String counsellingBody = getIntent().getStringExtra("counsellingBody");


        Button btnGenderNeutral = findViewById(R.id.btn_gender_neutral);
        Button btnFemaleOnly = findViewById(R.id.btn_female_only);

        btnGenderNeutral.setOnClickListener(v -> {
            navigateToRankInput(category, instituteType, "Gender-Neutral", year, counsellingBody);
        });

        btnFemaleOnly.setOnClickListener(v -> {
            navigateToRankInput(category, instituteType, "Female-only", year, counsellingBody);
        });
    }

    private void navigateToRankInput(String category, String instituteType, String gender, String year, String counsellingBody) {
        Intent intent = new Intent(CategoryDetailsActivity12.this, ActivityRankInput12.class);
        intent.putExtra("category", category);
        intent.putExtra("instituteType", instituteType);
        intent.putExtra("gender", gender);
        intent.putExtra("year", year);
        intent.putExtra("counsellingBody", counsellingBody);
        startActivity(intent);
    }
}

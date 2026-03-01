package com.pcbscrs.counsellingguidejosaacsab;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.appcompat.widget.Toolbar;
import androidx.core.splashscreen.SplashScreen;

import com.google.android.material.card.MaterialCardView;
import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Activity2024Counselling;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Activity2025Counselling;
import com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage.ActivityInstitutesRankingList;
import com.pcbscrs.counsellingguidejosaacsab.ActivityPackagesOfInstitutepackage.ActivityPackagesOfInstitutes;
import com.pcbscrs.counsellingguidejosaacsab.ActivityPreferenceOrderpackage.ActivityPreferenceOrder;
import com.pcbscrs.counsellingguidejosaacsab.ActivitySeatsAvailablepackage.ActivitySeatsAvailable;

public class MainActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Handle the splash screen transition.
        SplashScreen.installSplashScreen(this);

        // Add a 1-second delay
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        setContentView(R.layout.activity_main);

        // Load the animation
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Apply the animation to the root layout
        findViewById(R.id.main).startAnimation(fadeIn);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayShowTitleEnabled(false);
        }

        // 🔹 Find all six cards
        MaterialCardView card2025Counselling = findViewById(R.id.card_2025_counselling);
        MaterialCardView card2024Counselling = findViewById(R.id.card_2024_counselling);
        MaterialCardView cardInstituteRanking = findViewById(R.id.card_institute_ranking);
        MaterialCardView cardPreferenceOrder = findViewById(R.id.card_preference_order);
        MaterialCardView cardSeatsAvailable = findViewById(R.id.card_seats_available);
        MaterialCardView cardPackagesInstitutes = findViewById(R.id.card_packages_institutes);

        // 🔹 Set click listeners to open sub‑pages
        card2025Counselling.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Activity2025Counselling.class);
            intent.putExtra("year", "2025");
            startActivity(intent);
        });

        card2024Counselling.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Activity2024Counselling.class);
            intent.putExtra("year", "2024");
            startActivity(intent);
        });

        cardInstituteRanking.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ActivityInstitutesRankingList.class);
            startActivity(intent);
        });

        cardPreferenceOrder.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ActivityPreferenceOrder.class);
            startActivity(intent);
        });

        cardSeatsAvailable.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ActivitySeatsAvailable.class);
            startActivity(intent);
        });

        cardPackagesInstitutes.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, ActivityPackagesOfInstitutes.class);
            startActivity(intent);
        });
    }
}

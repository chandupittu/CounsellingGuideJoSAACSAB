package com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round1.Activity11Round1;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round2.Activity11Round2;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round3.Activity11Round3;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round4.Activity11Round4;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round5.Activity11Round5;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round6.Activity11Round6;
import com.pcbscrs.counsellingguidejosaacsab.BaseActivity;
import com.pcbscrs.counsellingguidejosaacsab.R;

public class Activity1Josaa extends BaseActivity {

    private String year;
    private String counsellingBody;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_1_josaa);

        // Load the animation
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Apply the animation to the root layout
        if (findViewById(R.id.main) != null) {
            findViewById(R.id.main).startAnimation(fadeIn);
        }

        year = getIntent().getStringExtra("year");
        counsellingBody = getIntent().getStringExtra("counsellingBody");

        if (findViewById(R.id.main) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        // Set click listeners for Round buttons
        setRoundClickListener(R.id.ARound1, Activity11Round1.class);
        setRoundClickListener(R.id.ARound2, Activity11Round2.class);
        setRoundClickListener(R.id.ARound3, Activity11Round3.class);
        setRoundClickListener(R.id.ARound4, Activity11Round4.class);
        setRoundClickListener(R.id.ARound5, Activity11Round5.class);
        setRoundClickListener(R.id.ARound6, Activity11Round6.class);
    }

    private void setRoundClickListener(int buttonId, final Class<?> activityClass) {
        findViewById(buttonId).setOnClickListener(v -> {
            Intent intent = new Intent(this, activityClass);
            intent.putExtra("year", year);
            intent.putExtra("counsellingBody", counsellingBody);
            startActivity(intent);
        });
    }
}
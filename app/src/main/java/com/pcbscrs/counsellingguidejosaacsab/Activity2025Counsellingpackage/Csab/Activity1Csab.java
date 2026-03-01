package com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Csab;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Csab.Round1.Activity12Round1;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Csab.Round2.Activity12Round2;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Csab.Round3.Activity12Round3;
import com.pcbscrs.counsellingguidejosaacsab.BaseActivity;
import com.pcbscrs.counsellingguidejosaacsab.R;

public class Activity1Csab extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_1_csab);

        // Load the animation
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Apply the animation to the root layout
        if (findViewById(R.id.main) != null) {
            findViewById(R.id.main).startAnimation(fadeIn);
        }

        if (findViewById(R.id.main) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        // Set click listeners for Round buttons
        findViewById(R.id.ARound1).setOnClickListener(v -> {
            startActivity(new Intent(this, Activity12Round1.class));
        });
        findViewById(R.id.ARound2).setOnClickListener(v -> {
            startActivity(new Intent(this, Activity12Round2.class));
        });
        findViewById(R.id.ARound3).setOnClickListener(v -> {
            startActivity(new Intent(this, Activity12Round3.class));
        });
    }
}
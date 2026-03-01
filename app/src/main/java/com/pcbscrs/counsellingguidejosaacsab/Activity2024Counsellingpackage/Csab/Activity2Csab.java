package com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Csab;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Csab.Round1.Activity22Round1;
import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Csab.Round2.Activity22Round2;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Activity2025Counselling;
import com.pcbscrs.counsellingguidejosaacsab.BaseActivity;
import com.pcbscrs.counsellingguidejosaacsab.R;

public class Activity2Csab extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_2_csab);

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

        String year = getIntent().getStringExtra(Activity2025Counselling.YEAR);

        // Corrected the button IDs to match the layout file
        Button btnRound1 = findViewById(R.id.btn1);
        btnRound1.setOnClickListener(v -> {
            Intent intent = new Intent(Activity2Csab.this, Activity22Round1.class);
            intent.putExtra(Activity2025Counselling.YEAR, year);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        Button btnRound2 = findViewById(R.id.btn2);
        btnRound2.setOnClickListener(v -> {
            Intent intent = new Intent(Activity2Csab.this, Activity22Round2.class);
            intent.putExtra(Activity2025Counselling.YEAR, year);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });
    }
}
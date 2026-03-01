package com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Csab.Activity1Csab;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Activity1Josaa;
import com.pcbscrs.counsellingguidejosaacsab.BaseActivity;
import com.pcbscrs.counsellingguidejosaacsab.R;

public class Activity2025Counselling extends BaseActivity {

    public static final String YEAR = "YEAR";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_2025_counselling);

        // Load the animation
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Apply the animation to the root layout
        findViewById(R.id.main).startAnimation(fadeIn);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        String year = getIntent().getStringExtra("year");

        Button btn1 = findViewById(R.id.btn1);
        Button btn2 = findViewById(R.id.btn2);

        btn1.setOnClickListener(v -> {
            Intent intent = new Intent(Activity2025Counselling.this, Activity1Josaa.class);
            intent.putExtra("year", year);
            intent.putExtra("counsellingBody", "Josaa");
            startActivity(intent);
        });

        btn2.setOnClickListener(v -> {
            Intent intent = new Intent(Activity2025Counselling.this, Activity1Csab.class);
            intent.putExtra("year", year);
            intent.putExtra("counsellingBody", "Csab");
            startActivity(intent);
        });
    }
}
package com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round5.IIIT;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.pcbscrs.counsellingguidejosaacsab.CategoryDetailsActivity12;
import com.pcbscrs.counsellingguidejosaacsab.R;

public class Activity115IIIT extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_1_1_5_iiit);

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

        // Set click listeners for category buttons
        setCategoryClickListener(R.id.btn_open, "General/Open");
        setCategoryClickListener(R.id.btn_ews, "EWS");
        setCategoryClickListener(R.id.btn_obc, "OBC-NCL");
        setCategoryClickListener(R.id.btn_sc, "SC");
        setCategoryClickListener(R.id.btn_st, "ST");
    }

    private void setCategoryClickListener(int buttonId, final String category) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(v -> {
            Intent intent = new Intent(this, CategoryDetailsActivity12.class);
            intent.putExtra("category", category);
            intent.putExtra("instituteType", "IIIT - Round 5");
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }
}
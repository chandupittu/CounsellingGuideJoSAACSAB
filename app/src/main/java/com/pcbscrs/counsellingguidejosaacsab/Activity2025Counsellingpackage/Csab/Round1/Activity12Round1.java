package com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Csab.Round1;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Csab.Round1.GFTI.Activity121GFTI;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Csab.Round1.IIIT.Activity121IIIT;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Csab.Round1.NIT.Activity121NIT;
import com.pcbscrs.counsellingguidejosaacsab.BaseActivity;
import com.pcbscrs.counsellingguidejosaacsab.R;

public class Activity12Round1 extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_1_2_round1);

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

        Button btnNIT = findViewById(R.id.btn_nit);
        btnNIT.setOnClickListener(v -> {
            Intent intent = new Intent(Activity12Round1.this, Activity121NIT.class);
            startActivity(intent);
        });

        Button btnIIIT = findViewById(R.id.btn_iiit);
        btnIIIT.setOnClickListener(v -> {
            Intent intent = new Intent(Activity12Round1.this, Activity121IIIT.class);
            startActivity(intent);
        });

        Button btnGFTI = findViewById(R.id.btn_gfti);
        btnGFTI.setOnClickListener(v -> {
            Intent intent = new Intent(Activity12Round1.this, Activity121GFTI.class);
            startActivity(intent);
        });
    }
}
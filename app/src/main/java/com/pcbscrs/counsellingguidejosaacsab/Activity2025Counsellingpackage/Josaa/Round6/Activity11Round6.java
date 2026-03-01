package com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round6;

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

import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round6.GFTI.Activity116GFTI;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round6.IIIT.Activity116IIIT;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round6.IIT.Activity116IIT;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round6.NIT.Activity116NIT;
import com.pcbscrs.counsellingguidejosaacsab.R;

public class Activity11Round6 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_1_1_round6);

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

        Button btnIIT = findViewById(R.id.btn_iit);
        btnIIT.setOnClickListener(v -> {
            Intent intent = new Intent(Activity11Round6.this, Activity116IIT.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        Button btnNIT = findViewById(R.id.btn_nit);
        btnNIT.setOnClickListener(v -> {
            Intent intent = new Intent(Activity11Round6.this, Activity116NIT.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        Button btnIIIT = findViewById(R.id.btn_iiit);
        btnIIIT.setOnClickListener(v -> {
            Intent intent = new Intent(Activity11Round6.this, Activity116IIIT.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        Button btnGFTI = findViewById(R.id.btn_gfti);
        btnGFTI.setOnClickListener(v -> {
            Intent intent = new Intent(Activity11Round6.this, Activity116GFTI.class);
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

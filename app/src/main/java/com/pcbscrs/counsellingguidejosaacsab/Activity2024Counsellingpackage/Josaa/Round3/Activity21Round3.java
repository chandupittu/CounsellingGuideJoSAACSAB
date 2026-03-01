package com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round3;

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

import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round3.GFTI.Activity213GFTI;
import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round3.IIIT.Activity213IIIT;
import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round3.IIT.Activity213IIT;
import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round3.NIT.Activity213NIT;
import com.pcbscrs.counsellingguidejosaacsab.R;

public class Activity21Round3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_2_1_round3);

        // Load the animation
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        Button btnIIT = findViewById(R.id.btn_iit);
        Button btnNIT = findViewById(R.id.btn_nit);
        Button btnIIIT = findViewById(R.id.btn_iiit);
        Button btnGFTI = findViewById(R.id.btn_gfti);

        // Apply the animation to each button
        btnIIT.startAnimation(fadeIn);
        btnNIT.startAnimation(fadeIn);
        btnIIIT.startAnimation(fadeIn);
        btnGFTI.startAnimation(fadeIn);

        if (findViewById(R.id.main) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        btnIIT.setOnClickListener(v -> {
            Intent intent = new Intent(Activity21Round3.this, Activity213IIT.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        btnNIT.setOnClickListener(v -> {
            Intent intent = new Intent(Activity21Round3.this, Activity213NIT.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        btnIIIT.setOnClickListener(v -> {
            Intent intent = new Intent(Activity21Round3.this, Activity213IIIT.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        btnGFTI.setOnClickListener(v -> {
            Intent intent = new Intent(Activity21Round3.this, Activity213GFTI.class);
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
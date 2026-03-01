package com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round1;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round1.GFTI.Activity111GFTI;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round1.IIIT.Activity111IIIT;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round1.IIT.Activity111IIT;
import com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Josaa.Round1.NIT.Activity111NIT;
import com.pcbscrs.counsellingguidejosaacsab.BaseActivity;
import com.pcbscrs.counsellingguidejosaacsab.R;

public class Activity11Round1 extends BaseActivity {

    private String year;
    private String counsellingBody;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_1_1_round1);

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

        setInstituteClickListener(R.id.btn_iit, Activity111IIT.class);
        setInstituteClickListener(R.id.btn_nit, Activity111NIT.class);
        setInstituteClickListener(R.id.btn_iiit, Activity111IIIT.class);
        setInstituteClickListener(R.id.btn_gfti, Activity111GFTI.class);
    }

    private void setInstituteClickListener(int buttonId, final Class<?> activityClass) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(v -> {
            Intent intent = new Intent(Activity11Round1.this, activityClass);
            intent.putExtra("year", year);
            intent.putExtra("counsellingBody", counsellingBody);
            startActivity(intent);
        });
    }
}
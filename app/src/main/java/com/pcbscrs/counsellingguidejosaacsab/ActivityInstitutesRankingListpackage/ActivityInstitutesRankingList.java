package com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage.GFTI.Activity3GFTI;
import com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage.IIIT.Activity3IIIT;
import com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage.IIT.Activity3IIT;
import com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage.NIT.Activity3NIT;
import com.pcbscrs.counsellingguidejosaacsab.BaseActivity;
import com.pcbscrs.counsellingguidejosaacsab.R;

public class ActivityInstitutesRankingList extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_institutes_ranking_list);

        // Load the animation
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Apply the animation to the root layout
        findViewById(R.id.main).startAnimation(fadeIn);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Button iit = findViewById(R.id.btn_iit);
        Button nit = findViewById(R.id.btn_nit);
        Button iiit = findViewById(R.id.btn_iiit);
        Button gfti = findViewById(R.id.btn_gfti);

        iit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityInstitutesRankingList.this, Activity3IIT.class);
                startActivity(intent);
            }
        });

        nit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityInstitutesRankingList.this, Activity3NIT.class);
                startActivity(intent);
            }
        });

        iiit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityInstitutesRankingList.this, Activity3IIIT.class);
                startActivity(intent);
            }
        });

        gfti.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ActivityInstitutesRankingList.this, Activity3GFTI.class);
                startActivity(intent);
            }
        });
    }
}
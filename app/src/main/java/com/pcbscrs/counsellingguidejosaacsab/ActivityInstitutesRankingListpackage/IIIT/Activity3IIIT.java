package com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage.IIIT;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;

import com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage.IIIT.Govt.Activity31Govt;
import com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage.IIIT.PPP.Activity32PPP;
import com.pcbscrs.counsellingguidejosaacsab.BaseActivity;
import com.pcbscrs.counsellingguidejosaacsab.R;

public class Activity3IIIT extends BaseActivity {

    Button btn_govt, btn_ppp;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_3_iiit);

        // Load the animation
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Apply the animation to the root layout
        findViewById(R.id.main).startAnimation(fadeIn);

        btn_govt = findViewById(R.id.btn_govt);
        btn_ppp = findViewById(R.id.btn_ppp);

        btn_govt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Activity3IIIT.this, Activity31Govt.class);
                startActivity(intent);
            }
        });

        btn_ppp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Activity3IIIT.this, Activity32PPP.class);
                startActivity(intent);
            }
        });
    }
}
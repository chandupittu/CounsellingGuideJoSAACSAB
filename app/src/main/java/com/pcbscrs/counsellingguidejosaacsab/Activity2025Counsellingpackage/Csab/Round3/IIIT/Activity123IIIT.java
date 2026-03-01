package com.pcbscrs.counsellingguidejosaacsab.Activity2025Counsellingpackage.Csab.Round3.IIIT;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.pcbscrs.counsellingguidejosaacsab.CategoryDetailsActivity12;
import com.pcbscrs.counsellingguidejosaacsab.R;

public class Activity123IIIT extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_1_2_3_iiit);

        // This is the bug fix. "CSAB" is changed to "Csab" to match the folder name case.
        final String instituteTypeInfo = "IIIT - Csab Round 3";

        setCategoryClickListener(R.id.btn_open, "General_Open", instituteTypeInfo);
        setCategoryClickListener(R.id.btn_ews, "EWS", instituteTypeInfo);
        setCategoryClickListener(R.id.btn_obc, "OBC-NCL", instituteTypeInfo);
        setCategoryClickListener(R.id.btn_sc, "SC", instituteTypeInfo);
        setCategoryClickListener(R.id.btn_st, "ST", instituteTypeInfo);
    }

    private void setCategoryClickListener(int buttonId, final String category, final String instituteTypeInfo) {
        Button button = findViewById(buttonId);
        button.setOnClickListener(v -> {
            Intent intent = new Intent(this, CategoryDetailsActivity12.class);
            intent.putExtra("category", category);
            intent.putExtra("instituteType", instituteTypeInfo);
            intent.putExtra("year", "2025");
            intent.putExtra("counsellingBody", "Csab");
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
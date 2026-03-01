package com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round1;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round1.GFTI.Activity211GFTI;
import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round1.IIIT.Activity211IIIT;
import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round1.IIT.Activity211IIT;
import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round1.NIT.Activity211NIT;
import com.pcbscrs.counsellingguidejosaacsab.R;

public class Activity21Round1 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_2_1_round1);

        if (findViewById(R.id.main) != null) {
            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
                Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
                return insets;
            });
        }

        Button btnIIT = findViewById(R.id.btn_iit);
        btnIIT.setOnClickListener(v -> {
            Intent intent = new Intent(Activity21Round1.this, Activity211IIT.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        Button btnNIT = findViewById(R.id.btn_nit);
        btnNIT.setOnClickListener(v -> {
            Intent intent = new Intent(Activity21Round1.this, Activity211NIT.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        Button btnIIIT = findViewById(R.id.btn_iiit);
        btnIIIT.setOnClickListener(v -> {
            Intent intent = new Intent(Activity21Round1.this, Activity211IIIT.class);
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        Button btnGFTI = findViewById(R.id.btn_gfti);
        btnGFTI.setOnClickListener(v -> {
            Intent intent = new Intent(Activity21Round1.this, Activity211GFTI.class);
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
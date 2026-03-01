package com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round1.Activity21Round1;
import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round2.Activity21Round2;
import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round3.Activity21Round3;
import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round4.Activity21Round4;
import com.pcbscrs.counsellingguidejosaacsab.Activity2024Counsellingpackage.Josaa.Round5.Activity21Round5;
import com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage.IIT.Activity3IIT;
import com.pcbscrs.counsellingguidejosaacsab.R;

public class Activity2Josaa extends AppCompatActivity {

    Button btn1, btn2, btn3, btn4, btn5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_2_josaa);

        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);
        btn3 = findViewById(R.id.btn3);
        btn4 = findViewById(R.id.btn4);
        btn5 = findViewById(R.id.btn5);

        btn1.setOnClickListener(v -> {
            Intent intent = new Intent(Activity2Josaa.this, Activity21Round1.class);
            intent.putExtra("round", "1");
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        btn2.setOnClickListener(v -> {
            Intent intent = new Intent(Activity2Josaa.this, Activity21Round2.class);
            intent.putExtra("round", "2");
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        btn3.setOnClickListener(v -> {
            Intent intent = new Intent(Activity2Josaa.this, Activity21Round3.class);
            intent.putExtra("round", "3");
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        btn4.setOnClickListener(v -> {
            Intent intent = new Intent(Activity2Josaa.this, Activity21Round4.class);
            intent.putExtra("round", "4");
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });

        btn5.setOnClickListener(v -> {
            Intent intent = new Intent(Activity2Josaa.this, Activity21Round5.class);
            intent.putExtra("round", "5");
            startActivity(intent);
            overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
        });
    }
}

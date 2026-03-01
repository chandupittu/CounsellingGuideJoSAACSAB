package com.pcbscrs.counsellingguidejosaacsab.ActivityPackagesOfInstitutepackage.IIIT;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.pcbscrs.counsellingguidejosaacsab.ActivityPackagesOfInstitutepackage.InstituteData;
import com.pcbscrs.counsellingguidejosaacsab.ActivityPackagesOfInstitutepackage.InstituteDetailsActivity;
import com.pcbscrs.counsellingguidejosaacsab.R;

import java.util.List;

public class Activity6IIIT extends AppCompatActivity {

    private LinearLayout instituteContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_6_iiit);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        instituteContainer = findViewById(R.id.institute_container);

        List<String> iiitList = InstituteData.getIiitList();

        LayoutInflater inflater = LayoutInflater.from(this);
        for (String instituteName : iiitList) {
            View instituteView = inflater.inflate(R.layout.item_institute, instituteContainer, false);

            TextView instituteNameTextView = instituteView.findViewById(R.id.institute_name);
            instituteNameTextView.setText(instituteName);

            instituteView.setOnClickListener(v -> {
                Intent intent = new Intent(Activity6IIIT.this, InstituteDetailsActivity.class);
                intent.putExtra("instituteName", instituteName);
                startActivity(intent);
                overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            });

            instituteContainer.addView(instituteView);
        }
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }
}

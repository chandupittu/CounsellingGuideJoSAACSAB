package com.pcbscrs.counsellingguidejosaacsab.ActivityPackagesOfInstitutepackage;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.pcbscrs.counsellingguidejosaacsab.R;

public class ActivityPackagesOfInstitutes extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_packages_of_institutes);

        Button btnIit = findViewById(R.id.btn_iit);
        Button btnNit = findViewById(R.id.btn_nit);
        Button btnIiit = findViewById(R.id.btn_iiit);
        Button btnGfti = findViewById(R.id.btn_gfti);

        View.OnClickListener listener = v -> {
            String instituteType = "";
            int id = v.getId();
            if (id == R.id.btn_iit) {
                instituteType = "IIT";
            } else if (id == R.id.btn_nit) {
                instituteType = "NIT";
            } else if (id == R.id.btn_iiit) {
                instituteType = "IIIT";
            } else if (id == R.id.btn_gfti) {
                instituteType = "GFTI";
            }
            openInstituteList(instituteType);
        };

        btnIit.setOnClickListener(listener);
        btnNit.setOnClickListener(listener);
        btnIiit.setOnClickListener(listener);
        btnGfti.setOnClickListener(listener);
    }

    private void openInstituteList(String instituteType) {
        if (instituteType.isEmpty()) return;
        Intent intent = new Intent(ActivityPackagesOfInstitutes.this, InstituteSelectionActivity.class);
        intent.putExtra("INSTITUTE_TYPE", instituteType);
        startActivity(intent);
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }
}

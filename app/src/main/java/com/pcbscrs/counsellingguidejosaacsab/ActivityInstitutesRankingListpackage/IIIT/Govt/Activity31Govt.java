package com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage.IIIT.Govt;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.pcbscrs.counsellingguidejosaacsab.BaseActivity;
import com.pcbscrs.counsellingguidejosaacsab.R;
import com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage.Institute;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.List;

public class Activity31Govt extends BaseActivity {

    private LinearLayout instituteContainer;
    private List<Institute> instituteList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_3_1_govt);

        // Load the animation
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Apply the animation to the root layout
        findViewById(R.id.main).startAnimation(fadeIn);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        instituteContainer = findViewById(R.id.institute_container);

        try {
            String jsonFileContent = loadJSONFromAsset();
            if (jsonFileContent != null) {
                Gson gson = new Gson();
                Type listType = new TypeToken<List<Institute>>() {}.getType();
                instituteList = gson.fromJson(jsonFileContent, listType);

                if (instituteList != null && !instituteList.isEmpty()) {
                    displayInstitutes();
                } else {
                    Log.e("Activity31Govt", "Institute list is null or empty after parsing JSON.");
                    displayError("No institute data available.");
                }
            } else {
                Log.e("Activity31Govt", "Failed to load JSON from asset.");
                displayError("Could not load institute data.");
            }
        } catch (JsonSyntaxException e) {
            Log.e("Activity31Govt", "Error parsing JSON", e);
            displayError("Error reading institute data.");
        }
    }

    private void displayInstitutes() {
        LayoutInflater inflater = LayoutInflater.from(this);
        for (Institute institute : instituteList) {
            View instituteView = inflater.inflate(R.layout.item_institute_ranking, instituteContainer, false);

            TextView instituteName = instituteView.findViewById(R.id.institute_name);
            TextView instituteDetails = instituteView.findViewById(R.id.institute_details);

            instituteName.setText(institute.getInstitute());
            instituteDetails.setText(String.format("Rank: %d, City: %s, State: %s", institute.getRank(), institute.getCity(), institute.getState()));

            instituteContainer.addView(instituteView);
        }
    }

    private String loadJSONFromAsset() {
        String json = null;
        try {
            InputStream is = getAssets().open("InstituteRankingList/IIIT/Govt/data.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, "UTF-8");
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
        return json;
    }

    private void displayError(String message) {
        TextView errorTextView = new TextView(this);
        errorTextView.setText(message);
        errorTextView.setTextSize(16);
        instituteContainer.addView(errorTextView);
    }
}
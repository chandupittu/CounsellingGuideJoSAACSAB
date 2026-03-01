package com.pcbscrs.counsellingguidejosaacsab.ActivityPackagesOfInstitutepackage;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage.Institute;
import com.pcbscrs.counsellingguidejosaacsab.R;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class InstituteSelectionActivity extends AppCompatActivity {

    private static final String TAG = "InstituteSelection";
    private RecyclerView recyclerView;
    private InstituteAdapter adapter;
    private List<Institute> instituteList = new ArrayList<>();
    private TextView titleTextView;
    private String currentInstituteType;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_institute_selection);

        titleTextView = findViewById(R.id.institute_type_title);
        recyclerView = findViewById(R.id.institute_recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        currentInstituteType = getIntent().getStringExtra("INSTITUTE_TYPE");
        if (currentInstituteType != null) {
            titleTextView.setText(currentInstituteType + "s");
            loadInstitutes(currentInstituteType);
        }

        adapter = new InstituteAdapter(instituteList);
        recyclerView.setAdapter(adapter);

        adapter.setOnItemClickListener(position -> {
            if (instituteList != null && position < instituteList.size()) {
                Institute selectedInstitute = instituteList.get(position);

                // Prioritize explicit json_file mapping if available in data.json
                String jsonFileName = selectedInstitute.getJsonFile();
                if (jsonFileName == null || jsonFileName.isEmpty()) {
                    jsonFileName = generateJsonFileName(selectedInstitute.getInstitute());
                }

                Intent intent = new Intent(InstituteSelectionActivity.this, InstitutePlacementActivity.class);
                intent.putExtra("JSON_FILE_NAME", jsonFileName);
                intent.putExtra("INSTITUTE_NAME", selectedInstitute.getInstitute());
                intent.putExtra("INSTITUTE_TYPE", currentInstituteType);
                startActivity(intent);
                overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
            }
        });
    }

    private String generateJsonFileName(String instituteName) {
        return instituteName.toLowerCase()
                .replaceAll("\\s+", "_") // Replace spaces with underscores
                .replaceAll("[,().]", "") // Remove commas, parentheses, and periods
                + ".json";
    }

    private void loadInstitutes(String instituteType) {
        instituteList.clear();
        if (instituteType.equalsIgnoreCase("IIIT")) {
            loadJsonFromPath("InstituteRankingList/IIIT/Govt/data.json");
            loadJsonFromPath("InstituteRankingList/IIIT/PPP/data.json");
        } else {
            loadJsonFromPath("InstituteRankingList/" + instituteType.toUpperCase() + "/data.json");
        }
    }

    private void loadJsonFromPath(String path) {
        Log.d(TAG, "Attempting to load JSON file: " + path);
        String json = null;
        try {
            InputStream is = getAssets().open(path);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, "UTF-8");
            Log.d(TAG, "Successfully loaded " + path);
        } catch (IOException ex) {
            Log.e(TAG, "Error loading " + path + " from assets", ex);
            return;
        }

        if (json != null) {
            Gson gson = new Gson();
            Type listType = new TypeToken<List<Institute>>() {}.getType();
            List<Institute> loadedList = gson.fromJson(json, listType);
            if (loadedList != null) {
                instituteList.addAll(loadedList);
                Log.d(TAG, "Successfully parsed JSON from " + path + ". Found " + loadedList.size() + " institutes.");
            } else {
                Log.e(TAG, "Parsed institute list from " + path + " is null.");
            }
        }
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }
}

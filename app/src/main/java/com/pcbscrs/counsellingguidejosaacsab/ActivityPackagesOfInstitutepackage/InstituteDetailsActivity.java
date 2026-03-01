package com.pcbscrs.counsellingguidejosaacsab.ActivityPackagesOfInstitutepackage;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.pcbscrs.counsellingguidejosaacsab.R;
import java.io.IOException;
import java.io.InputStream;

public class InstituteDetailsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_institute_details);

        TextView jsonContentTextView = findViewById(R.id.json_content);
        String jsonFileName = getIntent().getStringExtra("JSON_FILE_NAME");

        if (jsonFileName != null) {
            jsonContentTextView.setText(loadJSONFromAsset(jsonFileName));
        }
    }

    private String loadJSONFromAsset(String fileName) {
        String json = null;
        try {
            InputStream is = getAssets().open(fileName);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, "UTF-8");
        } catch (IOException ex) {
            ex.printStackTrace();
            return "Error reading JSON file";
        }
        return json;
    }
}

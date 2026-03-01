package com.pcbscrs.counsellingguidejosaacsab;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;

import com.google.android.material.textfield.TextInputEditText;

public class ActivityRankInput12 extends BaseActivity {

    private TextInputEditText etRank;
    private Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rank_input_12);

        // Load the animation
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Apply the animation to the root layout
        findViewById(R.id.main).startAnimation(fadeIn);

        etRank = findViewById(R.id.etRank);
        btnSubmit = findViewById(R.id.btnSubmit);

        // Get data passed from the previous screen
        String category = getIntent().getStringExtra("category");
        String instituteType = getIntent().getStringExtra("instituteType");
        String gender = getIntent().getStringExtra("gender");
        String year = getIntent().getStringExtra("year");
        String counsellingBody = getIntent().getStringExtra("counsellingBody");

        btnSubmit.setOnClickListener(v -> {
            String rankStr = etRank.getText().toString().trim();
            if (TextUtils.isEmpty(rankStr)) {
                etRank.setError("Please enter a rank.");
                return;
            }

            try {
                int rank = Integer.parseInt(rankStr);

                Intent intent = new Intent(ActivityRankInput12.this, ResultsActivity.class);
                intent.putExtra("rank", rank);
                intent.putExtra("category", category);
                intent.putExtra("instituteType", instituteType);
                intent.putExtra("gender", gender);
                intent.putExtra("year", year);
                intent.putExtra("counsellingBody", counsellingBody);

                startActivity(intent);

            } catch (NumberFormatException e) {
                etRank.setError("Invalid rank entered.");
            }
        });
    }
}

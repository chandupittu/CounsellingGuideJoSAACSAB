package com.pcbscrs.counsellingguidejosaacsab.ActivityPackagesOfInstitutepackage;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.components.XAxis;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.pcbscrs.counsellingguidejosaacsab.R;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class InstitutePlacementActivity extends AppCompatActivity {

    private static final String TAG = "InstitutePlacement";
    private BarChart barChart;
    private TextView titleTextView;
    private TextView mainSalaryDisplay, medianLpaText, averageLpaText, highestLpaText, placedPercentageText, placementSeasonText;
    private TextView ppoText, stipendText, upcomingBatchText, eligibleBranchesTitle;
    private ProgressBar placementProgressBar;
    private LinearLayout contentLayout;
    private CardView recruitersCard, upcomingBatchCard, statsCard, branchCard, trendCard, eligibleBranchesCard;
    private RecyclerView eligibleBranchesRecyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_institute_placement);

        // Initialize views
        titleTextView = findViewById(R.id.placement_title);
        mainSalaryDisplay = findViewById(R.id.main_salary_display);
        medianLpaText = findViewById(R.id.median_lpa_text);
        averageLpaText = findViewById(R.id.average_lpa_text);
        highestLpaText = findViewById(R.id.highest_lpa_text);
        placedPercentageText = findViewById(R.id.placed_percentage_text);
        placementSeasonText = findViewById(R.id.placement_season);
        placementProgressBar = findViewById(R.id.placement_progress_bar);
        contentLayout = findViewById(R.id.content_layout);
        
        ppoText = findViewById(R.id.ppo_text);
        stipendText = findViewById(R.id.stipend_text);
        upcomingBatchText = findViewById(R.id.upcoming_batch_text);
        eligibleBranchesTitle = findViewById(R.id.eligible_branches_title);
        
        recruitersCard = findViewById(R.id.recruiters_card);
        upcomingBatchCard = findViewById(R.id.upcoming_batch_card);
        statsCard = findViewById(R.id.stats_card);
        branchCard = findViewById(R.id.branch_card);
        trendCard = findViewById(R.id.trend_card);
        eligibleBranchesCard = findViewById(R.id.eligible_branches_card);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        eligibleBranchesRecyclerView = findViewById(R.id.eligible_branches_recycler_view);
        eligibleBranchesRecyclerView.setLayoutManager(new GridLayoutManager(this, 2));

        String instituteName = getIntent().getStringExtra("INSTITUTE_NAME");
        String instituteType = getIntent().getStringExtra("INSTITUTE_TYPE");
        String jsonFileName = getIntent().getStringExtra("JSON_FILE_NAME");

        if (instituteName != null) {
            titleTextView.setText(instituteName);
        }

        if (jsonFileName != null && instituteType != null) {
            InstitutePackageData data = loadDataFromAsset(instituteType, jsonFileName);
            if (data != null) {
                updateUI(data);
                if (data.getBranchList() != null && !data.getBranchList().isEmpty()) {
                    branchCard.setVisibility(View.VISIBLE);
                    BranchAdapter branchAdapter = new BranchAdapter(data.getBranchList());
                    recyclerView.setAdapter(branchAdapter);
                } else {
                    branchCard.setVisibility(View.GONE);
                }
                
                if (data.getEligibleBranches() != null && !data.getEligibleBranches().isEmpty()) {
                    eligibleBranchesCard.setVisibility(View.VISIBLE);
                    if (data.getEligibleBranchesYear() != null) {
                        eligibleBranchesTitle.setText("Eligible Branches for " + data.getEligibleBranchesYear());
                    }
                    EligibleBranchAdapter eligibleAdapter = new EligibleBranchAdapter(data.getEligibleBranches());
                    eligibleBranchesRecyclerView.setAdapter(eligibleAdapter);
                } else {
                    eligibleBranchesCard.setVisibility(View.GONE);
                }
                
                if (data.getMedianSalaries() != null && !data.getMedianSalaries().isEmpty()) {
                    trendCard.setVisibility(View.VISIBLE);
                    setupBarChart(data.getMedianSalaries());
                } else {
                    trendCard.setVisibility(View.GONE);
                }
                
                contentLayout.setVisibility(View.VISIBLE);
            }
        }
    }

    private void updateUI(InstitutePackageData data) {
        if (data.isUpcomingBatch()) {
            statsCard.setVisibility(View.GONE);
            branchCard.setVisibility(View.GONE);
            trendCard.setVisibility(View.GONE);
            recruitersCard.setVisibility(View.GONE);
            eligibleBranchesCard.setVisibility(View.GONE);
            upcomingBatchCard.setVisibility(View.VISIBLE);
            if (data.getUpcomingBatchMessage() != null) {
                upcomingBatchText.setText(data.getUpcomingBatchMessage());
            }
            return;
        } else {
            statsCard.setVisibility(View.VISIBLE);
            upcomingBatchCard.setVisibility(View.GONE);
        }

        if (data.getMainMedianSalary() != null) {
            mainSalaryDisplay.setText(data.getMainMedianSalary());
            medianLpaText.setText(data.getMainMedianSalary() + "\nMedian LPA");
        }
        if (data.getMainAverageSalary() != null) {
            averageLpaText.setText(data.getMainAverageSalary() + "\nAverage LPA");
        }
        if (data.getMainHighestSalary() != null) {
            highestLpaText.setText(data.getMainHighestSalary() + "\nHighest LPA");
        }
        if (data.getPlacementSeason() != null) {
            placementSeasonText.setText(data.getPlacementSeason());
        }
        
        placedPercentageText.setText(data.getPlacedPercentage() + "% Placed");
        placementProgressBar.setProgress(data.getPlacedPercentage());

        if (data.getPpoCount() != null || data.getTopStipend() != null) {
            recruitersCard.setVisibility(View.VISIBLE);
            if (data.getPpoCount() != null) {
                ppoText.setText(data.getPpoCount() + " Pre-Placement Offers (PPOs) secured.");
                ppoText.setVisibility(View.VISIBLE);
            } else {
                ppoText.setVisibility(View.GONE);
            }
            if (data.getTopStipend() != null) {
                stipendText.setText("Top Internship Stipend: " + data.getTopStipend());
                stipendText.setVisibility(View.VISIBLE);
            } else {
                stipendText.setVisibility(View.GONE);
            }
        } else {
            recruitersCard.setVisibility(View.GONE);
        }
    }

    private void setupBarChart(List<Float> medianSalaries) {
        barChart = findViewById(R.id.barChart);
        ArrayList<BarEntry> entries = new ArrayList<>();
        for (int i = 0; i < medianSalaries.size(); i++) {
            entries.add(new BarEntry(i, medianSalaries.get(i)));
        }

        BarDataSet dataSet = new BarDataSet(entries, "Median Salary (LPA)");
        dataSet.setColor(Color.parseColor("#4CAF50"));

        ArrayList<String> labels = new ArrayList<>();
        for (int i = 0; i < medianSalaries.size(); i++) {
            labels.add("'" + (22 + i));
        }

        XAxis xAxis = barChart.getXAxis();
        xAxis.setValueFormatter(new IndexAxisValueFormatter(labels));
        xAxis.setPosition(XAxis.XAxisPosition.BOTTOM);
        xAxis.setDrawGridLines(false);
        xAxis.setGranularity(1f);
        xAxis.setGranularityEnabled(true);

        BarData barData = new BarData(dataSet);
        barChart.setData(barData);
        barChart.getDescription().setEnabled(false);
        barChart.getAxisRight().setEnabled(false);
        barChart.getAxisLeft().setAxisMinimum(0f);
        barChart.animateY(1000);
        barChart.invalidate();
    }

    private InstitutePackageData loadDataFromAsset(String type, String fileName) {
        String path = "PackagesOfTheInstitute/" + type.toUpperCase() + "/" + fileName;
        Log.d(TAG, "Loading placement data from: " + path);
        String json = null;
        try {
            InputStream is = getAssets().open(path);
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();
            json = new String(buffer, "UTF-8");
        } catch (IOException ex) {
            Log.e(TAG, "Could not load placement data from " + path, ex);
            return null;
        }
        return new Gson().fromJson(json, InstitutePackageData.class);
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
    }

    private static class InstitutePackageData {
        @SerializedName("branch_list")
        private List<Branch> branchList;
        @SerializedName("median_salaries")
        private List<Float> medianSalaries;
        @SerializedName("main_median_salary")
        private String mainMedianSalary;
        @SerializedName("main_average_salary")
        private String mainAverageSalary;
        @SerializedName("main_highest_salary")
        private String mainHighestSalary;
        @SerializedName("placed_percentage")
        private int placedPercentage;
        @SerializedName("placement_season")
        private String placementSeason;
        @SerializedName("ppo_count")
        private String ppoCount;
        @SerializedName("top_stipend")
        private String topStipend;
        @SerializedName("is_upcoming_batch")
        private boolean upcomingBatch;
        @SerializedName("upcoming_batch_message")
        private String upcomingBatchMessage;
        @SerializedName("eligible_branches")
        private List<String> eligibleBranches;
        @SerializedName("eligible_branches_year")
        private String eligibleBranchesYear;

        public List<Branch> getBranchList() { return branchList; }
        public List<Float> getMedianSalaries() { return medianSalaries; }
        public String getMainMedianSalary() { return mainMedianSalary; }
        public String getMainAverageSalary() { return mainAverageSalary; }
        public String getMainHighestSalary() { return mainHighestSalary; }
        public int getPlacedPercentage() { return placedPercentage; }
        public String getPlacementSeason() { return placementSeason; }
        public String getPpoCount() { return ppoCount; }
        public String getTopStipend() { return topStipend; }
        public boolean isUpcomingBatch() { return upcomingBatch; }
        public String getUpcomingBatchMessage() { return upcomingBatchMessage; }
        public List<String> getEligibleBranches() { return eligibleBranches; }
        public String getEligibleBranchesYear() { return eligibleBranchesYear; }
    }
}

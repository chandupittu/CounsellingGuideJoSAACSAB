package com.pcbscrs.counsellingguidejosaacsab;

import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ResultsActivity extends BaseActivity {

    private CounsellingDataAdapter12 adapter;
    private List<CounsellingData12> originalFilteredList; // The list after initial rank/gender filter
    private MaterialButtonToggleGroup sortToggleGroup;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results_12);

        // Load the animation
        Animation fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        // Apply the animation to the root layout
        findViewById(R.id.main).startAnimation(fadeIn);

        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            actionBar.setTitle("Be Proud!");
        }

        RecyclerView recyclerView = findViewById(R.id.results_recycler_view);
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemViewCacheSize(20);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new CounsellingDataAdapter12();
        recyclerView.setAdapter(adapter);

        sortToggleGroup = findViewById(R.id.sort_toggle_group);
        sortToggleGroup.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                applySearchAndSort(getCurrentSearchQuery());
            }
        });

        int userRank = getIntent().getIntExtra("rank", -1);
        String category = getIntent().getStringExtra("category");
        String instituteTypeInfo = getIntent().getStringExtra("instituteType");
        String gender = getIntent().getStringExtra("gender");
        String year = getIntent().getStringExtra("year");
        String counsellingBody = getIntent().getStringExtra("counsellingBody");

        if (userRank == -1 || category == null || instituteTypeInfo == null || gender == null || year == null || counsellingBody == null) {
            Toast.makeText(this, "Error: Missing data from previous screen.", Toast.LENGTH_LONG).show();
            return;
        }

        loadAndFilterData(userRank, year, counsellingBody, instituteTypeInfo, category, gender);
    }

    @Override
    public boolean onCreateOptionsMenu(@NonNull Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.results_menu, menu);
        MenuItem searchItem = menu.findItem(R.id.action_search);
        SearchView searchView = (SearchView) searchItem.getActionView();

        if (searchView != null) {
            searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
                @Override
                public boolean onQueryTextSubmit(String query) {
                    return false;
                }

                @Override
                public boolean onQueryTextChange(String newText) {
                    applySearchAndSort(newText);
                    return true;
                }
            });
        }
        return true;
    }

    private int getRankAsInt(String rankStr) {
        if (rankStr == null || rankStr.trim().isEmpty()) {
            return Integer.MAX_VALUE;
        }
        try {
            // Make it case-insensitive and check for 'P'
            String upperRank = rankStr.toUpperCase();
            if (upperRank.endsWith("P")) {
                return Integer.parseInt(upperRank.substring(0, upperRank.length() - 1));
            }
            return Integer.parseInt(rankStr);
        } catch (NumberFormatException e) {
            // If it's not a number (e.g., "TBD", "Available"), treat it as a very high rank
            return Integer.MAX_VALUE;
        }
    }


    private void applySearchAndSort(String query) {
        if (originalFilteredList == null) return;

        // --- Apply Search Filter ---
        List<CounsellingData12> searchedList;
        if (query == null || query.trim().isEmpty()) {
            searchedList = new ArrayList<>(originalFilteredList);
        } else {
            String lowerCaseQuery = query.toLowerCase();
            searchedList = originalFilteredList.stream()
                    .filter(data -> data.getInstitute().toLowerCase().contains(lowerCaseQuery) ||
                            data.getProgram().toLowerCase().contains(lowerCaseQuery))
                    .collect(Collectors.toList());
        }

        // --- Apply Sort Order ---
        int checkedId = sortToggleGroup.getCheckedButtonId();
        boolean isLowToHigh = checkedId == R.id.btn_sort_low_to_high;

        if (isLowToHigh) {
            // Sort low to high (ascending). Invalid ranks (MAX_VALUE) automatically go to the end.
            searchedList.sort(Comparator.comparingInt(data -> getRankAsInt(data.getClosing_rank())));
        } else {
            // Sort high to low (descending). We need a custom comparator to handle invalid ranks.
            Comparator<CounsellingData12> descendingComparator = (data1, data2) -> {
                int rank1 = getRankAsInt(data1.getClosing_rank());
                int rank2 = getRankAsInt(data2.getClosing_rank());

                // Push invalid ranks (MAX_VALUE) to the bottom of the list.
                if (rank1 == Integer.MAX_VALUE && rank2 == Integer.MAX_VALUE) return 0;
                if (rank1 == Integer.MAX_VALUE) return 1;
                if (rank2 == Integer.MAX_VALUE) return -1;

                // If both ranks are valid, sort in descending order.
                return Integer.compare(rank2, rank1);
            };
            searchedList.sort(descendingComparator);
        }

        adapter.submitList(searchedList);
    }

    private String getCurrentSearchQuery() {
        Toolbar toolbar = findViewById(R.id.toolbar);
        MenuItem searchItem = toolbar.getMenu().findItem(R.id.action_search);
        if (searchItem != null) {
            SearchView searchView = (SearchView) searchItem.getActionView();
            if (searchView != null) {
                return searchView.getQuery().toString();
            }
        }
        return "";
    }

    private void loadAndFilterData(int userRank, String year, String counsellingBody, String instituteTypeInfo, String category, String gender) {
        String jsonFilePath = buildFilePath(year, counsellingBody, instituteTypeInfo, category);

        if (jsonFilePath == null) {
            Toast.makeText(this, "Error: Could not determine file path.", Toast.LENGTH_LONG).show();
            return;
        }

        try {
            InputStream is = getAssets().open(jsonFilePath);
            ByteArrayOutputStream result = new ByteArrayOutputStream();
            byte[] buffer = new byte[1024];
            int length;
            while ((length = is.read(buffer)) != -1) {
                result.write(buffer, 0, length);
            }
            is.close();
            String json = result.toString(StandardCharsets.UTF_8.name());

            Gson gson = new Gson();
            Type listType = new TypeToken<ArrayList<CounsellingData12>>() {}.getType();
            List<CounsellingData12> allData = gson.fromJson(json, listType);

            if (allData == null) {
                allData = new ArrayList<>();
            }

            originalFilteredList = new ArrayList<>();
            for (CounsellingData12 data : allData) {
                boolean genderMatch = data.getGender().equalsIgnoreCase(gender);
                boolean rankMatch = userRank <= getRankAsInt(data.getClosing_rank());

                if (genderMatch && rankMatch) {
                    originalFilteredList.add(data);
                }
            }

            if (originalFilteredList.isEmpty()) {
                Toast.makeText(this, "No matching colleges found.", Toast.LENGTH_SHORT).show();
            } else {
                // Set the toggle group to be checked by default and apply initial sort/display
                sortToggleGroup.check(R.id.btn_sort_low_to_high);
                applySearchAndSort(""); // Apply initial sort to the full list
            }

        } catch (IOException ex) {
            Log.e("ResultsActivity", "Failed to load data file: " + jsonFilePath, ex);
            Toast.makeText(this, "Failed to load data file: " + jsonFilePath, Toast.LENGTH_LONG).show();
        }
    }

    private String buildFilePath(String year, String counsellingBody, String instituteTypeInfo, String category) {
        String[] parts1 = instituteTypeInfo.split(" - ");
        if (parts1.length < 2) return null;

        String institute = parts1[0].trim();
        String[] parts2 = parts1[1].split(" Round ");
        if (parts2.length < 2) return null;

        String round = "Round" + parts2[1].trim();

        return year + "Counselling/" + counsellingBody + "/" + round + "/" + institute + "/" + category + "/data.json";
    }
}

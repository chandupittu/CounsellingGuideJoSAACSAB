package com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage;

import com.google.gson.annotations.SerializedName;

public class Institute {
    @SerializedName("institute")
    private String institute;
    @SerializedName("rank")
    private int rank;
    @SerializedName("city")
    private String city;
    @SerializedName("state")
    private String state;
    @SerializedName("json_file")
    private String jsonFile;

    public String getInstitute() {
        return institute;
    }

    public int getRank() {
        return rank;
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public String getJsonFile() {
        return jsonFile;
    }
}

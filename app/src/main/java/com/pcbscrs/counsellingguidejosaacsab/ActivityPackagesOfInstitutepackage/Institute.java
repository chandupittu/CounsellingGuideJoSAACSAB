package com.pcbscrs.counsellingguidejosaacsab.ActivityPackagesOfInstitutepackage;

import com.google.gson.annotations.SerializedName;

public class Institute {

    @SerializedName("institute_name")
    private String instituteName;

    @SerializedName("json_file")
    private String jsonFile;

    public Institute(String instituteName, String jsonFile) {
        this.instituteName = instituteName;
        this.jsonFile = jsonFile;
    }

    public String getInstituteName() {
        return instituteName;
    }

    public void setInstituteName(String instituteName) {
        this.instituteName = instituteName;
    }

    public String getJsonFile() {
        return jsonFile;
    }

    public void setJsonFile(String jsonFile) {
        this.jsonFile = jsonFile;
    }
}

package com.pcbscrs.counsellingguidejosaacsab.ActivityPackagesOfInstitutepackage;

public class Branch {
    private final String branchName;
    private final String branchAverage;
    private final String placementRate;
    private final String highestPackage;
    private final String lowestPackage;
    private final String medianPackage;
    private boolean isExpanded;

    public Branch(String branchName, String branchAverage, String placementRate, String highestPackage, String lowestPackage, String medianPackage) {
        this.branchName = branchName;
        this.branchAverage = branchAverage;
        this.placementRate = placementRate;
        this.highestPackage = highestPackage;
        this.lowestPackage = lowestPackage;
        this.medianPackage = medianPackage;
        this.isExpanded = false;
    }

    public String getBranchName() {
        return branchName;
    }

    public String getBranchAverage() {
        return branchAverage;
    }

    public String getPlacementRate() {
        return placementRate;
    }

    public String getHighestPackage() {
        return highestPackage;
    }

    public String getLowestPackage() {
        return lowestPackage;
    }

    public String getMedianPackage() {
        return medianPackage;
    }

    public boolean isExpanded() {
        return isExpanded;
    }

    public void setExpanded(boolean expanded) {
        isExpanded = expanded;
    }
}

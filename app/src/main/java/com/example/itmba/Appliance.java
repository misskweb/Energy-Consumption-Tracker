package com.example.itmba;
public class Appliance {

    // Private instance variables
    private String applianceName;
    private double powerRating;
    private double dailyUsageHours;
    private double electricityTariff;
    private String applianceCategory;

    // Default constructor
    public Appliance() {
    }

    // Parameterised constructor
    public Appliance(String applianceName, double powerRating,
                     double dailyUsageHours, double electricityTariff,
                     String applianceCategory) {

        this.applianceName = applianceName;
        this.powerRating = powerRating;
        this.dailyUsageHours = dailyUsageHours;
        this.electricityTariff = electricityTariff;
        this.applianceCategory = applianceCategory;
    }

    // Getter for appliance name
    public String getApplianceName() {
        return applianceName;
    }

    // Setter for appliance name
    public void setApplianceName(String applianceName) {
        this.applianceName = applianceName;
    }

    // Getter for power rating
    public double getPowerRating() {
        return powerRating;
    }

    // Setter for power rating
    public void setPowerRating(double powerRating) {
        this.powerRating = powerRating;
    }

    // Getter for daily usage hours
    public double getDailyUsageHours() {
        return dailyUsageHours;
    }

    // Setter for daily usage hours
    public void setDailyUsageHours(double dailyUsageHours) {
        this.dailyUsageHours = dailyUsageHours;
    }

    // Getter for electricity tariff
    public double getElectricityTariff() {
        return electricityTariff;
    }

    // Setter for electricity tariff
    public void setElectricityTariff(double electricityTariff) {
        this.electricityTariff = electricityTariff;
    }

    // Getter for appliance category
    public String getApplianceCategory() {
        return applianceCategory;
    }

    // Setter for appliance category
    public void setApplianceCategory(String applianceCategory) {
        this.applianceCategory = applianceCategory;
    }
}

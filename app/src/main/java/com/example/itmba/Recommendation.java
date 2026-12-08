package com.example.itmba;

public class Recommendation {

    // Determine energy efficiency category
    public String determineEfficiencyCategory(double monthlyConsumption) {

        if (monthlyConsumption < 150) {
            return "Excellent";
        } else if (monthlyConsumption < 300) {
            return "Good";
        } else if (monthlyConsumption < 500) {
            return "Average";
        } else if (monthlyConsumption < 700) {
            return "High Consumption";
        } else {
            return "Very High Consumption";
        }
    }

    // Provide electricity-saving recommendation
    public String getRecommendation(double monthlyConsumption) {

        if (monthlyConsumption <= 100) {
            return "Your electricity consumption is low. Continue using energy-efficient appliances.";

        } else if (monthlyConsumption <= 200) {
            return "Your electricity usage is efficient. Continue switching off appliances when they are not in use.";

        } else if (monthlyConsumption <= 400) {
            return "Consider reducing appliance usage and switching off unnecessary appliances to lower electricity consumption.";

        } else {
            return "Your electricity consumption is high. Reduce the use of high-power appliances and consider energy-efficient alternatives.";
        }
    }
}
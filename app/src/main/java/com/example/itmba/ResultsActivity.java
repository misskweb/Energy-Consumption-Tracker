package com.example.itmba;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultsActivity extends AppCompatActivity {

    TextView tvApplianceName;
    TextView tvCategory;
    TextView tvDailyConsumption;
    TextView tvMonthlyConsumption;
    TextView tvMonthlyCost;
    TextView tvEfficiencyRating;
    TextView tvRecommendation;

    Button btnCalculateAgain;
    Button btnExit;

    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_results);

        // Connect Java variables to XML components
        tvApplianceName =
                findViewById(R.id.tvApplianceName);

        tvCategory =
                findViewById(R.id.tvCategory);

        tvDailyConsumption =
                findViewById(R.id.tvDailyConsumption);

        tvMonthlyConsumption =
                findViewById(R.id.tvMonthlyConsumption);

        tvMonthlyCost =
                findViewById(R.id.tvMonthlyCost);

        tvEfficiencyRating =
                findViewById(R.id.tvEfficiencyRating);

        tvRecommendation =
                findViewById(R.id.tvRecommendation);

        btnCalculateAgain =
                findViewById(R.id.btnCalculateAgain);

        btnExit =
                findViewById(R.id.btnExit);


        // Create database helper
        databaseHelper =
                new DatabaseHelper(this);


        // =====================================
        // QUESTION 3.3(a)
        // RETRIEVE CALCULATION RESULTS
        // =====================================

        Cursor cursor =
                databaseHelper.getLatestReport();

        if (cursor.moveToFirst()) {

            // Retrieve appliance name
            String applianceName =
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    DatabaseHelper.COLUMN_APPLIANCE_NAME
                            )
                    );

            // Retrieve appliance category
            String category =
                    cursor.getString(
                            cursor.getColumnIndexOrThrow(
                                    DatabaseHelper.COLUMN_CATEGORY
                            )
                    );

            // Retrieve daily consumption
            double dailyConsumption =
                    cursor.getDouble(
                            cursor.getColumnIndexOrThrow(
                                    DatabaseHelper.COLUMN_DAILY_CONSUMPTION
                            )
                    );

            // Retrieve monthly consumption
            double monthlyConsumption =
                    cursor.getDouble(
                            cursor.getColumnIndexOrThrow(
                                    DatabaseHelper.COLUMN_MONTHLY_CONSUMPTION
                            )
                    );

            // Retrieve monthly cost
            double monthlyCost =
                    cursor.getDouble(
                            cursor.getColumnIndexOrThrow(
                                    DatabaseHelper.COLUMN_MONTHLY_COST
                            )
                    );


            // Display appliance name
            tvApplianceName.setText(
                    "Appliance Name: " + applianceName
            );


            // Display appliance category
            tvCategory.setText(
                    "Category: " + category
            );


            // Display daily consumption
            tvDailyConsumption.setText(
                    "Daily Consumption: " +
                            String.format("%.2f", dailyConsumption) +
                            " kWh"
            );


            // Display monthly consumption
            tvMonthlyConsumption.setText(
                    "Monthly Consumption: " +
                            String.format("%.2f", monthlyConsumption) +
                            " kWh"
            );


            // Display monthly cost
            tvMonthlyCost.setText(
                    "Monthly Electricity Cost: R" +
                            String.format("%.2f", monthlyCost)
            );


            // =====================================
            // QUESTION 3.3(b)
            // ENERGY EFFICIENCY RATING
            // =====================================

            Recommendation recommendation =
                    new Recommendation();

            String efficiencyRating =
                    recommendation.determineEfficiencyCategory(
                            monthlyConsumption
                    );

            tvEfficiencyRating.setText(
                    "Energy Efficiency Rating: " +
                            efficiencyRating
            );


            // =====================================
            // QUESTION 3.3(c)
            // ELECTRICITY SAVING RECOMMENDATION
            // =====================================

            String savingRecommendation =
                    recommendation.getRecommendation(
                            monthlyConsumption
                    );

            tvRecommendation.setText(
                    "Recommendation: " +
                            savingRecommendation
            );
        }

        cursor.close();


        // =====================================
        // CALCULATE AGAIN BUTTON
        // =====================================

        btnCalculateAgain.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            ResultsActivity.this,
                            InputActivity.class
                    );

            startActivity(intent);

            finish();
        });


        // ===================================== 
        // EXIT BUTTON
        // =====================================

        btnExit.setOnClickListener(v -> {

            finishAffinity();

        });
    }
}
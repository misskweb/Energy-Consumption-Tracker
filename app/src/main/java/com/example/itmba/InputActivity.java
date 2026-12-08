package com.example.itmba;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class InputActivity extends AppCompatActivity {

    EditText etApplianceName;
    EditText etPowerRating;
    EditText etDailyUsageHours;
    EditText etElectricityTariff;

    Spinner spinnerCategory;

    Button btnCalculateSave;
    Button btnClear;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_input);

        // Connect Java variables to XML components
        etApplianceName = findViewById(R.id.etApplianceName);
        etPowerRating = findViewById(R.id.etPowerRating);
        etDailyUsageHours = findViewById(R.id.etDailyUsageHours);
        etElectricityTariff = findViewById(R.id.etElectricityTariff);

        spinnerCategory = findViewById(R.id.spinnerCategory);

        btnCalculateSave = findViewById(R.id.btnCalculateSave);
        btnClear = findViewById(R.id.btnClear);

        // Create appliance category list
        ArrayList<String> categories = new ArrayList<>();

        categories.add("Kitchen");
        categories.add("Entertainment");
        categories.add("Lighting");
        categories.add("Heating");
        categories.add("Cooling");

        // Create Spinner adapter
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categories
        );

        adapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spinnerCategory.setAdapter(adapter);

        // Clear button
        btnClear.setOnClickListener(v -> {

            etApplianceName.setText("");
            etPowerRating.setText("");
            etDailyUsageHours.setText("");
            etElectricityTariff.setText("");

            spinnerCategory.setSelection(0);
        });

        // Calculate & Save button
        btnCalculateSave.setOnClickListener(v -> {

            // Get input from the user
            String applianceName =
                    etApplianceName.getText().toString().trim();

            String powerText =
                    etPowerRating.getText().toString().trim();

            String usageText =
                    etDailyUsageHours.getText().toString().trim();

            String tariffText =
                    etElectricityTariff.getText().toString().trim();

            String category =
                    spinnerCategory.getSelectedItem().toString();


            // QUESTION 3.2(a) input validation


            // Check empty fields
            if (applianceName.isEmpty()) {

                etApplianceName.setError(
                        "Please enter the appliance name."
                );

                etApplianceName.requestFocus();
                return;
            }

            if (powerText.isEmpty()) {

                etPowerRating.setError(
                        "Please enter the power rating."
                );

                etPowerRating.requestFocus();
                return;
            }

            if (usageText.isEmpty()) {

                etDailyUsageHours.setError(
                        "Please enter daily usage hours."
                );

                etDailyUsageHours.requestFocus();
                return;
            }

            if (tariffText.isEmpty()) {

                etElectricityTariff.setError(
                        "Please enter the electricity tariff."
                );

                etElectricityTariff.requestFocus();
                return;
            }

            // Variables for numerical values
            double powerRating;
            double dailyUsageHours;
            double electricityTariff;

            // Convert text to numbers
            try {

                powerRating =
                        Double.parseDouble(powerText);

                dailyUsageHours =
                        Double.parseDouble(usageText);

                electricityTariff =
                        Double.parseDouble(tariffText);

            } catch (NumberFormatException e) {

                Toast.makeText(
                        InputActivity.this,
                        "Power rating, usage hours and tariff must be numeric.",
                        Toast.LENGTH_LONG
                ).show();

                return;
            }

            // Additional validation
            if (powerRating <= 0) {

                etPowerRating.setError(
                        "Power rating must be greater than 0."
                );

                etPowerRating.requestFocus();
                return;
            }

            if (dailyUsageHours <= 0 || dailyUsageHours > 24) {

                etDailyUsageHours.setError(
                        "Usage hours must be between 0 and 24."
                );

                etDailyUsageHours.requestFocus();
                return;
            }

            if (electricityTariff <= 0) {

                etElectricityTariff.setError(
                        "Tariff must be greater than 0."
                );

                etElectricityTariff.requestFocus();
                return;
            }

            // QUESTION 3.2(b) electricity calculations

            // Create ElectricityCalculator object
            ElectricityCalculator calculator =
                    new ElectricityCalculator();

            // Calculate daily electricity consumption
            double dailyConsumption =
                    calculator.calculateDailyConsumption(
                            powerRating,
                            dailyUsageHours
                    );

            // Calculate monthly electricity consumption
            double monthlyConsumption =
                    calculator.calculateMonthlyConsumption(
                            dailyConsumption
                    );

            // Calculate monthly electricity cost
            double monthlyCost =
                    calculator.calculateMonthlyCost(
                            monthlyConsumption,
                            electricityTariff
                    );

            // =========================
            // SAVE TO SQLITE
            // =========================

            DatabaseHelper databaseHelper =
                    new DatabaseHelper(InputActivity.this);

            long result =
                    databaseHelper.insertReport(
                            applianceName,
                            category,
                            dailyConsumption,
                            monthlyConsumption,
                            monthlyCost
                    );

            // Check if the report was saved
            if (result == -1) {

                Toast.makeText(
                        InputActivity.this,
                        "Error saving report.",
                        Toast.LENGTH_LONG
                ).show();

                return;

            } else {

                Toast.makeText(
                        InputActivity.this,
                        "Report saved successfully.",
                        Toast.LENGTH_SHORT
                ).show();

                // Open Results Activity
                Intent intent =
                        new Intent(
                                InputActivity.this,
                                ResultsActivity.class
                        );

                startActivity(intent);
            }
        });
    }
}
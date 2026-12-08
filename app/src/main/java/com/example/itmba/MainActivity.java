package com.example.itmba;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnStartCalculation;
    Button btnExit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Connect Java variables to XML buttons
        btnStartCalculation = findViewById(R.id.btnStartCalculation);
        btnExit = findViewById(R.id.btnExit);

        // Open InputActivity
        btnStartCalculation.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, InputActivity.class);
            startActivity(intent);
        });

        // Exit application
        btnExit.setOnClickListener(v -> {
            finishAffinity();
        });
    }
}
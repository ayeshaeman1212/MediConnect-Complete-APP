package com.example.mediconnectapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DoctorActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor);

        TextView tvRequest = findViewById(R.id.tvRequest);
        Button btnConfirm = findViewById(R.id.btnConfirm);
        TextView tvConfirmMsg = findViewById(R.id.tvConfirmMsg);
        EditText etTest = findViewById(R.id.etTest);
        Button btnRecommend = findViewById(R.id.btnRecommend);
        TextView tvRecommendMsg = findViewById(R.id.tvRecommendMsg);
        Button btnViewReport = findViewById(R.id.btnViewReport);
        TextView tvReport = findViewById(R.id.tvReport);
        Button btnBack = findViewById(R.id.btnBack);
        Button btnLogout = findViewById(R.id.btnLogout);

        SharedPreferences pref = getSharedPreferences("MediConnect", MODE_PRIVATE);

        String pName = pref.getString("patientName", "");
        String dName = pref.getString("doctorName", "");
        String date = pref.getString("date", "");
        boolean isBooked = pref.getBoolean("isBooked", false);
        boolean isConfirmed = pref.getBoolean("isConfirmed", false);

        if (isBooked) {
            tvRequest.setText("Patient: " + pName + "\nDoctor: " + dName + "\nDate: " + date);
        } else {
            tvRequest.setText("No Appointment Request Yet");
        }

        if (isConfirmed) {
            tvConfirmMsg.setText("Appointment Confirmed for " + pName);
        }

        String savedTest = pref.getString("recommendedTest", "");
        if (!savedTest.isEmpty()) {
            etTest.setText(savedTest);
            tvRecommendMsg.setText("Recommended: " + savedTest);
        }

        btnConfirm.setOnClickListener(v -> {
            if (!isBooked) {
                Toast.makeText(this, "No appointment to confirm", Toast.LENGTH_SHORT).show();
            } else {
                SharedPreferences.Editor editor = pref.edit();
                editor.putBoolean("isConfirmed", true);
                editor.apply();
                tvConfirmMsg.setText("Appointment Confirmed for " + pName);
                Toast.makeText(this, "Appointment Confirmed", Toast.LENGTH_SHORT).show();
            }
        });

        btnRecommend.setOnClickListener(v -> {
            String test = etTest.getText().toString().trim();
            if (test.isEmpty()) {
                Toast.makeText(this, "Please enter test name", Toast.LENGTH_SHORT).show();
            } else {
                SharedPreferences.Editor editor = pref.edit();
                editor.putString("recommendedTest", test);
                editor.remove("labReport");
                editor.apply();
                tvRecommendMsg.setText("This test has been recommended: " + test);
                tvReport.setText("");
                Toast.makeText(this, "Test Recommended", Toast.LENGTH_SHORT).show();
            }
        });

        btnViewReport.setOnClickListener(v -> {
            String report = pref.getString("labReport", "");
            String test = pref.getString("recommendedTest", "");
            if (report.isEmpty()) {
                tvReport.setText("Report has not been uploaded yet\nLab has not uploaded the report yet");
            } else {
                tvReport.setText("New Report from Lab\nTest: " + test + "\nResult: " + report);
            }
        });

        btnBack.setOnClickListener(v -> {
            startActivity(new Intent(this, RoleActivity.class));
            finish();
        });

        btnLogout.setOnClickListener(v -> {
            SharedPreferences.Editor editor = pref.edit();
            editor.clear();
            editor.apply();
            Toast.makeText(this, "Logged Out - All Data Cleared", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, RoleActivity.class));
            finish();
        });
    }
}
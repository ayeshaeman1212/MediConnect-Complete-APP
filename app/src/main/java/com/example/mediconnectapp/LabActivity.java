package com.example.mediconnectapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LabActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab);

        TextView tvRequest = findViewById(R.id.tvRequest);
        EditText etResult = findViewById(R.id.etResult);
        Button btnUpload = findViewById(R.id.btnUpload);
        TextView tvUploadMsg = findViewById(R.id.tvUploadMsg);
        Button btnBack = findViewById(R.id.btnBack);
        Button btnLogout = findViewById(R.id.btnLogout);
        SharedPreferences pref = getSharedPreferences("MediConnect", MODE_PRIVATE);

        // Doctor ne jo Test Recommend kiya tha wahi exact yahan aayega
        String pName = pref.getString("patientName", "");
        String test = pref.getString("recommendedTest", "");
        boolean isBooked = pref.getBoolean("isBooked", false);

        if (isBooked && !test.isEmpty()) {
            tvRequest.setText("Doctor Request\nPatient: " + pName + "\nTest: " + test);
        } else if (isBooked) {
            tvRequest.setText("Doctor Request\nPatient: " + pName + "\nTest: Not Recommended Yet");
        } else {
            tvRequest.setText("No Test Request Yet");
        }

        String savedReport = pref.getString("labReport", "");
        if (!savedReport.isEmpty()) {
            etResult.setText(savedReport);
            tvUploadMsg.setText("Report Uploaded: " + savedReport + "\nDoctor can now see this report");
        }

        btnUpload.setOnClickListener(v -> {
            String result = etResult.getText().toString().trim();
            if (test.isEmpty()) {
                Toast.makeText(this, "Doctor has not recommended any test yet", Toast.LENGTH_SHORT).show();
            } else if (result.isEmpty()) {
                Toast.makeText(this, "Please enter test result", Toast.LENGTH_SHORT).show();
            } else {
                // Ye report ab Doctor aur Patient dono ko dikhegi
                SharedPreferences.Editor editor = pref.edit();
                editor.putString("labReport", result);
                editor.apply();

                tvUploadMsg.setText("Report Uploaded: " + result + "\nAb isko Doctor aur Patient dekh sakte hain");
                Toast.makeText(this, "Report Uploaded", Toast.LENGTH_SHORT).show();
            }
        });

        btnBack.setOnClickListener(v -> {
            startActivity(new Intent(this, RoleActivity.class));
            finish();
        });
        btnLogout.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}
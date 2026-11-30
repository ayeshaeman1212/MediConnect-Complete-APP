package com.example.mediconnectapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PatientActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient);

        EditText etPatient = findViewById(R.id.etPatient);
        EditText etDoctor = findViewById(R.id.etDoctor);
        EditText etDate = findViewById(R.id.etDate);
        Button btnBook = findViewById(R.id.btnBook);
        TextView tvBookMsg = findViewById(R.id.tvBookMsg);
        Button btnView = findViewById(R.id.btnView);
        TextView tvReport = findViewById(R.id.tvReport);
        Button btnBack = findViewById(R.id.btnBack);
        Button btnLogout = findViewById(R.id.btnLogout);

        SharedPreferences pref = getSharedPreferences("MediConnect", MODE_PRIVATE);

        etPatient.setText("");
        etDoctor.setText("");
        etDate.setText("");

        boolean isBooked = pref.getBoolean("isBooked", false);
        if (isBooked) {
            String pOld = pref.getString("patientName", "");
            String dOld = pref.getString("doctorName", "");
            String dateOld = pref.getString("date", "");
            tvBookMsg.setText("Appointment Requested for " + pOld + " with " + dOld + " on " + dateOld);
        }

        // Book Appointment
        btnBook.setOnClickListener(v -> {
            String pName = etPatient.getText().toString().trim();
            String dName = etDoctor.getText().toString().trim();
            String date = etDate.getText().toString().trim();
            if (pName.isEmpty() || dName.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            } else {
                SharedPreferences.Editor editor = pref.edit();
                editor.putString("patientName", pName);
                editor.putString("doctorName", dName);
                editor.putString("date", date);
                editor.putBoolean("isBooked", true);
                editor.putBoolean("isConfirmed", false);
                editor.remove("recommendedTest");
                editor.remove("labReport");
                editor.apply();
                tvBookMsg.setText("Appointment Requested for " + pName + " with " + dName + " on " + date);
                Toast.makeText(this, "Appointment Requested", Toast.LENGTH_SHORT).show();
            }
        });

        // View Report
        btnView.setOnClickListener(v -> {
            String report = pref.getString("labReport", "");
            String test = pref.getString("recommendedTest", "");
            if (test.isEmpty()) {
                tvReport.setText("Doctor has not recommended any test yet");
            } else if (report.isEmpty()) {
                tvReport.setText("Your report has not arrived yet\nTest: " + test + "\nPlease wait for the report");
            } else {
                tvReport.setText("Your Report Is Ready\nTest: " + test + "\nResult: " + report);
            }
        });

        // Back to Role
        btnBack.setOnClickListener(v -> {
            startActivity(new Intent(this, RoleActivity.class));
            finish();
        });

        // Logout - Seedha Login Page (MainActivity) par jayega
        btnLogout.setOnClickListener(v -> {
            SharedPreferences.Editor editor = pref.edit();
            editor.clear();
            editor.apply();
            Toast.makeText(this, "Logged Out Successfully", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}
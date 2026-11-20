package com.example.mediconnectapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class DoctorActivity extends AppCompatActivity {

    Button btnConfirm, btnRecommend, btnBack, btnLogout;
    EditText etTest;
    TextView tvReport;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor);

        btnConfirm = findViewById(R.id.btnConfirm);
        btnRecommend = findViewById(R.id.btnRecommend);
        btnBack = findViewById(R.id.btnBack);
        btnLogout = findViewById(R.id.btnLogout);
        etTest = findViewById(R.id.etTest);
        tvReport = findViewById(R.id.tvReport);

        btnConfirm.setOnClickListener(v -> {
            Toast.makeText(this, "Appointment Confirmed", Toast.LENGTH_SHORT).show();
        });

        btnRecommend.setOnClickListener(v -> {
            String test = etTest.getText().toString();
            if (test.isEmpty()) {
                Toast.makeText(this, "Please write test name", Toast.LENGTH_SHORT).show();
            } else {
                tvReport.setText("Recommended Test: " + test);
                Toast.makeText(this, "Test Recommended", Toast.LENGTH_SHORT).show();
            }
        });

        btnBack.setOnClickListener(v -> finish());

        btnLogout.setOnClickListener(v -> {
            Toast.makeText(this, "Logged Out", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
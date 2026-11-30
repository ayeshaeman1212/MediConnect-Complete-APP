package com.example.mediconnectapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RoleActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role);

        Button btnDashboard = findViewById(R.id.btnDashboard);
        LinearLayout cardPatient = findViewById(R.id.cardPatient);
        LinearLayout cardDoctor = findViewById(R.id.cardDoctor);
        LinearLayout cardLab = findViewById(R.id.cardLab);

        // Upar wala blue button - sirf message dikhayega
        btnDashboard.setOnClickListener(v -> {
            Toast.makeText(this, "Please Choose Your Role Below", Toast.LENGTH_SHORT).show();
        });

        // Patient Card dabane par Patient Panel khulega
        cardPatient.setOnClickListener(v -> {
            startActivity(new Intent(this, PatientActivity.class));
        });

        // Doctor Card dabane par Doctor Panel khulega
        cardDoctor.setOnClickListener(v -> {
            startActivity(new Intent(this, DoctorActivity.class));
        });

        // Lab Card dabane par Lab Panel khulega
        cardLab.setOnClickListener(v -> {
            startActivity(new Intent(this, LabActivity.class));
        });
    }
}
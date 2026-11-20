package com.example.mediconnectapp;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class PatientActivity extends AppCompatActivity {

    boolean isAppointmentBooked = false; // Ye yaad rakhega Appointment hui ya nahi
    String savedPatient = "";
    String savedDoctor = "";
    String savedDate = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_patient);

        EditText etPatientName = findViewById(R.id.etPatientName);
        EditText etDoctorName = findViewById(R.id.etDoctorName);
        EditText etDate = findViewById(R.id.etDate);
        Button btnBook = findViewById(R.id.btnBook);
        Button btnViewReport = findViewById(R.id.btnViewReport);
        Button btnBack = findViewById(R.id.btnBack);
        Button btnLogout = findViewById(R.id.btnLogout);

        // 1. BOOK APPOINTMENT
        btnBook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String pName = etPatientName.getText().toString();
                String dName = etDoctorName.getText().toString();
                String date = etDate.getText().toString();
                if (pName.equals("") || dName.equals("") || date.equals("")) {
                    Toast.makeText(PatientActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    isAppointmentBooked = true;
                    savedPatient = pName;
                    savedDoctor = dName;
                    savedDate = date;
                    Toast.makeText(PatientActivity.this, "Appointment Booked Successfully", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 2. VIEW MY REPORT - Ab ye samajhdar ho gaya
        btnViewReport.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isAppointmentBooked) {
                    // Agar Appointment hai to Report dikhao
                    AlertDialog.Builder builder = new AlertDialog.Builder(PatientActivity.this);
                    builder.setTitle("My Medical Report");
                    builder.setMessage("Patient Name: " + savedPatient + "\nDoctor Name: " + savedDoctor + "\nDate: " + savedDate + "\n\nDiagnosis: Normal Checkup\nPrescription: Rest + Medicine\nStatus: Report Ready");
                    builder.setPositiveButton("OK", null);
                    builder.show();
                } else {
                    // Agar Appointment nahi hai to yehi aayega
                    Toast.makeText(PatientActivity.this, "No Report Found", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // 3. BACK TO ROLES
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PatientActivity.this, RoleActivity.class);
                startActivity(intent);
            }
        });

        // 4. LOGOUT
        btnLogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(PatientActivity.this, "Logged Out", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(PatientActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }
}
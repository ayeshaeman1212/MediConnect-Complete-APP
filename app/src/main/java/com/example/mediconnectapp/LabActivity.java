package com.example.mediconnectapp;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class LabActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lab);

        TextView tvTestRequest = findViewById(R.id.tvTestRequest);
        EditText etResult = findViewById(R.id.etResult);
        Button btnUpload = findViewById(R.id.btnUpload);
        TextView tvStatus = findViewById(R.id.tvStatus);

        // Doctor ne jo test bola tha, wo yahan dikhega
        tvTestRequest.setText("Doctor Request:\nPatient: Ali\nTest: Blood Test");

        btnUpload.setOnClickListener(v -> {
            String result = etResult.getText().toString().trim();
            if(result.isEmpty()){
                tvStatus.setText("Please enter result");
            } else {
                tvStatus.setText("Report Uploaded: " + result + "\nDoctor can now see this report");
            }
        });
        Button btnBack = findViewById(R.id.btnBack);
        btnBack.setOnClickListener(v -> finish());
    }
}
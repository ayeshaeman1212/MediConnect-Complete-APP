package com.example.mediconnectapp;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {

    LinearLayout llName;
    EditText etName, etEmail, etPassword;
    MaterialButton btnLogin;
    TextView tvToggle, tvForgot;
    boolean isLogin = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        llName = findViewById(R.id.llName);
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvToggle = findViewById(R.id.tvToggle);
        tvForgot = findViewById(R.id.tvForgot);

        tvToggle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isLogin) {
                    isLogin = false;
                    llName.setVisibility(View.VISIBLE);
                    btnLogin.setText("SIGN UP");
                    tvToggle.setText("Already have account? Login");
                } else {
                    isLogin = true;
                    llName.setVisibility(View.GONE);
                    btnLogin.setText("LOGIN");
                    tvToggle.setText("Don't have account? Sign Up");
                }
            }
        });

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = etEmail.getText().toString().trim();
                String pass = etPassword.getText().toString().trim();

                if (email.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                } else {
                    if (isLogin) {
                        Toast.makeText(MainActivity.this, "Login Successful", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(MainActivity.this, RoleActivity.class);
                        startActivity(intent);
                    } else {
                        Toast.makeText(MainActivity.this, "Sign Up Successful", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(MainActivity.this, RoleActivity.class);
                        startActivity(intent);
                    }
                }
            }
        });

        tvForgot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = etEmail.getText().toString().trim();
                if (email.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter your email first", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Reset link sent to " + email, Toast.LENGTH_LONG).show();
                }
            }
        });
    }
}
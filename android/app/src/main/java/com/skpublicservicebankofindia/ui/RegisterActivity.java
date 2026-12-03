package com.skpublicservicebankofindia.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.ViewFlipper;
import androidx.appcompat.app.AppCompatActivity;

import com.skpublicservicebankofindia.R;

public class RegisterActivity extends AppCompatActivity {

    private ViewFlipper wizardFlipper;
    private EditText etFirstName, etLastName, etMobile, etPan, etUsername, etPassword;
    private Button btnNextStep1, btnNextStep2, btnSubmitAccount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        wizardFlipper = findViewById(R.id.wizardFlipper);
        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etMobile = findViewById(R.id.etMobile);
        etPan = findViewById(R.id.etPan);
        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);

        btnNextStep1 = findViewById(R.id.btnNextStep1);
        btnNextStep2 = findViewById(R.id.btnNextStep2);
        btnSubmitAccount = findViewById(R.id.btnSubmitAccount);

        btnNextStep1.setOnClickListener(v -> {
            if (etFirstName.getText().toString().trim().isEmpty()) {
                Toast.makeText(this, "First name required", Toast.LENGTH_SHORT).show();
            } else {
                wizardFlipper.showNext();
            }
        });

        btnNextStep2.setOnClickListener(v -> {
            if (etMobile.getText().toString().trim().isEmpty()) {
                Toast.makeText(this, "Mobile number required", Toast.LENGTH_SHORT).show();
            } else {
                wizardFlipper.showNext();
            }
        });

        btnSubmitAccount.setOnClickListener(v -> {
            Toast.makeText(this, "Account Registered Successfully!", Toast.LENGTH_LONG).show();
            finish();
        });
    }
}

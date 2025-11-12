package com.example.nhom10;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class OtpActivity extends AppCompatActivity {

    private EditText otpCodeEditText;
    private Button btnConfirmOTP;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp);

        otpCodeEditText = findViewById(R.id.otpCode);
        btnConfirmOTP = findViewById(R.id.btnConfirmOTP);

        btnConfirmOTP.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String otpCode = otpCodeEditText.getText().toString();
                String email = getIntent().getStringExtra("email");

                // TODO: Add your OTP verification logic here
                
                Toast.makeText(OtpActivity.this, "OTP confirmed for " + email, Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(OtpActivity.this, MainActivity.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
                startActivity(intent);
                finish();
            }
        });
    }
}

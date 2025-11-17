package com.example.fixify.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import com.example.fixify.R;
import com.example.fixify.data.DummyData;
import com.example.fixify.models.User;
import com.example.fixify.models.UserRole;
import com.example.fixify.ui.client.ClientHomeActivity;
import com.example.fixify.ui.provider.ProviderProfileActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register);

        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPassword = findViewById(R.id.etPassword);
        EditText etFullName = findViewById(R.id.etFullName);
        RadioGroup rgRole = findViewById(R.id.rgRole);
        Button btnRegister = findViewById(R.id.btnRegister);
        TextView tvLogin = findViewById(R.id.tvLogin);

        btnRegister.setOnClickListener(view -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String fullName = etFullName.getText().toString().trim();

            // Input validation
            if (email.isEmpty() || password.isEmpty() || fullName.isEmpty()) {
                Toast.makeText(RegisterActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                Toast.makeText(RegisterActivity.this, "Please enter a valid email", Toast.LENGTH_SHORT).show();
                return;
            }

            if (password.length() < 6) {
                Toast.makeText(RegisterActivity.this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show();
                return;
            }

            if (rgRole.getCheckedRadioButtonId() == -1) {
                Toast.makeText(RegisterActivity.this, "Please select a role", Toast.LENGTH_SHORT).show();
                return;
            }

            // Determine selected role
            UserRole selectedRole;
            int checkedId = rgRole.getCheckedRadioButtonId();
            if (checkedId == R.id.rbProvider) {
                selectedRole = UserRole.PROVIDER;
            } else {
                selectedRole = UserRole.CLIENT;
            }

            // Create new user
            User newUser = new User(
                    "user_" + System.currentTimeMillis(),
                    fullName,
                    email,
                    password,
                    selectedRole,
                    "", // phone
                    ""  // profileImage
            );
            DummyData.setCurrentUser(newUser);

            // Navigate based on role
            Intent intent;
            if (selectedRole == UserRole.CLIENT) {
                intent = new Intent(RegisterActivity.this, ClientHomeActivity.class);
            } else {
                intent = new Intent(RegisterActivity.this, ProviderProfileActivity.class);
            }
            startActivity(intent);
            finish();
        });

        tvLogin.setOnClickListener(view -> {
            // Navigate back to login
            Intent intent = new Intent(RegisterActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
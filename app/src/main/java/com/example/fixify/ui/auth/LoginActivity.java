
package com.example.fixify.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.fixify.R;
import com.example.fixify.models.User;
import com.example.fixify.models.UserRole;
import com.example.fixify.ui.client.ClientHomeActivity;
import com.example.fixify.ui.provider.ProviderHomeActivity;
import com.example.fixify.utils.SessionManager;

import java.util.ArrayList;

public class LoginActivity extends AppCompatActivity {
    private String role;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        sessionManager = new SessionManager(this);

        // to get role from intent (client or provider)
        role = getIntent().getStringExtra("role");
        if (role == null) {
            role = "client";
        }

        // Initialize views
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvRegister = findViewById(R.id.tvRegister);

        // Login button click
        btnLogin.setOnClickListener(view -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            // Validate inputs
            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(LoginActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // Extract name from email (part before @)
            String emailName = email.contains("@") ? email.split("@")[0] : email;
            String firstName = emailName.substring(0, 1).toUpperCase() +
                    (emailName.length() > 1 ? emailName.substring(1) : "");

            // Create user object
            User user = new User(
                    "user_" + System.currentTimeMillis(), // Generate unique user ID
                    firstName,                            // First name from email
                    "User",                               // Default last name
                    email,                                // Email
                    password,                             // Password
                    "09123456789",                        // Default phone number
                    "Manila",                             // Default location
                    role.equals("client") ? UserRole.CLIENT : UserRole.PROVIDER, // Role
                    "",                                   // Empty avatar URL
                    new ArrayList<>()                     // Empty services list
            );
            // Save user to session
            sessionManager.saveUser(user);

            // Show success message
            Toast.makeText(this, "Login successful!", Toast.LENGTH_SHORT).show();

            // Navigate based on role
            Intent intent;
            if (role.equals("client")) {
                intent = new Intent(this, ClientHomeActivity.class);
            } else {
                intent = new Intent(this, ProviderHomeActivity.class);
            }
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        // Register link click
        tvRegister.setOnClickListener(view -> {
            Intent intent = new Intent(LoginActivity.this, RegisterActivity.class);
            intent.putExtra("role", role);
            startActivity(intent);
        });
    }
}
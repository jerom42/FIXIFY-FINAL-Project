package com.example.fixify.ui.client;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.fixify.R;
import com.example.fixify.models.User;
import com.example.fixify.utils.SessionManager;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;

public class EditProfileActivity extends AppCompatActivity {

    private SessionManager sessionManager;
    private EditText etFirstName, etLastName, etEmail, etPhone, etLocation;
    private MaterialButton btnSaveProfile;
    private ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile);

        sessionManager = new SessionManager(this);

        // Initialize views
        btnBack = findViewById(R.id.btnBack);
        etFirstName = findViewById(R.id.etFirstName);
        etLastName = findViewById(R.id.etLastName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etLocation = findViewById(R.id.etLocation);
        btnSaveProfile = findViewById(R.id.btnSaveProfile);

        // Load current user data
        User currentUser = sessionManager.getCurrentUser();
        if (currentUser != null) {
            etFirstName.setText(currentUser.getFirstName());
            etLastName.setText(currentUser.getLastName());
            etEmail.setText(currentUser.getEmail());
            etPhone.setText(currentUser.getPhone());
            etLocation.setText(currentUser.getLocation());
        }

        // Back button
        btnBack.setOnClickListener(v -> finish());

        // Save profile button
        btnSaveProfile.setOnClickListener(v -> {
            if (validateInputs()) {
                saveProfile();
            }
        });
    }

    private boolean validateInputs() {
        String firstName = etFirstName.getText().toString().trim();
        String lastName = etLastName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String location = etLocation.getText().toString().trim();

        if (firstName.isEmpty()) {
            etFirstName.setError("First name is required");
            etFirstName.requestFocus();
            return false;
        }

        if (lastName.isEmpty()) {
            etLastName.setError("Last name is required");
            etLastName.requestFocus();
            return false;
        }

        if (email.isEmpty()) {
            etEmail.setError("Email is required");
            etEmail.requestFocus();
            return false;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Please enter a valid email");
            etEmail.requestFocus();
            return false;
        }

        if (phone.isEmpty()) {
            etPhone.setError("Phone number is required");
            etPhone.requestFocus();
            return false;
        }

        if (location.isEmpty()) {
            etLocation.setError("Location is required");
            etLocation.requestFocus();
            return false;
        }

        return true;
    }

    private void saveProfile() {
        User currentUser = sessionManager.getCurrentUser();
        if (currentUser != null) {
            String firstName = etFirstName.getText().toString().trim();
            String lastName = etLastName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String location = etLocation.getText().toString().trim();

            User updatedUser = new User(
                    currentUser.getUserId(),    // Keep original user ID
                    firstName,                  // Updated first name
                    lastName,                   // Updated last name
                    email,                      // Updated email
                    currentUser.getPassword(),  // Keep original password
                    phone,                      // Updated phone
                    location,                   // Updated location
                    currentUser.getRole(),      // Keep original role
                    currentUser.getAvatar(), // Keep original avatar
                    new ArrayList<>()           // Empty services list
            );


            // Update session
            sessionManager.saveUser(updatedUser);

            Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}
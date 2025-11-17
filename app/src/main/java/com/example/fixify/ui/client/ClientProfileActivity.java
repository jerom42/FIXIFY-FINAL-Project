package com.example.fixify.ui.client;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fixify.R;
import com.example.fixify.adapters.JobRequestAdapter;
import com.example.fixify.adapters.ReviewAdapter;
import com.example.fixify.data.DummyData;
import com.example.fixify.models.User;
import com.example.fixify.ui.auth.RoleSelectionActivity;
import com.example.fixify.utils.SessionManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class ClientProfileActivity extends AppCompatActivity {
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_client_profile);

        // Initialize SessionManager
        sessionManager = new SessionManager(this);

        // Initialize views
        TextView tvName = findViewById(R.id.tvName);
        TextView tvEmail = findViewById(R.id.tvEmail);
        MaterialButton btnEditProfile = findViewById(R.id.btnEditProfile);
        RecyclerView rvJobRequests = findViewById(R.id.rvJobRequests);
        RecyclerView rvReviews = findViewById(R.id.rvReviews);
        MaterialButton btnPostNewJob = findViewById(R.id.btnPostNewJob);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // Get current user from session
        User currentUser = sessionManager.getCurrentUser();

        // If no user found, redirect to RoleSelectionActivity
        if (currentUser == null) {
            Toast.makeText(this, "Session expired. Please log in again.", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(this, RoleSelectionActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return;
        }

        // Display user data
        tvName.setText(currentUser.getFirstName() + " " + currentUser.getLastName());
        tvEmail.setText(currentUser.getEmail());

        // Setup Job Requests RecyclerView
        rvJobRequests.setLayoutManager(new LinearLayoutManager(this));
        JobRequestAdapter jobAdapter = new JobRequestAdapter(
                DummyData.getProviderJobRequests(),
                job -> Toast.makeText(this, "Job: " + job.getTitle(), Toast.LENGTH_SHORT).show()
        );
        rvJobRequests.setAdapter(jobAdapter);

        // Setup Reviews RecyclerView
        rvReviews.setLayoutManager(new LinearLayoutManager(this));
        ReviewAdapter reviewAdapter = new ReviewAdapter(DummyData.getReviews());
        rvReviews.setAdapter(reviewAdapter);

        // Post New Job button - Opens PostJobActivity
        btnPostNewJob.setOnClickListener(view -> {
            Intent intent = new Intent(this, PostJobActivity.class);
            startActivity(intent);
        });

        // Edit Profile button - Opens EditProfileActivity
        btnEditProfile.setOnClickListener(view -> {
            Intent intent = new Intent(this, EditProfileActivity.class);
            startActivity(intent);
        });


        // Bottom Navigation setup
        bottomNav.setSelectedItemId(R.id.nav_profile);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                startActivity(new Intent(ClientProfileActivity.this, ClientHomeActivity.class));
                overridePendingTransition(0, 0);
                return true;

            } else if (itemId == R.id.nav_browse) {
                startActivity(new Intent(ClientProfileActivity.this, BrowseServicesActivity.class));
                overridePendingTransition(0, 0);
                return true;

            } else if (itemId == R.id.nav_bookings) {
                startActivity(new Intent(ClientProfileActivity.this, BookingsActivity.class));
                overridePendingTransition(0, 0);
                return true;

            } else if (itemId == R.id.nav_profile) {
                return true;
            }

            return false;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Refresh user data when returning from EditProfileActivity
        User currentUser = sessionManager.getCurrentUser();
        if (currentUser != null) {
            TextView tvName = findViewById(R.id.tvName);
            TextView tvEmail = findViewById(R.id.tvEmail);
            tvName.setText(currentUser.getFirstName() + " " + currentUser.getLastName());
            tvEmail.setText(currentUser.getEmail());
        }
    }
}
package com.example.fixify.ui.provider;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.fixify.R;
import com.example.fixify.adapters.JobRequestAdapter;
import com.example.fixify.data.DummyData;
import com.example.fixify.models.User;
import com.example.fixify.ui.client.BookingsActivity;
import com.example.fixify.ui.client.BrowseServicesActivity;
import com.example.fixify.utils.SessionManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.button.MaterialButton;

public class ProviderProfileActivity extends AppCompatActivity {
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_provider_profile);

        // Initialize SessionManager
        sessionManager = new SessionManager(this);

        // Initialize views
        TextView tvName = findViewById(R.id.tvName);
        TextView tvService = findViewById(R.id.tvService);
        TextView tvRating = findViewById(R.id.tvRating);
        TextView tvAbout = findViewById(R.id.tvAbout);
        TextView tvHourlyRate = findViewById(R.id.tvHourlyRate);
        TextView tvAvailability = findViewById(R.id.tvAvailability);
        MaterialButton btnEditProfile = findViewById(R.id.btnEditProfile);
        RecyclerView rvJobRequests = findViewById(R.id.rvJobRequests);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // Get current user from session
        User currentUser = sessionManager.getCurrentUser();
        if (currentUser != null) {
            tvName.setText(currentUser.getFirstName() + " " + currentUser.getLastName());

            // Set provider-specific service type based on location or default
            String serviceType = getProviderServiceType(currentUser);
            tvService.setText(serviceType);

            // Set provider-specific rating
            tvRating.setText("⭐ " + getProviderRating(currentUser) + " (" + getProviderReviewCount(currentUser) + " Reviews)");

            // Set provider-specific about
            tvAbout.setText(getProviderAbout(currentUser));

            // Set provider-specific rates
            tvHourlyRate.setText("$" + getProviderHourlyRate(currentUser) + "/hour");

            // Set provider-specific availability
            tvAvailability.setText(getProviderAvailability(currentUser));
        } else {
            tvName.setText("Provider Name");
            tvService.setText("Service Provider");
            tvRating.setText("⭐ 4.5 (0 Reviews)");
            tvAbout.setText("Professional service provider");
            tvHourlyRate.setText("$30/hour");
            tvAvailability.setText("Available on request");
        }

        // Setup Job Requests RecyclerView - shows jobs assigned to THIS provider
        rvJobRequests.setLayoutManager(new LinearLayoutManager(this));
        JobRequestAdapter jobAdapter = new JobRequestAdapter(
                DummyData.getProviderJobRequests(),
                job -> {
                    Toast.makeText(this, "Job: " + job.getTitle(), Toast.LENGTH_SHORT).show();
                }
        );
        rvJobRequests.setAdapter(jobAdapter);

        // Edit Profile button
        btnEditProfile.setOnClickListener(view -> {
            Toast.makeText(this, "Edit profile - Coming soon!", Toast.LENGTH_SHORT).show();
        });

        // Bottom Navigation
        bottomNav.setSelectedItemId(R.id.nav_profile);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                Intent intent = new Intent(this, ProviderHomeActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_browse) {
                startActivity(new Intent(this, BrowseServicesActivity.class));
                return true;
            } else if (itemId == R.id.nav_bookings) {
                startActivity(new Intent(this, BookingsActivity.class));
                return true;
            } else if (itemId == R.id.nav_profile) {
                return true;
            }
            return false;
        });
    }

    // Helper methods to get provider-specific data
    private String getProviderServiceType(User user) {
        // we can expand this based on user location or add a serviceType field to User model
        switch (user.getLocation().toLowerCase()) {
            case "manila":
                return "Plumbing & Electrical Services";
            case "quezon city":
                return "Home Cleaning & Maintenance";
            case "makati":
                return "Carpentry & Renovation";
            default:
                return "General Home Services";
        }
    }

    private double getProviderRating(User user) {
        // Mock ratings based on user ID
        int id = Integer.parseInt(user.getUserId().replaceAll("[^0-9]", ""));
        return 4.0 + (id % 10) * 0.1;
    }

    private int getProviderReviewCount(User user) {
        // Mock review count
        int id = Integer.parseInt(user.getUserId().replaceAll("[^0-9]", ""));
        return 50 + (id * 15);
    }

    private String getProviderAbout(User user) {
        return "Experienced and detail-oriented service provider serving " +
                user.getLocation() + " area. Committed to delivering high-quality work " +
                "with excellent customer service. Available for both residential and commercial projects.";
    }

    private int getProviderHourlyRate(User user) {
        // Mock rates based on location
        switch (user.getLocation().toLowerCase()) {
            case "makati":
                return 45;
            case "manila":
                return 40;
            case "quezon city":
                return 35;
            default:
                return 30;
        }
    }

    private String getProviderAvailability(User user) {
        return "Monday to Saturday, 8:00 AM - 6:00 PM\nSunday by appointment only";
    }
}
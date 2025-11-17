package com.example.fixify.ui.client;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fixify.R;
import com.example.fixify.adapters.JobRequestAdapter;
import com.example.fixify.adapters.ProviderAdapter;
import com.example.fixify.data.DummyData;
import com.example.fixify.models.JobRequest;
import com.example.fixify.models.User;
import com.example.fixify.ui.provider.ProviderDetailsActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class ClientHomeActivity extends AppCompatActivity {
    private RecyclerView rvFeaturedProviders;
    private RecyclerView rvPublicJobs;
    private ProviderAdapter providerAdapter;
    private JobRequestAdapter jobAdapter;
    private List<User> allProviders;
    private List<User> filteredProviders;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_client_home);

        EditText etSearch = findViewById(R.id.etSearch);
        rvFeaturedProviders = findViewById(R.id.rvFeaturedProviders);
        rvPublicJobs = findViewById(R.id.rvPublicJobs);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // Initialize providers list
        allProviders = DummyData.getProviders();
        filteredProviders = new ArrayList<>(allProviders);

        // Setup Featured Providers (Horizontal)
        rvFeaturedProviders.setLayoutManager(
                new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        );

        List<User> featuredProviders = new ArrayList<>();
        if (allProviders != null && !allProviders.isEmpty()) {
            int endIndex = Math.min(allProviders.size(), 3);
            featuredProviders = new ArrayList<>(allProviders.subList(0, endIndex));
        }

        providerAdapter = new ProviderAdapter(featuredProviders, provider -> {
            Intent intent = new Intent(ClientHomeActivity.this, ProviderDetailsActivity.class);
            intent.putExtra("providerId", provider.getUserId());
            startActivity(intent);
        });
        rvFeaturedProviders.setAdapter(providerAdapter);

        // Setup Public Job Requests with Accept functionality
        rvPublicJobs.setLayoutManager(new LinearLayoutManager(this));

        List<JobRequest> publicJobs = new ArrayList<>();
        if (DummyData.getJobRequests() != null && !DummyData.getJobRequests().isEmpty()) {
            int endIndex = Math.min(DummyData.getJobRequests().size(), 3);
            publicJobs = new ArrayList<>(DummyData.getJobRequests().subList(0, endIndex));
        }

        jobAdapter = new JobRequestAdapter(
                publicJobs,
                // On View Details Click
                job -> showJobDetailsDialog(job),
                // On Accept Job Click
                job -> handleJobAcceptance(job)
        );
        rvPublicJobs.setAdapter(jobAdapter);

        // Search functionality
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterProviders(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // Bottom Navigation
        bottomNav.setSelectedItemId(R.id.nav_home);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                return true;
            } else if (itemId == R.id.nav_browse) {
                startActivity(new Intent(ClientHomeActivity.this, BrowseServicesActivity.class));
                return true;
            } else if (itemId == R.id.nav_bookings) {
                startActivity(new Intent(ClientHomeActivity.this, BookingsActivity.class));
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(ClientHomeActivity.this, ClientProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    /** Filter providers based on search query */
    private void filterProviders(String query) {
        filteredProviders.clear();

        if (query.isEmpty()) {
            filteredProviders.addAll(allProviders);
        } else {
            String lowerQuery = query.toLowerCase();
            for (User provider : allProviders) {
                if (provider.getFirstName().toLowerCase().contains(lowerQuery) ||
                        provider.getLastName().toLowerCase().contains(lowerQuery) ||
                        provider.getLocation().toLowerCase().contains(lowerQuery) ||
                        provider.getServices().toString().toLowerCase().contains(lowerQuery)) {
                    filteredProviders.add(provider);
                }
            }
        }

        int endIndex = Math.min(filteredProviders.size(), 3);
        List<User> newFeatured = new ArrayList<>(
                filteredProviders.subList(0, endIndex)
        );

        providerAdapter = new ProviderAdapter(newFeatured, provider -> {
            Intent intent = new Intent(ClientHomeActivity.this, ProviderDetailsActivity.class);
            intent.putExtra("providerId", provider.getUserId());
            startActivity(intent);
        });
        rvFeaturedProviders.setAdapter(providerAdapter);
    }

    // Show job details in a dialog
    private void showJobDetailsDialog(JobRequest job) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(job.getTitle());

        // Build message safely - check if category exists
        StringBuilder message = new StringBuilder();
        message.append("Description: ").append(job.getDescription()).append("\n\n");
        message.append("Budget: ").append(job.getBudget()).append("\n");
        message.append("Location: ").append(job.getLocation()).append("\n");

        // FIXED: Safely check for category
        try {
            String category = job.getCategory();
            if (category != null && !category.isEmpty()) {
                message.append("Category: ").append(category).append("\n");
            }
        } catch (Exception e) {
            // Category method doesn't exist, skip it
        }

        message.append("Posted: ").append(job.getPostedTime());

        builder.setMessage(message.toString());
        builder.setPositiveButton("Accept Job", (dialog, which) -> {
            handleJobAcceptance(job);
        });
        builder.setNegativeButton("Close", null);
        builder.show();
    }

    // Handle job acceptance
    private void handleJobAcceptance(JobRequest job) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Accept Job Request");
        builder.setMessage("Do you want to accept this job?\n\n" +
                "Job: " + job.getTitle() + "\n" +
                "Budget: " + job.getBudget());

        builder.setPositiveButton("Yes, Accept", (dialog, which) -> {
            // Here you would typically:
            // 1. Send acceptance to backend
            // 2. Create a booking
            // 3. Notify the client

            showAcceptanceConfirmation(job);
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }

    // Show confirmation after accepting
    private void showAcceptanceConfirmation(JobRequest job) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Job Accepted! 🎉");
        builder.setMessage("You have successfully accepted the job request.\n\n" +
                "Job: " + job.getTitle() + "\n\n" +
                "What would you like to do next?");

        builder.setPositiveButton("Contact Client", (dialog, which) -> {
            // Navigate to chat or booking screen
            Toast.makeText(this, "Opening chat with client...", Toast.LENGTH_SHORT).show();
            // Intent to ChatActivity
        });

        builder.setNeutralButton("View My Bookings", (dialog, which) -> {
            startActivity(new Intent(this, BookingsActivity.class));
        });

        builder.setNegativeButton("Done", (dialog, which) -> {
            Toast.makeText(this, "Job accepted successfully!", Toast.LENGTH_LONG).show();
        });

        builder.setCancelable(false);
        builder.show();
    }
}
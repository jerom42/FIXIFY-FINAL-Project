package com.example.fixify.ui.provider;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fixify.R;
import com.example.fixify.adapters.JobRequestAdapter;
import com.example.fixify.data.DummyData;
import com.example.fixify.models.JobRequest;
import com.example.fixify.models.User;
import com.example.fixify.ui.client.BookingsActivity;
import com.example.fixify.ui.client.BrowseServicesActivity;
import com.example.fixify.ui.client.ChatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class ProviderHomeActivity extends AppCompatActivity {

    private RecyclerView rvAvailableJobs;
    private RecyclerView rvMyActiveJobs;
    private JobRequestAdapter availableJobsAdapter;
    private JobRequestAdapter myJobsAdapter;
    private TextView tvWelcome;
    private TextView tvTotalEarnings;
    private TextView tvCompletedJobs;
    private TextView tvActiveJobs;

    private List<JobRequest> allJobs;
    private List<JobRequest> filteredJobs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_provider_home);

        // Initialize views
        tvWelcome = findViewById(R.id.tvWelcome);
        tvTotalEarnings = findViewById(R.id.tvTotalEarnings);
        tvCompletedJobs = findViewById(R.id.tvCompletedJobs);
        tvActiveJobs = findViewById(R.id.tvActiveJobs);
        EditText etSearch = findViewById(R.id.etSearch);
        rvAvailableJobs = findViewById(R.id.rvAvailableJobs);
        rvMyActiveJobs = findViewById(R.id.rvMyActiveJobs);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // Set welcome message
        User currentUser = DummyData.getCurrentUser();
        if (currentUser != null) {
            tvWelcome.setText("Welcome back, " + currentUser.getFirstName() + "!");
        }

        // Set statistics (dummy data)
        tvTotalEarnings.setText("₱12,500");
        tvCompletedJobs.setText("8");
        tvActiveJobs.setText("3");

        // Initialize job lists for search functionality
        allJobs = DummyData.getPublicJobRequests();
        filteredJobs = new ArrayList<>(allJobs);

        // Setup Available Jobs with search functionality
        setupAvailableJobs();

        // Setup My Active Jobs
        setupMyActiveJobs();

        // Search functionality
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterJobs(s.toString());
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
                startActivity(new Intent(this, ProviderBrowseServicesActivity.class));
                return true;
            } else if (itemId == R.id.nav_bookings) {
                startActivity(new Intent(this, BookingsActivity.class));
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(this, ProviderProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    private void setupAvailableJobs() {
        // Show top 5 available jobs initially, but allow search to filter all
        List<JobRequest> initialAvailableJobs = filteredJobs.subList(0, Math.min(5, filteredJobs.size()));

        availableJobsAdapter = new JobRequestAdapter(
                initialAvailableJobs,
                // On View Details Click
                job -> showJobDetailsDialog(job),
                // On Accept Job Click
                job -> handleJobAcceptance(job)
        );

        rvAvailableJobs.setLayoutManager(new LinearLayoutManager(this));
        rvAvailableJobs.setAdapter(availableJobsAdapter);
    }

    private void setupMyActiveJobs() {
        // Get jobs accepted by this provider (from DummyData or database)
        List<JobRequest> myJobs = DummyData.getMyAcceptedJobs(); // You'll need to add this

        // If no method exists, create dummy list
        if (myJobs == null || myJobs.isEmpty()) {
            myJobs = createDummyActiveJobs();
        }

        myJobsAdapter = new JobRequestAdapter(
                myJobs,
                // On View Details Click
                job -> showMyJobDetailsDialog(job),
                // On Accept - hide button for active jobs
                null  // No accept for already accepted jobs
        );

        rvMyActiveJobs.setLayoutManager(new LinearLayoutManager(this));
        rvMyActiveJobs.setAdapter(myJobsAdapter);
    }

    private List<JobRequest> createDummyActiveJobs() {
        // Create some dummy active jobs
        ArrayList<JobRequest> activeJobs = new ArrayList<>();

        JobRequest job1 = new JobRequest();
        job1.setId("active_1");
        job1.setTitle("Kitchen Sink Repair");
        job1.setDescription("Fix leaking kitchen sink");
        job1.setBudget("₱1,500");
        job1.setLocation("Makati City");
        job1.setPostedTime("Accepted 2 days ago");
        job1.setStatus("In Progress");
        activeJobs.add(job1);

        JobRequest job2 = new JobRequest();
        job2.setId("active_2");
        job2.setTitle("Bathroom Cleaning");
        job2.setDescription("Deep cleaning of 2 bathrooms");
        job2.setBudget("₱2,000");
        job2.setLocation("Quezon City");
        job2.setPostedTime("Accepted yesterday");
        job2.setStatus("Scheduled");
        activeJobs.add(job2);

        return activeJobs;
    }

    // Filter jobs based on search query
    private void filterJobs(String query) {
        filteredJobs.clear();

        if (query.isEmpty()) {
            filteredJobs.addAll(allJobs);
        } else {
            String lowerQuery = query.toLowerCase();
            for (JobRequest job : allJobs) {
                if (job.getTitle().toLowerCase().contains(lowerQuery) ||
                        job.getDescription().toLowerCase().contains(lowerQuery) ||
                        job.getLocation().toLowerCase().contains(lowerQuery)) {
                    filteredJobs.add(job);
                }
            }
        }

        // Update the available jobs adapter with filtered results
        List<JobRequest> displayJobs = filteredJobs.subList(0, Math.min(5, filteredJobs.size()));
        availableJobsAdapter.updateJobs(displayJobs);
        availableJobsAdapter.notifyDataSetChanged();
    }

    // Show job details for available jobs
    private void showJobDetailsDialog(JobRequest job) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(job.getTitle());

        StringBuilder message = new StringBuilder();
        message.append("Description: ").append(job.getDescription()).append("\n\n");
        message.append("Budget: ").append(job.getBudget()).append("\n");
        message.append("Location: ").append(job.getLocation()).append("\n");

        // Safely add category if it exists
        try {
            if (job.getCategory() != null && !job.getCategory().isEmpty()) {
                message.append("Category: ").append(job.getCategory()).append("\n");
            }
        } catch (Exception e) {
            // Category doesn't exist, skip
        }

        message.append("Posted: ").append(job.getPostedTime());

        builder.setMessage(message.toString());
        builder.setPositiveButton("Accept This Job", (dialog, which) -> {
            handleJobAcceptance(job);
        });
        builder.setNeutralButton("Contact Client", (dialog, which) -> {
            // Open chat with client
            Intent intent = new Intent(this, ChatActivity.class);
            intent.putExtra("clientId", job.getClientId());
            intent.putExtra("clientName", job.getClientName());
            startActivity(intent);
        });
        builder.setNegativeButton("Close", null);
        builder.show();
    }

    // Show details for my active jobs
    private void showMyJobDetailsDialog(JobRequest job) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(job.getTitle());

        String message = "Description: " + job.getDescription() + "\n\n" +
                "Budget: " + job.getBudget() + "\n" +
                "Location: " + job.getLocation() + "\n" +
                "Status: " + job.getStatus();

        builder.setMessage(message);
        builder.setPositiveButton("Contact Client", (dialog, which) -> {
            Toast.makeText(this, "Opening chat...", Toast.LENGTH_SHORT).show();
        });
        builder.setNeutralButton("Mark Complete", (dialog, which) -> {
            showCompleteJobDialog(job);
        });
        builder.setNegativeButton("Close", null);
        builder.show();
    }

    // Handle job acceptance
    private void handleJobAcceptance(JobRequest job) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Accept Job Request?");
        builder.setMessage("Do you want to accept this job?\n\n" +
                "Job: " + job.getTitle() + "\n" +
                "Budget: " + job.getBudget() + "\n" +
                "Location: " + job.getLocation() + "\n\n" +
                "Once accepted, the client will be notified and you can coordinate the details.");

        builder.setPositiveButton("Yes, Accept", (dialog, which) -> {
            // Process acceptance
            acceptJob(job);
        });

        builder.setNegativeButton("Not Now", null);
        builder.show();
    }

    private void acceptJob(JobRequest job) {


        // For now, simulate acceptance
        Toast.makeText(this, "Job accepted successfully! 🎉", Toast.LENGTH_LONG).show();

        // Show success dialog with options
        showAcceptSuccessDialog(job);
    }

    private void showAcceptSuccessDialog(JobRequest job) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Job Accepted! 🎉");
        builder.setMessage("You have successfully accepted the job request.\n\n" +
                "Job: " + job.getTitle() + "\n" +
                "Budget: " + job.getBudget() + "\n\n" +
                "The client has been notified. What would you like to do next?");

        builder.setPositiveButton("Contact Client", (dialog, which) -> {
            Intent intent = new Intent(this, ChatActivity.class);
            intent.putExtra("jobId", job.getId());
            startActivity(intent);
        });

        builder.setNeutralButton("View My Jobs", (dialog, which) -> {
            // Refresh my jobs list
            setupMyActiveJobs();
            Toast.makeText(this, "Job added to your active jobs", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Done", (dialog, which) -> {
            // Just close
        });

        builder.setCancelable(false);
        builder.show();
    }

    private void showCompleteJobDialog(JobRequest job) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Mark Job as Complete?");
        builder.setMessage("Is this job completed?\n\n" +
                job.getTitle() + "\n\n" +
                "The client will be asked to confirm completion and leave a review.");

        builder.setPositiveButton("Yes, Complete", (dialog, which) -> {
            Toast.makeText(this, "Job marked as complete! Waiting for client confirmation.",
                    Toast.LENGTH_LONG).show();
            // Update job status
            job.setStatus("Completed");
            setupMyActiveJobs(); // Refresh list
        });

        builder.setNegativeButton("Cancel", null);
        builder.show();
    }
}
package com.example.fixify.ui.client;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fixify.R;
import com.example.fixify.models.JobRequest;

public class JobDetailsActivity extends AppCompatActivity {

    private JobRequest jobRequest;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_job_details);

        // Get job data from intent
        Intent intent = getIntent();
        String jobId = intent.getStringExtra("jobId");
        String title = intent.getStringExtra("title");
        String description = intent.getStringExtra("description");
        String budget = intent.getStringExtra("budget");
        String location = intent.getStringExtra("location");
        String category = intent.getStringExtra("category");
        String postedTime = intent.getStringExtra("postedTime");
        String clientName = intent.getStringExtra("clientName");

        // Initialize views
        ImageButton btnBack = findViewById(R.id.btnBack);
        TextView tvTitle = findViewById(R.id.tvTitle);
        TextView tvDescription = findViewById(R.id.tvDescription);
        TextView tvBudget = findViewById(R.id.tvBudget);
        TextView tvLocation = findViewById(R.id.tvLocation);
        TextView tvCategory = findViewById(R.id.tvCategory);
        TextView tvPostedTime = findViewById(R.id.tvPostedTime);
        TextView tvClientName = findViewById(R.id.tvClientName);
        Button btnAcceptJob = findViewById(R.id.btnAcceptJob);
        Button btnContactClient = findViewById(R.id.btnContactClient);

        // Set data
        tvTitle.setText(title != null ? title : "Job Request");
        tvDescription.setText(description != null ? description : "No description provided");
        tvBudget.setText(budget != null ? "💰 " + budget : "Budget: Not specified");
        tvLocation.setText(location != null ? "📍 " + location : "Location: Not specified");
        tvCategory.setText(category != null ? "Category: " + category : "");
        tvPostedTime.setText(postedTime != null ? "Posted: " + postedTime : "");
        tvClientName.setText(clientName != null ? "Client: " + clientName : "Client: Anonymous");

        // Back button
        btnBack.setOnClickListener(v -> finish());

        // Accept Job button
        btnAcceptJob.setOnClickListener(v -> showAcceptDialog());

        // Contact Client button
        btnContactClient.setOnClickListener(v -> {
            // Navigate to chat
            Toast.makeText(this, "Opening chat...", Toast.LENGTH_SHORT).show();
            // Intent to ChatActivity
        });
    }

    private void showAcceptDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Accept This Job?");
        builder.setMessage("Are you sure you want to accept this job request?\n\n" +
                "Once accepted, the client will be notified and you can discuss the details.");

        builder.setPositiveButton("Yes, Accept", (dialog, which) -> {
            // Process acceptance
            acceptJob();
        });

        builder.setNegativeButton("Not Yet", null);
        builder.show();
    }

    private void acceptJob() {
        // Here you would typically:
        // 1. Call API to accept job
        // 2. Create booking entry
        // 3. Send notification to client

        Toast.makeText(this, "Job accepted successfully! 🎉", Toast.LENGTH_LONG).show();

        // Show confirmation dialog
        showSuccessDialog();
    }

    private void showSuccessDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Success! 🎉");
        builder.setMessage("You have accepted this job request.\n\n" +
                "The client has been notified. You can now coordinate the details.");

        builder.setPositiveButton("View My Jobs", (dialog, which) -> {
            startActivity(new Intent(this, BookingsActivity.class));
            finish();
        });

        builder.setNeutralButton("Contact Client", (dialog, which) -> {
            // Open chat
            Toast.makeText(this, "Opening chat...", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Done", (dialog, which) -> {
            finish();
        });

        builder.setCancelable(false);
        builder.show();
    }
}
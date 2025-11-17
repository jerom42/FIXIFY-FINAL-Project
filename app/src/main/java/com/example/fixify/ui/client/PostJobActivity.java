package com.example.fixify.ui.client;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.fixify.R;
import com.example.fixify.data.DummyData;
import com.example.fixify.models.JobRequest;
import com.google.android.material.button.MaterialButton;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class PostJobActivity extends AppCompatActivity {
    private EditText etJobTitle, etJobDescription, etBudget, etJobLocation;
    private AutoCompleteTextView acServiceCategory;
    private MaterialButton btnPostJob;
    private ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_post_job);

        // Initialize views
        btnBack = findViewById(R.id.btnBack);
        etJobTitle = findViewById(R.id.etJobTitle);
        etJobDescription = findViewById(R.id.etJobDescription);
        acServiceCategory = findViewById(R.id.acServiceCategory);
        etBudget = findViewById(R.id.etBudget);
        etJobLocation = findViewById(R.id.etJobLocation);
        btnPostJob = findViewById(R.id.btnPostJob);

        // Setup service category dropdown
        String[] categories = {
                "Plumbing",
                "Electrical",
                "Carpentry",
                "Painting",
                "Cleaning",
                "Aircon Repair",
                "Appliance Repair",
                "Gardening",
                "Moving Services",
                "General Repair"
        };
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_dropdown_item_1line,
                categories
        );
        acServiceCategory.setAdapter(adapter);

        // Back button
        btnBack.setOnClickListener(v -> finish());

        // Post job button
        btnPostJob.setOnClickListener(v -> {
            if (validateInputs()) {
                postJob();
            }
        });
    }

    private boolean validateInputs() {
        String title = etJobTitle.getText().toString().trim();
        String description = etJobDescription.getText().toString().trim();
        String category = acServiceCategory.getText().toString().trim();
        String budget = etBudget.getText().toString().trim();
        String location = etJobLocation.getText().toString().trim();

        if (title.isEmpty()) {
            etJobTitle.setError("Job title is required");
            etJobTitle.requestFocus();
            return false;
        }

        if (description.isEmpty()) {
            etJobDescription.setError("Job description is required");
            etJobDescription.requestFocus();
            return false;
        }

        if (category.isEmpty()) {
            acServiceCategory.setError("Service category is required");
            acServiceCategory.requestFocus();
            return false;
        }

        if (budget.isEmpty()) {
            etBudget.setError("Budget is required");
            etBudget.requestFocus();
            return false;
        }

        if (location.isEmpty()) {
            etJobLocation.setError("Location is required");
            etJobLocation.requestFocus();
            return false;
        }

        return true;
    }

    private void postJob() {
        String title = etJobTitle.getText().toString().trim();
        String description = etJobDescription.getText().toString().trim();
        String budget = etBudget.getText().toString().trim();
        String location = etJobLocation.getText().toString().trim();

        // Add $ sign if not present
        if (!budget.startsWith("$")) {
            budget = "$" + budget;
        }

        // Get current timestamp
        String timestamp = new SimpleDateFormat("h:mm a", Locale.getDefault()).format(new Date());

        // Create new job request
        JobRequest newJob = new JobRequest(
                "job_" + System.currentTimeMillis(),
                title,
                description,
                "Pending",
                budget,
                location,
                "Just now"
        );

        // In a real app, you would save this to your database
        // For now, we'll add it to DummyData
        DummyData.getJobRequests().add(0, newJob); // Add at the beginning

        Toast.makeText(this, "Job posted successfully! Providers will be notified.", Toast.LENGTH_LONG).show();
        finish();
    }
}
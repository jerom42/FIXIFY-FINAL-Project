package com.example.fixify.ui.provider;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.List;

// FIXED: Added missing import
import com.example.fixify.R;

public class CreateJobRequestActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_job_request);
        EditText etJobTitle = findViewById(R.id.etJobTitle);
        EditText etJobDescription = findViewById(R.id.etJobDescription);
        Spinner spinnerCategory = findViewById(R.id.spinnerCategory);
        EditText etBudget = findViewById(R.id.etBudget);
        EditText etLocation = findViewById(R.id.etLocation);
        EditText etPreferredDate = findViewById(R.id.etPreferredDate);
        Button btnPostJob = findViewById(R.id.btnPostJob);

        // Setup spinner with categories
        List<String> categories = new ArrayList<>();
        categories.add("Plumbing");
        categories.add("Electrical");
        categories.add("Tutoring");
        categories.add("Cleaning");
        categories.add("Carpentry");
        categories.add("Gardening");

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        btnPostJob.setOnClickListener(v -> {
            String title = etJobTitle.getText().toString().trim();
            String description = etJobDescription.getText().toString().trim();
            String category = spinnerCategory.getSelectedItem().toString();
            String budget = etBudget.getText().toString().trim();
            String location = etLocation.getText().toString().trim();
            String preferredDate = etPreferredDate.getText().toString().trim();

            if (title.isEmpty() || description.isEmpty() || budget.isEmpty()) {
                Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            // job request logic
            Toast.makeText(this, "Job request posted successfully!", Toast.LENGTH_SHORT).show();
            finish();
        });

        // Setup date picker for preferred date
        etPreferredDate.setOnClickListener(v -> {
            //date picker dialog
            Toast.makeText(this, "Open date picker", Toast.LENGTH_SHORT).show();
        });
    }
}
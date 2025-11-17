package com.example.fixify.ui.provider;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.fixify.R;
import com.example.fixify.adapters.JobRequestAdapter;
import com.example.fixify.data.DummyData;
import com.example.fixify.models.JobRequest;
import com.example.fixify.ui.client.BookingsActivity;
import com.example.fixify.ui.client.BrowseServicesActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;

public class ProviderHomeActivity extends AppCompatActivity {
    private RecyclerView rvAvailableJobs;
    private JobRequestAdapter jobAdapter;
    private List<JobRequest> allJobs;
    private List<JobRequest> filteredJobs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_provider_home);

        EditText etSearch = findViewById(R.id.etSearch);
        rvAvailableJobs = findViewById(R.id.rvAvailableJobs);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // Initialize job lists
        allJobs = DummyData.getJobRequests();
        filteredJobs = new ArrayList<>(allJobs);

        // Setup RecyclerView
        rvAvailableJobs.setLayoutManager(new LinearLayoutManager(this));
        jobAdapter = new JobRequestAdapter(filteredJobs, job -> {
            // Handle job click - show details
            //  this will n avigate to job details screen
        });
        rvAvailableJobs.setAdapter(jobAdapter);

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
                startActivity(new Intent(this, BrowseServicesActivity.class));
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


      //Filter jobs based on search query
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

        jobAdapter.notifyDataSetChanged();
    }
}
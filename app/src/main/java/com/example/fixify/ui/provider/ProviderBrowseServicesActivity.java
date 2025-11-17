package com.example.fixify.ui.provider;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.fixify.R;
import com.example.fixify.adapters.ProviderAdapter;
import com.example.fixify.data.DummyData;
import com.example.fixify.models.User;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import java.util.ArrayList;
import java.util.List;

public class ProviderBrowseServicesActivity extends AppCompatActivity {
    private RecyclerView rvProviders;
    private ProviderAdapter providerAdapter;
    private List<User> allProviders;
    private List<User> filteredProviders;

    // Filter variables
    private String selectedService = "All Services";
    private String selectedLocation = "All Locations";
    private String selectedRating = "4+ Stars";
    private String searchQuery = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_browse_services); // Use the same layout

        ChipGroup chipGroupServices = findViewById(R.id.chipGroupServices);
        ChipGroup chipGroupLocations = findViewById(R.id.chipGroupLocations);
        ChipGroup chipGroupRatings = findViewById(R.id.chipGroupRatings);
        EditText etSearch = findViewById(R.id.etSearch);
        rvProviders = findViewById(R.id.rvProviders);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // Initialize providers
        allProviders = DummyData.getProviders();
        filteredProviders = new ArrayList<>(allProviders);

        rvProviders.setLayoutManager(new GridLayoutManager(this, 2));

        providerAdapter = new ProviderAdapter(filteredProviders, provider -> {
            Intent intent = new Intent(ProviderBrowseServicesActivity.this, ProviderDetailsActivity.class);
            intent.putExtra("providerId", provider.getUserId());
            startActivity(intent);
        });

        rvProviders.setAdapter(providerAdapter);

        // SEARCH FUNCTIONALITY
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                searchQuery = s.toString().toLowerCase().trim();
                applyFilters();
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        // SERVICE FILTERS
        chipGroupServices.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                selectedService = "All Services";
            } else {
                Chip chip = group.findViewById(checkedIds.get(0));
                selectedService = chip.getText().toString();
            }
            applyFilters();
        });

        // LOCATION FILTERS
        chipGroupLocations.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                selectedLocation = "All Locations";
            } else {
                Chip chip = group.findViewById(checkedIds.get(0));
                selectedLocation = chip.getText().toString();
            }
            applyFilters();
        });

        // RATING FILTERS
        chipGroupRatings.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) {
                selectedRating = "4+ Stars";
            } else {
                Chip chip = group.findViewById(checkedIds.get(0));
                selectedRating = chip.getText().toString();
            }
            applyFilters();
        });

        bottomNav.setSelectedItemId(R.id.nav_browse);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.nav_home) {
                startActivity(new Intent(ProviderBrowseServicesActivity.this, ProviderHomeActivity.class));
                finish();
                return true;
            } else if (itemId == R.id.nav_browse) {
                return true;
            } else if (itemId == R.id.nav_bookings) {
                startActivity(new Intent(ProviderBrowseServicesActivity.this, ProviderBookingsActivity.class));
                finish();
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(ProviderBrowseServicesActivity.this, ProviderProfileActivity.class));
                finish();
                return true;
            }
            return false;
        });
    }

    private void applyFilters() {
        filteredProviders.clear();

        for (User provider : allProviders) {
            if (matchesSearch(provider) && matchesService(provider) &&
                    matchesLocation(provider) && matchesRating(provider)) {
                filteredProviders.add(provider);
            }
        }

        providerAdapter.updateData(filteredProviders);
    }

    private boolean matchesSearch(User provider) {
        if (searchQuery.isEmpty()) return true;

        String providerName = (provider.getFirstName() + " " + provider.getLastName()).toLowerCase();
        String providerServices = provider.getServices() != null ?
                String.join(" ", provider.getServices()).toLowerCase() : "";
        String providerLocation = provider.getLocation() != null ?
                provider.getLocation().toLowerCase() : "";

        return providerName.contains(searchQuery) ||
                providerServices.contains(searchQuery) ||
                providerLocation.contains(searchQuery);
    }

    private boolean matchesService(User provider) {
        if (selectedService.equals("All Services")) return true;

        List<String> services = provider.getServices();
        if (services == null) return false;

        String selectedServiceLower = selectedService.toLowerCase();
        for (String service : services) {
            if (service.toLowerCase().contains(selectedServiceLower) ||
                    selectedServiceLower.contains(service.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    private boolean matchesLocation(User provider) {
        if (selectedLocation.equals("All Locations")) return true;
        if (provider.getLocation() == null) return false;

        String providerLocation = provider.getLocation().toLowerCase();
        String selectedLocationLower = selectedLocation.toLowerCase();

        return providerLocation.contains(selectedLocationLower) ||
                selectedLocationLower.contains(providerLocation);
    }

    private boolean matchesRating(User provider) {
        switch (selectedRating) {
            case "4+ Stars":
                return true;
            case "5 Stars Or":
                return true;
            default:
                return true;
        }
    }
}
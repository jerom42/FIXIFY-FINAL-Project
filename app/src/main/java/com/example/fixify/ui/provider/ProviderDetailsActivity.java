package com.example.fixify.ui.provider;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.fixify.R;
import com.example.fixify.adapters.PortfolioAdapter;
import com.example.fixify.adapters.ReviewAdapter;
import com.example.fixify.data.DummyData;
import com.example.fixify.models.PortfolioItem;
import com.example.fixify.models.Review;
import com.example.fixify.models.User;
import com.example.fixify.ui.client.ChatActivity;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;

import java.util.ArrayList;
import java.util.List;

public class ProviderDetailsActivity extends AppCompatActivity {

    private ImageView ivProfile;
    private TextView tvName, tvService, tvRating, tvDescription, tvHourlyRate, tvAvailability;
    private ChipGroup chipGroupSkills;
    private RecyclerView rvPortfolio, rvReviews;
    private Button btnMessage, btnViewSchedule;
    private ImageButton btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_provider_details);

        try {
            initViews();

            String providerId = getIntent().getStringExtra("providerId");
            int position = getIntent().getIntExtra("providerPosition", -1);

            User provider = null;

            if (providerId != null) {
                provider = DummyData.getProviderById(providerId);
            }

            if (provider == null && position != -1) {
                List<User> allProviders = DummyData.getProviders();
                if (position >= 0 && position < allProviders.size()) {
                    provider = allProviders.get(position);
                }
            }

            if (provider == null) {
                Toast.makeText(this, "Provider information not available", Toast.LENGTH_SHORT).show();
                finish();
                return;
            }

            setupUI(provider);

        } catch (Exception e) {
            Log.e("ProviderDetails", "Error: " + e.getMessage(), e);
            Toast.makeText(this, "Error loading provider details", Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void initViews() {
        ivProfile = findViewById(R.id.ivProfile);
        tvName = findViewById(R.id.tvName);
        tvService = findViewById(R.id.tvService);
        tvRating = findViewById(R.id.tvRating);
        tvDescription = findViewById(R.id.tvDescription);
        tvHourlyRate = findViewById(R.id.tvHourlyRate);
        tvAvailability = findViewById(R.id.tvAvailability);
        chipGroupSkills = findViewById(R.id.chipGroupSkills);
        rvPortfolio = findViewById(R.id.rvPortfolio);
        rvReviews = findViewById(R.id.rvReviews);
        btnMessage = findViewById(R.id.btnMessage);
        btnViewSchedule = findViewById(R.id.btnViewSchedule);
        btnBack = findViewById(R.id.btnBack);
    }

    private void setupUI(User provider) {
        String fullName = provider.getFirstName() + " " + provider.getLastName();
        tvName.setText(fullName);

        // Profile image
        switch (fullName) {
            case "Franz Bin Laden": ivProfile.setImageResource(R.drawable.franz); break;
            case "Carlo Stalin": ivProfile.setImageResource(R.drawable.carlo); break;
            case "Robb Amin": ivProfile.setImageResource(R.drawable.robb); break;
            case "James Jung-il": ivProfile.setImageResource(R.drawable.james); break;
            case "David Heidler": ivProfile.setImageResource(R.drawable.david); break;
            case "Jerome Akhundzada": ivProfile.setImageResource(R.drawable.jerome); break;
            default: ivProfile.setImageResource(R.drawable.ic_profile);
        }

        List<String> services = provider.getServices();
        String primaryService = (services != null && !services.isEmpty()) ? services.get(0) : "General Services";
        tvService.setText(primaryService);
        tvRating.setText("4.5 ⭐ (25 Total)");

        String location = provider.getLocation() != null ? provider.getLocation() : "the area";
        tvDescription.setText("Professional " + primaryService + " provider serving " + location + ".");
        tvHourlyRate.setText("$" + getHourlyRate(primaryService) + ".00");
        tvAvailability.setText("Available Now");

        chipGroupSkills.removeAllViews();
        if (services != null) {
            for (String skill : services) {
                Chip chip = new Chip(this);
                chip.setText(skill);
                chip.setClickable(false);
                chip.setChipBackgroundColorResource(android.R.color.holo_blue_light);
                chip.setTextColor(getResources().getColor(android.R.color.white));
                chipGroupSkills.addView(chip);
            }
        }

        // Portfolio
        rvPortfolio.setLayoutManager(new GridLayoutManager(this, 2));
        List<PortfolioItem> portfolioItems = DummyData.getPortfolioItemsForProvider(provider.getUserId());
        List<String> titles = new ArrayList<>();
        if (portfolioItems != null) {
            for (PortfolioItem p : portfolioItems) titles.add(p.getTitle());
        }
        rvPortfolio.setAdapter(new PortfolioAdapter(titles, provider.getUserId()));

        // Reviews
        rvReviews.setLayoutManager(new LinearLayoutManager(this));
        List<Review> reviews = DummyData.getReviews();
        rvReviews.setAdapter(new ReviewAdapter(reviews));

        btnBack.setOnClickListener(v -> finish());

        btnMessage.setOnClickListener(v -> {
            Intent intent = new Intent(ProviderDetailsActivity.this, ChatActivity.class);
            intent.putExtra("providerId", provider.getUserId());
            intent.putExtra("providerName", fullName);
            startActivity(intent);
        });

        btnViewSchedule.setOnClickListener(v -> {
            Intent intent = new Intent(ProviderDetailsActivity.this, BookingRequestActivity.class);
            intent.putExtra("providerId", provider.getUserId());
            startActivity(intent);
        });
    }

    private int getHourlyRate(String service) {
        if (service == null) return 35;
        switch (service.toLowerCase()) {
            case "plumbing": return 45;
            case "electrical": return 50;
            case "aircon": return 55;
            case "dance": return 40;
            case "carpentry": return 48;
            case "painting": return 42;
            default: return 35;
        }
    }
}

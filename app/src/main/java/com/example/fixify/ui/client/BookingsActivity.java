package com.example.fixify.ui.client;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.fixify.R;
import com.example.fixify.adapters.BookingAdapter;
import com.example.fixify.adapters.MessageHistoryAdapter;
import com.example.fixify.data.DummyData;
import com.example.fixify.models.MessageThread;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;

public class BookingsActivity extends AppCompatActivity {

    private RecyclerView rvBookings;
    private TabLayout tabLayout;
    private BookingAdapter bookingAdapter;
    private MessageHistoryAdapter messageAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bookings);

        rvBookings = findViewById(R.id.rvBookings);
        tabLayout = findViewById(R.id.tabLayout);
        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // Setup RecyclerView
        rvBookings.setLayoutManager(new LinearLayoutManager(this));

        // Initialize adapters
        bookingAdapter = new BookingAdapter(
                DummyData.getClientBookings(),
                booking -> {
                    // Handle booking click - you can add BookingDetailsActivity here
                }
        );

        messageAdapter = new MessageHistoryAdapter(
                getMessageThreads(),
                thread -> {
                    // Open chat with provider
                    Intent intent = new Intent(BookingsActivity.this, ChatActivity.class);
                    intent.putExtra("providerId", thread.getProviderId());
                    intent.putExtra("providerName", thread.getProviderName());
                    startActivity(intent);
                }
        );

        // Show bookings by default
        rvBookings.setAdapter(bookingAdapter);

        // Tab selection listener
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                if (tab.getPosition() == 0) {
                    // Bookings tab selected
                    rvBookings.setAdapter(bookingAdapter);
                } else if (tab.getPosition() == 1) {
                    // Messages tab selected
                    rvBookings.setAdapter(messageAdapter);
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });

        // Bottom Navigation
        bottomNav.setSelectedItemId(R.id.nav_bookings);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                Intent intent = new Intent(this, ClientHomeActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                return true;
            } else if (itemId == R.id.nav_browse) {
                startActivity(new Intent(this, BrowseServicesActivity.class));
                return true;
            } else if (itemId == R.id.nav_bookings) {
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(this, ClientProfileActivity.class));
                return true;
            }
            return false;
        });
    }

    /**
     * Create message threads for the Messages tab
     */
    private List<MessageThread> getMessageThreads() {
        List<MessageThread> threads = new ArrayList<>();

        threads.add(new MessageThread(
                "provider_1",
                "Franz Bin Laden",
                "Perfect! I'll be there. See you tomorrow!",
                "2025-10-30 10:05 AM",
                false,
                4
        ));

        threads.add(new MessageThread(
                "provider_2",
                "Carlo Stalin",
                "Got it! I'll arrive at 2 PM tomorrow.",
                "2025-10-30 2:25 PM",
                false,
                4
        ));

        threads.add(new MessageThread(
                "provider_3",
                "Robb Amin",
                "Yes, still good! See you at 9 AM.",
                "2025-10-31 9:15 AM",
                false,
                2
        ));

        threads.add(new MessageThread(
                "provider_4",
                "James Jung-il",
                "I can start on Monday. Does that work?",
                "2025-10-29 3:30 PM",
                true,
                1
        ));

        threads.add(new MessageThread(
                "provider_5",
                "David Heidler",
                "Thanks for considering me for the job!",
                "2025-10-28 11:00 AM",
                true,
                1
        ));

        threads.add(new MessageThread(
                "provider_6",
                "Jerome Akhundzada",
                "Hihi",
                "2025-10-28 11:00 AM",
                true,
                1
        ));

        return threads;
    }
}
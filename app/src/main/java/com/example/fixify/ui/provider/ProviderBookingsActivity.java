package com.example.fixify.ui.provider;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.fixify.R;
import com.example.fixify.adapters.BookingAdapter;
import com.example.fixify.adapters.MessageHistoryAdapter;
import com.example.fixify.data.DummyData;
import com.example.fixify.models.Booking;
import com.example.fixify.models.MessageThread;
import com.example.fixify.ui.client.ChatActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;

public class ProviderBookingsActivity extends AppCompatActivity {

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

        // Initialize adapters with provider-specific data
        bookingAdapter = new BookingAdapter(
                getProviderBookings(),
                booking -> {
                    // Handle booking click for provider - show booking details
                    showBookingDetails(booking);
                }
        );

        messageAdapter = new MessageHistoryAdapter(
                getProviderMessageThreads(),
                thread -> {
                    // Open chat with client
                    Intent intent = new Intent(ProviderBookingsActivity.this, ChatActivity.class);
                    intent.putExtra("clientId", thread.getProviderId()); // Using providerId field for clientId
                    intent.putExtra("clientName", thread.getProviderName()); // Using providerName for clientName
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

        // Bottom Navigation - Provider specific
        bottomNav.setSelectedItemId(R.id.nav_bookings);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                Intent intent = new Intent(this, ProviderHomeActivity.class);
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
                return true;
            } else if (itemId == R.id.nav_browse) {
                startActivity(new Intent(this, ProviderBrowseServicesActivity.class));
                finish();
                return true;
            } else if (itemId == R.id.nav_bookings) {
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(this, ProviderProfileActivity.class));
                finish();
                return true;
            }
            return false;
        });
    }

    /**
     * Get provider-specific bookings (jobs they've accepted)
     */
    private List<Booking> getProviderBookings() {
        return DummyData.getProviderBookings();
    }

    /**
     * Create message threads for providers (conversations with clients)
     */
    private List<MessageThread> getProviderMessageThreads() {
        List<MessageThread> threads = new ArrayList<>();

        threads.add(new MessageThread(
                "client_1",
                "Maria Santos",
                "Thank you for accepting my job! When can you start?",
                "2025-10-30 10:05 AM",
                false,
                2
        ));

        threads.add(new MessageThread(
                "client_2",
                "Juan Dela Cruz",
                "Looking forward to your service tomorrow!",
                "2025-10-30 2:25 PM",
                false,
                1
        ));

        threads.add(new MessageThread(
                "client_3",
                "Anna Reyes",
                "The painting looks amazing, thank you!",
                "2025-10-31 9:15 AM",
                false,
                0
        ));

        threads.add(new MessageThread(
                "client_4",
                "Pedro Garcia",
                "Can we reschedule to next week?",
                "2025-10-29 3:30 PM",
                true,
                1
        ));

        threads.add(new MessageThread(
                "client_5",
                "Lisa Tan",
                "Do you offer warranty for the repair?",
                "2025-10-28 11:00 AM",
                true,
                3
        ));

        threads.add(new MessageThread(
                "client_6",
                "Michael Lim",
                "Hi, I need help with electrical wiring",
                "2025-10-28 11:00 AM",
                true,
                1
        ));

        return threads;
    }

    /**
     * Show booking details for provider
     */
    /**
     * Show booking details for provider
     */
    private void showBookingDetails(Booking booking) {
        StringBuilder message = new StringBuilder();

        // Use the actual field names from your Kotlin data class
        try {
            message.append("Service: ").append(booking.getService()).append("\n");
        } catch (Exception e) {
            message.append("Service: N/A\n");
        }

        try {
            message.append("Status: ").append(booking.getStatus()).append("\n");
        } catch (Exception e) {
            message.append("Status: N/A\n");
        }

        try {
            message.append("Date: ").append(booking.getDate()).append("\n");
        } catch (Exception e) {
            message.append("Date: N/A\n");
        }

        try {
            message.append("Time: ").append(booking.getTime()).append("\n");
        } catch (Exception e) {
            message.append("Time: N/A\n");
        }

        try {
            message.append("Provider: ").append(booking.getProviderName()).append("\n");
        } catch (Exception e) {
            message.append("Provider: N/A\n");
        }

        try {
            message.append("Notes: ").append(booking.getNotes() != null ? booking.getNotes() : "No notes").append("\n");
        } catch (Exception e) {
            message.append("Notes: N/A\n");
        }

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setTitle("Booking Details")
                .setMessage(message.toString())
                .setPositiveButton("OK", null)
                .show();
    }
}
package com.example.fixify.ui.client;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.fixify.R;
import com.example.fixify.adapters.MessageHistoryAdapter;
import com.example.fixify.models.MessageThread;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import java.util.ArrayList;
import java.util.List;

public class MessagesActivity extends AppCompatActivity {
    private RecyclerView rvMessages;
    private MessageHistoryAdapter messageAdapter;
    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_messages);

        rvMessages = findViewById(R.id.rvMessages);
        bottomNav = findViewById(R.id.bottomNav);

        // Setup RecyclerView
        rvMessages.setLayoutManager(new LinearLayoutManager(this));

        // Get message threads (conversations grouped by provider)
        List<MessageThread> messageThreads = getMessageThreads();

        messageAdapter = new MessageHistoryAdapter(messageThreads, thread -> {
            // Open chat with this provider
            Intent intent = new Intent(MessagesActivity.this, ChatActivity.class);
            intent.putExtra("providerId", thread.getProviderId());
            intent.putExtra("providerName", thread.getProviderName());
            startActivity(intent);
        });
        rvMessages.setAdapter(messageAdapter);

        // Bottom Navigation
        bottomNav.setSelectedItemId(R.id.nav_bookings);
        bottomNav.setOnItemSelectedListener(item -> {
            int itemId = item.getItemId();

            if (itemId == R.id.nav_home) {
                startActivity(new Intent(this, ClientHomeActivity.class));
                overridePendingTransition(0, 0);
                return true;
            } else if (itemId == R.id.nav_browse) {
                startActivity(new Intent(this, BrowseServicesActivity.class));
                overridePendingTransition(0, 0);
                return true;
            } else if (itemId == R.id.nav_bookings) {
                return true;
            } else if (itemId == R.id.nav_profile) {
                startActivity(new Intent(this, ClientProfileActivity.class));
                overridePendingTransition(0, 0);
                return true;
            }
            return false;
        });
    }

    /**
     * Group messages by provider to create conversation threads
     */
    private List<MessageThread> getMessageThreads() {
        List<MessageThread> threads = new ArrayList<>();

        // Group messages from DummyData by provider
        // For demo purposes, creating threads from providers who have messages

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
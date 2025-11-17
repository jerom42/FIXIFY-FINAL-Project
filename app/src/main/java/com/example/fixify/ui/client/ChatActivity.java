// REPLACE: app/src/main/java/com/example/fixify/ui/client/ChatActivity.java
package com.example.fixify.ui.client;

import android.os.Bundle;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.fixify.R;
import com.example.fixify.adapters.ChatAdapter;
import com.example.fixify.models.ChatMessage;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ChatActivity extends AppCompatActivity {
    private RecyclerView rvChat;
    private ChatAdapter chatAdapter;
    private List<ChatMessage> messages;
    private EditText etMessage;
    private ImageButton btnSend;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        // Get provider name from intent
        String providerName = getIntent().getStringExtra("providerName");
        if (providerName == null) providerName = "Provider";

        // Initialize views
        TextView tvProviderName = findViewById(R.id.tvProviderName);
        ImageButton btnBack = findViewById(R.id.btnBack);
        rvChat = findViewById(R.id.rvChat);
        etMessage = findViewById(R.id.etMessage);
        btnSend = findViewById(R.id.btnSend);

        tvProviderName.setText("Chat with " + providerName);

        // Initialize messages list with some dummy messages
        messages = new ArrayList<>();
        messages.add(new ChatMessage(
                "1", "provider_1",
                "Hi! How can I help you today?",
                getCurrentTime(),
                false
        ));
        messages.add(new ChatMessage(
                "2", "user_1",
                "I need help with plumbing",
                getCurrentTime(),
                true
        ));
        messages.add(new ChatMessage(
                "3", "provider_1",
                "Sure, I can help with that. What's the issue?",
                getCurrentTime(),
                false
        ));

        // Setup RecyclerView
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager.setStackFromEnd(true); // Start from bottom
        rvChat.setLayoutManager(layoutManager);
        chatAdapter = new ChatAdapter(messages);
        rvChat.setAdapter(chatAdapter);

        // Scroll to bottom
        if (messages.size() > 0) {
            rvChat.scrollToPosition(messages.size() - 1);
        }

        // Back button
        btnBack.setOnClickListener(v -> finish());

        // Send button click
        btnSend.setOnClickListener(v -> sendMessage());

        // Send on Enter key press
        etMessage.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEND ||
                    (event != null && event.getKeyCode() == KeyEvent.KEYCODE_ENTER &&
                            event.getAction() == KeyEvent.ACTION_DOWN)) {
                sendMessage();
                return true;
            }
            return false;
        });
    }

    /**
     * Send a message
     */
    private void sendMessage() {
        String messageText = etMessage.getText().toString().trim();

        if (messageText.isEmpty()) {
            return; // Don't send empty messages
        }

        // Create new message from user
        ChatMessage newMessage = new ChatMessage(
                String.valueOf(messages.size() + 1),
                "user_1",
                messageText,
                getCurrentTime(),
                true  // Sent by current user
        );

        // Add to list
        messages.add(newMessage);

        // Notify adapter that item was inserted
        chatAdapter.notifyItemInserted(messages.size() - 1);

        // Scroll to bottom
        rvChat.smoothScrollToPosition(messages.size() - 1);

        // Clear input field
        etMessage.setText("");

        // Simulate provider response after 1.5 seconds
        rvChat.postDelayed(() -> {
            // Create automated response
            String[] responses = {
                    "Got it! I'll check my schedule.",
                    "I can help you with that!",
                    "Let me get back to you soon.",
                    "That sounds good. What time works for you?",
                    "Sure, I'm available this week."
            };

            int randomIndex = (int) (Math.random() * responses.length);

            ChatMessage response = new ChatMessage(
                    String.valueOf(messages.size() + 1),
                    "provider_1",
                    responses[randomIndex],
                    getCurrentTime(),
                    false  // Sent by provider
            );

            messages.add(response);
            chatAdapter.notifyItemInserted(messages.size() - 1);
            rvChat.smoothScrollToPosition(messages.size() - 1);
        }, 1500);
    }

    /**
     * Get current time formatted as string
     */
    private String getCurrentTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("hh:mm a", Locale.getDefault());
        return sdf.format(new Date());
    }
}
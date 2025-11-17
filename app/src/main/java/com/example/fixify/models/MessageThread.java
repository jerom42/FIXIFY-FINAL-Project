package com.example.fixify.models;

public class MessageThread {
    private String providerId;
    private String providerName;
    private String lastMessage;
    private String timestamp;
    private boolean hasUnread;
    private int messageCount;

    public MessageThread(String providerId, String providerName, String lastMessage,
                         String timestamp, boolean hasUnread, int messageCount) {
        this.providerId = providerId;
        this.providerName = providerName;
        this.lastMessage = lastMessage;
        this.timestamp = timestamp;
        this.hasUnread = hasUnread;
        this.messageCount = messageCount;
    }

    // Getters
    public String getProviderId() {
        return providerId;
    }

    public String getProviderName() {
        return providerName;
    }

    public String getLastMessage() {
        return lastMessage;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public boolean hasUnread() {
        return hasUnread;
    }

    public int getMessageCount() {
        return messageCount;
    }

    // Setters
    public void setLastMessage(String lastMessage) {
        this.lastMessage = lastMessage;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public void setHasUnread(boolean hasUnread) {
        this.hasUnread = hasUnread;
    }

    public void setMessageCount(int messageCount) {
        this.messageCount = messageCount;
    }
}
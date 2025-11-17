package com.example.fixify.models

data class ChatMessage(
    val id: String,
    val senderId: String,
    val message: String,
    val timestamp: String,
    val isSentByUser: Boolean
)
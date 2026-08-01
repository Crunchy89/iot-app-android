package com.example.inet.model

data class ChatMessage(
    val text: String,
    val timestamp: Long,
    val isSent: Boolean,
)

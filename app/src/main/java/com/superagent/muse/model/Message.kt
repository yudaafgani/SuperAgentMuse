package com.superagent.muse.model

data class Message(
    val id: String,
    val accountId: String,
    val text: String,
    val isFromUser: Boolean,
    val timestamp: Long = System.currentTimeMillis()
)

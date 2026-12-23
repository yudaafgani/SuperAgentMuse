package com.superagent.muse.model

data class Account(
    val id: String,
    val name: String,
    val email: String,
    val avatarUrl: String? = null,
    val isActive: Boolean = false,
    val addedAt: Long = System.currentTimeMillis()
)

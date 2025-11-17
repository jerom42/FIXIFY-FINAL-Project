package com.example.fixify.models

data class Review(
    val id: String,
    val clientName: String,
    val rating: Float,
    val comment: String,
    val date: String,
    val clientImage: String? = null
)
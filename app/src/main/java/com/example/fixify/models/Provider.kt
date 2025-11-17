package com.example.fixify.models

data class Provider(
    val id: String,
    val name: String,
    val rating: Float,
    val totalReviews: Int,
    val services: List<String>,
    val description: String,
    val hourlyRate: Int,
    val location: String,
    val skills: List<String>,
    val portfolio: List<String>, // Changed from PortfolioItem to String
    val availability: String,
    val profileImage: String? = null
)
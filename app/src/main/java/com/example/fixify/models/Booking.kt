package com.example.fixify.models

data class Booking(
    val id: String,
    val providerId: String,
    val providerName: String,
    val service: String,
    val date: String,
    val time: String,
    val status: BookingStatus,
    val notes: String? = null
)

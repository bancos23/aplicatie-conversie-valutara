package com.example.curs_valutar.data

data class ExchangeRateResponse(
    val base: String,
    val date: String,
    val time_last_updated: Long,
    val rates: Map<String, Double>
)
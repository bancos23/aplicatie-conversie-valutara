package com.example.curs_valutar.network

import retrofit2.http.GET
import retrofit2.http.Path
import com.example.curs_valutar.data.ExchangeRateResponse

interface ExchangeRateApi {
    @GET("v4/latest/{base}")
    suspend fun latest(@Path("base") base: String): ExchangeRateResponse
}
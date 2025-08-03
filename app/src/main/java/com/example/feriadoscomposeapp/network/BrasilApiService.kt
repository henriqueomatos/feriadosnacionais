package com.example.feriadoscomposeapp.network

import com.example.feriadoscomposeapp.model.Holiday
import retrofit2.http.GET
import retrofit2.http.Path

interface BrasilApiService {
    @GET("api/feriados/v1/{year}")
    suspend fun getHolidays(@Path("year") year: Int): List<Holiday>
}

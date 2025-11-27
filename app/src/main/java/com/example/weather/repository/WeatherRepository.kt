package com.example.weather.repository

import com.example.weather.data.WeatherResponse
import com.example.weather.network.OpenWeatherApi

class WeatherRepository(private val api: OpenWeatherApi) {
    suspend fun fetchCurrentWeather(city: String, apiKey: String): Result<WeatherResponse> {
        return try {
            val response = api.getCurrentWeather(city.trim(), apiKey)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

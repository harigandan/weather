package com.example.weather.data

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class WeatherResponse(
    val coord: Coord?,
    val weather: List<Weather> = emptyList(),
    val main: Main?,
    val wind: Wind?,
    val name: String?
)

@JsonClass(generateAdapter = true)
data class Coord(
    val lon: Double? = null,
    val lat: Double? = null
)

@JsonClass(generateAdapter = true)
data class Weather(
    val id: Int? = null,
    val main: String? = null,
    val description: String? = null,
    val icon: String? = null
)

@JsonClass(generateAdapter = true)
data class Main(
    val temp: Double? = null,
    val feels_like: Double? = null,
    val humidity: Int? = null
)

@JsonClass(generateAdapter = true)
data class Wind(
    val speed: Double? = null
)

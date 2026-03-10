package com.example.weather_android

data class WeatherModel(
    val main:Main

)
data class  Main(
    val temp: Double,
    val humidity: Int
)

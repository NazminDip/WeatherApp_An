package com.example.weather_android

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("weather")
    fun getWeather(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("appid") appKey: String,
        @Query("units") units: String
    ): Call<WeatherModel>

    @GET("weather")
    fun getWeatherByCity(
        @Query("q") cityName: String,
        @Query("appid") appKey: String,
        @Query("units") units: String
    ): Call<WeatherModel>
}
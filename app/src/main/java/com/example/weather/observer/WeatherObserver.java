package com.example.weather.observer;

import com.example.weather.model.WeatherData;

public interface WeatherObserver {
    void onWeatherUpdated(WeatherData data);
}

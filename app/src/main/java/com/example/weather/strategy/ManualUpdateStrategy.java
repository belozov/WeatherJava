package com.example.weather.strategy;

import com.example.weather.model.WeatherData;

public class ManualUpdateStrategy implements UpdateStrategy {
    private final WeatherData inputData;

    public ManualUpdateStrategy(WeatherData inputData) {
        this.inputData = inputData;
    }

    @Override
    public WeatherData getWeatherData() {
        return inputData;
    }
}

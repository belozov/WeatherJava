package com.example.weather.strategy;

import com.example.weather.model.WeatherData;
import com.example.weather.adapter.WeatherApiAdapter;

public class ApiUpdateStrategy implements UpdateStrategy {
    private final String jsonResponse;

    public ApiUpdateStrategy(String jsonResponse) {
        this.jsonResponse = jsonResponse;
    }

    @Override
    public WeatherData getWeatherData() {
        WeatherApiAdapter adapter = new WeatherApiAdapter(jsonResponse);
        return adapter.toWeatherData();
    }
}

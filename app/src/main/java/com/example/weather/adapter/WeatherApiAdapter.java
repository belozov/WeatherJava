package com.example.weather.adapter;

import com.example.weather.model.WeatherData;
import org.json.JSONObject;

public class WeatherApiAdapter {
    private final String json;

    public WeatherApiAdapter(String json) {
        this.json = json;
    }

    public WeatherData toWeatherData() {
        JSONObject obj = new JSONObject(json);
        double temp = obj.optDouble("temp", 0.0);
        double humidity = obj.optDouble("humidity", 0.0);
        String condition = obj.optString("condition", "Unknown");
        String city = obj.optString("city", "N/A");
        return new WeatherData(temp, humidity, condition, city);
    }
}

package com.example.weather.factory;

import com.example.weather.model.WeatherData;
import com.example.weather.strategy.ApiUpdateStrategy;
import com.example.weather.strategy.ManualUpdateStrategy;
import com.example.weather.strategy.RandomUpdateStrategy;
import com.example.weather.strategy.UpdateStrategy;

public class UpdateStrategyFactory {
    public static UpdateStrategy createStrategy(String type) {
        switch (type) {
            case "API":
                return new ApiUpdateStrategy("{\"temp\":22.5,\"humidity\":65.0,\"condition\":\"Partly Cloudy\",\"city\":\"Tokyo\"}");
            case "MANUAL":
                return new ManualUpdateStrategy(new WeatherData(21.0, 60.0, "Sunny", "Astana"));
            case "RANDOM":
            default:
                return new RandomUpdateStrategy();
        }
    }
}

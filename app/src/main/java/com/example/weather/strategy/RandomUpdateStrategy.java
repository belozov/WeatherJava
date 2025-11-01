package com.example.weather.strategy;

import com.example.weather.model.WeatherData;
import java.util.Random;

public class RandomUpdateStrategy implements UpdateStrategy {
    private final String[] cities = {"Astana", "Almaty", "London", "Tokyo", "New York"};
    private final String[] conditions = {"Sunny", "Cloudy", "Rainy", "Snowy"};
    private final Random random = new Random();

    @Override
    public WeatherData getWeatherData() {
        double temp = -10 + random.nextDouble() * 40;
        double humidity = 10 + random.nextDouble() * 90;
        String city = cities[random.nextInt(cities.length)];
        String condition = conditions[random.nextInt(conditions.length)];
        return new WeatherData(temp, humidity, condition, city);
    }
}

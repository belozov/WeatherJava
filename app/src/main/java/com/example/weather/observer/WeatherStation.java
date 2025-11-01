package com.example.weather.observer;

import com.example.weather.model.WeatherData;
import com.example.weather.strategy.UpdateStrategy;
import java.util.ArrayList;
import java.util.List;

public class WeatherStation {
    private final List<WeatherObserver> observers = new ArrayList<>();
    private UpdateStrategy strategy;

    public void setStrategy(UpdateStrategy strategy) {
        this.strategy = strategy;
    }

    public void registerObserver(WeatherObserver observer) {
        observers.add(observer);
    }

    public void removeObserver(WeatherObserver observer) {
        observers.remove(observer);
    }

    public void updateWeather() {
        if (strategy != null) {
            WeatherData data = strategy.getWeatherData();
            notifyObservers(data);
        }
    }

    private void notifyObservers(WeatherData data) {
        for (WeatherObserver o : observers) {
            o.onWeatherUpdated(data);
        }
    }
}

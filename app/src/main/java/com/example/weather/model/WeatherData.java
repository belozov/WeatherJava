package com.example.weather.model;

public class WeatherData {
    private double temperature;
    private double humidity;
    private String condition;
    private String city;

    public WeatherData(double temperature, double humidity, String condition, String city) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.condition = condition;
        this.city = city;
    }

    public double getTemperature() { return temperature; }
    public double getHumidity() { return humidity; }
    public String getCondition() { return condition; }
    public String getCity() { return city; }
}

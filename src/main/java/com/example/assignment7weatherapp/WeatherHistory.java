package com.example.assignment7weatherapp;

/**
 * A class to encapsulate weather data to display the history of weather results.
 */
public class WeatherHistory {

    private String temperature;
    private String humidity;
    private String windSpeed;

    public WeatherHistory(String temperature, String humidity, String windSpeed){
        this.temperature = temperature;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
    }

    /**
     * Returns a string formatted for weather data.
     * @return String
     */
    public String toString(){
        return String.format("Temperature: %.2f\nHumidity: %d%%\nWind Speed: %.2f m/s\nDescription: %s", temperature, humidity, windSpeed);
    }
}

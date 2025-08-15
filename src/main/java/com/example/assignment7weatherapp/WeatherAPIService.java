package com.example.assignment7weatherapp;
import java.net.URL;
import java.net.HttpURLConnection;
import java.io.InputStreamReader;
//External library to manipulate and read json data.
import org.json.JSONObject;

public class WeatherAPIService {
    //My API key.
    private static final String API_KEY = "Your API Key";
    //The URL to send the API request to.
    private static final String API_URL = "https://api.openweathermap.org/data/2.5/weather?q=";

    /**
     * A static method to retrieve weather information based on a specified location.
     * @param location The location to get weather info for.
     * @return Returns a new JSON object containing the weather info.
     * @throws Exception Throws an exception if the API call fails.
     */
    public static JSONObject getWeatherData(String location) throws Exception{
        location = location.replace(" ", "-");
        //Formats a string for the API call.
        //String stringURL = String.format(API_URL, location, API_KEY);
        String stringURL = API_URL + location + "&appid=" + API_KEY + "&units=imperial";
        System.out.println(stringURL);
        URL url = new URL(stringURL);
        //Establish a connection.
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");

        //InputStreamReader is used to read the incoming stream from the connection to the URL
        InputStreamReader inputReader = new InputStreamReader(connection.getInputStream());
        //Used to build a string from the returned data from the stream. The default return type from the API is JSON.
        StringBuilder jsonString = new StringBuilder();

        int character;
        //while the stream reader 'read' method does not return -1(no more lines to read), continue to loop.
        while((character = inputReader.read()) != -1){
            jsonString.append((char) character);
        }
        inputReader.close();
        return new JSONObject(jsonString.toString());
    }
}

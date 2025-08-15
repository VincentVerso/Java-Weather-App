package com.example.assignment7weatherapp;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import org.json.JSONObject;

import java.io.File;
import java.net.URL;
import java.util.Calendar;
import java.util.List;
import java.util.ResourceBundle;

public class WeatherController implements Initializable {

    //These images will be used depending on weather condition.
    private Image sunny;
    private Image rain;
    private Image cloudy;
    private List<String> historyList;

    //Buttons
    @FXML
    private CheckBox celciusCheckbox;
    @FXML
    private MenuItem closeBtn;
    @FXML
    private Button getWeatherBtn;

    //Labels
    @FXML
    private Label humLbl;
    @FXML
    private Label tempLbl;
    @FXML
    private Label windLbl;
    @FXML
    private Label weatherDesc;
    @FXML
    private Label locationLbl;


    @FXML
    private TextField locationField;
    @FXML
    private ImageView weatherIcon;
    @FXML
    private ListView<String> historyListView;

    //The current scene to change the background of.
    private Scene currentScene;

    private double tempF;
    private double tempC;
    private int humidity;
    private double windSpeed;

    //This string will hold a value from the JSON object. Clear, cloudy ect.
    //From this strings value the picture will be updated accordingly.
    private String currentWeatherStatus;
    private String unit = "F";
    private String currentLocation;

    public WeatherController(){
        //Create a new observable array list.
        //This is needed for the list view.
        historyList = FXCollections.observableArrayList();
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        sunny = new Image(String.valueOf(new File("C:\\Users\\Vinny\\Desktop\\CS Assignments\\Assignment 7 Weather App\\src\\main\\java\\com\\example\\assignment7weatherapp\\sun.png")));
        rain = new Image(String.valueOf(new File("C:\\Users\\Vinny\\Desktop\\CS Assignments\\Assignment 7 Weather App\\src\\main\\java\\com\\example\\assignment7weatherapp\\rain.png")));
        cloudy = new Image(String.valueOf(new File("C:\\Users\\Vinny\\Desktop\\CS Assignments\\Assignment 7 Weather App\\src\\main\\java\\com\\example\\assignment7weatherapp\\rain.png")));
        currentLocation = "Colorado";
        retrieveCurrentWeather(currentLocation);
        currentScene = getWeatherBtn.getScene();
        //Begin the timer to check the current time of day with a one-minute delay between checks.
        beginTimer(60000);
        //Add the history list to the list view.
        historyListView.getItems().addAll(historyList);
        weatherIcon.setImage(sunny);
    }

    /**
     * Changes the temperature label to display either fahrenheit or celcius.
     * @param event
     */
    @FXML
    private void changeUnits(ActionEvent event) {
        if(celciusCheckbox.isSelected()) {
            unit = "C";
            tempC = convertToCelcius(tempF);
            System.out.println(tempC);
            tempLbl.setText(String.format("Temperature: %.2f", tempC) + unit);
        }else{
            unit = "F";
            tempLbl.setText("Temperature: " + tempF + unit);
        }
    }

    /**
     * Closes the application
     * @param event
     */
    @FXML
    private void close(ActionEvent event) {
        System.exit(0);
    }

    /**
     * Calls the weather API to display the current weather of a desired location.
     * @param event
     */
    @FXML
    private void getWeather(ActionEvent event) {
        //Make sure the text field is not empty.
        if(locationField.getText() == null || locationField.getText() == ""){
            System.out.println("No location provided.");
            return;
        }
        currentLocation = locationField.getText();
        retrieveCurrentWeather(currentLocation);
    }

    /**
     * Makes a call to the API to get the current weather at the provided location.
     * @param location String
     */
    private void retrieveCurrentWeather(String location){
        try {
            JSONObject weather = WeatherAPIService.getWeatherData(location);
            //If the call was successful, update the labels.
            updateLabels(weather);
        } catch (Exception e) {
            System.out.println("Cannot get weather data. Location might be invalid.");
            throw new RuntimeException(e);
        }
    }

    /**
     * Updates the text on the labels after a call to the weather API.
     * @param weather JSONObject containing the weather data.
     */
    private void updateLabels(JSONObject weather){
        //Parse JSON data
        JSONObject mainInfo = weather.getJSONObject("main");
        tempF = mainInfo.getDouble("temp");
        humidity = mainInfo.getInt("humidity");
        JSONObject windInfo = weather.getJSONObject("wind");
        windSpeed = windInfo.getDouble("speed");
        String weatherDescription = weather.getJSONArray("weather").getJSONObject(0).getString("description");

        historyListView.getItems().add("Location: "  + currentLocation + " " + String.format("Temperature: %.2f Humidity: %d%% Wind Speed: %.2f m/s Description: %s", tempF, humidity, windSpeed, weatherDescription));

        //Update labels
        locationLbl.setText(locationField.getText());
        tempLbl.setText("Temperature: " + tempF + unit);
        humLbl.setText("Humidity: " + humidity + "%");
        windLbl.setText("Wind Speed: " + windSpeed + "m/s");
        weatherDesc.setText(weatherDescription);

        currentWeatherStatus = weather.getJSONArray("weather").getJSONObject(0).getString("main");

        updateIcon();
    }

    /**
     * Updates the icon image depending on the weather.
     */
    private void updateIcon(){
        if(currentWeatherStatus.equals("Clear")){
            weatherIcon.setImage(sunny);
        }
        if(currentWeatherStatus.equals("Clouds")){
            weatherIcon.setImage(cloudy);
        }
        if(currentWeatherStatus.equals("Rain")){
            weatherIcon.setImage(rain);
        }
    }

    /**
     * Creates a new thread that checks the current time of day.
     * This is used to update the background color based on the time of day.
     * @param millisecondsBetweenUpdate Amount of time in milliseconds between each time check.
     */
    private void beginTimer(int millisecondsBetweenUpdate){
        Thread timerThread = new Thread(() -> {
           while(true){
                try{
                    Thread.sleep(millisecondsBetweenUpdate);
                    //If the current time is later than 6pm.
                    if(Calendar.getInstance().get(Calendar.HOUR_OF_DAY) > 18){
                        //Change background to gray.
                        currentScene.setFill(Color.GRAY);
                    }
                    if(Calendar.getInstance().get(Calendar.HOUR_OF_DAY) < 18){
                        currentScene.setFill(Color.WHITE);
                    }
                }catch (InterruptedException e){
                    throw new RuntimeException();
                }
           }
        });
    }

    /**
     * Converts a temperature in fahrenheit to celcius.
     * @param fahrenheit Temperature in fahrenheit.
     * @return Integer
     */
    private double convertToCelcius(double fahrenheit){
        return (5.0/9.0)*(fahrenheit-32.0);
    }
}
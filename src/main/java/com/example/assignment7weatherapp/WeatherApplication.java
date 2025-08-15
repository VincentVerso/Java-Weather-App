package com.example.assignment7weatherapp;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class WeatherApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        //Instantiate a new WeatherController
        WeatherController mainController = new WeatherController();
        //FXMLLoader fxmlLoader = new FXMLLoader(StudentManagement.class.getResource("student-management-view.fxml"));
        FXMLLoader fxmlLoader = new FXMLLoader();
        //Use the FXMLLoader to load the fxml file.
        //The FXML file stores the GUI layout, built using scene builder.
        fxmlLoader.setLocation(getClass().getResource("weather-view.fxml"));
        //Attach the controller object to manipulate GUI components.
        fxmlLoader.setController(mainController);

        //Load the scene
        Parent parent = (Parent) fxmlLoader.load();
        Scene scene = new Scene(parent, 600, 500);

        stage.setTitle("Weather App");
        stage.setScene(scene);
        stage.show(); //Display output
    }

    public static void main(String[] args) {
        launch();
    }
}
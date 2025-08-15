module com.example.assignment7weatherapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires json.simple;
    requires org.json;


    opens com.example.assignment7weatherapp to javafx.fxml;
    exports com.example.assignment7weatherapp;
}
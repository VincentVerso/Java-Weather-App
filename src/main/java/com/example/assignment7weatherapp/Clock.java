package com.example.assignment7weatherapp;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

//This class is used to check the current local time.
//This time will be used to dynamically change the background of based on the time of day.
public class Clock {
    private SimpleDateFormat dateFormat;
    private Date currentTime;
    private Calendar cal;
    private int hour;

    /**
     * Instantiates a SimpleDateFormat object to format the date and time.
     */
    public Clock(){
        cal = Calendar.getInstance();
        dateFormat = new SimpleDateFormat("HH:mm:ss dd-MM-yyyy"); //Format for the date and time
        updateTime();
    }

    /**
     * Prints the date and time to the console using the SimpleDateFormat object to format the string.
     */
    public void printTimeToConsole(){
        //Format and print to console.
        System.out.println(dateFormat.format(currentTime));
    }

    /**
     * Each time this method is called the current date and time will be updated.
     */
    public void updateTime(){
        hour = cal.get(Calendar.HOUR_OF_DAY);
        System.out.println(hour);
        currentTime = new Date();
    }
}

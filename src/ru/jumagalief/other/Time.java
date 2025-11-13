package ru.jumagalief.other;

public class Time {
    int hours;
    int minutes;
    int seconds;

    public Time(int seconds){

        this.seconds = seconds;
    }
     public String toString(){
         seconds %= 24*3600;

         hours = seconds / 3600;
         minutes = (seconds % 3600) / 60;
         seconds = seconds % 60;

         return ("(" + hours + ":" + minutes + ":" + seconds + ")");
     }

}

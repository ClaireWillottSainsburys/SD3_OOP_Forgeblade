package com.code;

//Helper or Utility class to represent a timespan of a production job instance in minutes
public class Timespan {
    private int minutes;

    public Timespan(int minutes) {
        this.minutes = minutes;
    }

    public void addMinutes(int delta) {
        this.minutes += delta;
    }

    @Override
    public String toString() {
        return minutes + " minutes";
    }
}

package com.clickhouse.model;

public class Earthquake {

    private String id;
    private String place;
    private double magnitude;
    private String eventTime;
    private double latitude;
    private double longitude;

    public Earthquake(String id, String place, double magnitude,
                      String eventTime, double latitude, double longitude) {

        this.id = id;
        this.place = place;
        this.magnitude = magnitude;
        this.eventTime = eventTime;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public String getId() {
        return id;
    }

    public String getPlace() {
        return place;
    }

    public double getMagnitude() {
        return magnitude;
    }

    public String getEventTime() {
        return eventTime;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }
}
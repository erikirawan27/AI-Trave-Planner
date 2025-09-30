package com.travel_ai.dto;


import java.util.List;

public class PlanRequest {
    private String destination;
    private String travelDate;
    private int days;
    private List<String> preferences;

    public PlanRequest(String destination, String travelDate, int days, List<String> preferences) {
        this.destination = destination;
        this.travelDate = travelDate;
        this.days = days;
        this.preferences = preferences;
    }

    public PlanRequest() {
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(String travelDate) {
        this.travelDate = travelDate;
    }

    public int getDays() {
        return days;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public List<String> getPreferences() {
        return preferences;
    }

    public void setPreferences(List<String> preferences) {
        this.preferences = preferences;
    }
}

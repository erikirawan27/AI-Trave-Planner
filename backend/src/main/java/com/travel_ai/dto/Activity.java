package com.travel_ai.dto;

import java.util.List;


public class Activity {
    private String time;
    private String description;
    private String transportation;
    private String budget;
    private List<String> bookingLinks;

    private String rawText;

    public Activity(String time, String description, String transportation, String budget, List<String> bookingLinks, String rawText) {
        this.time = time;
        this.description = description;
        this.transportation = transportation;
        this.budget = budget;
        this.bookingLinks = bookingLinks;
        this.rawText = rawText;
    }

    public Activity() {
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTransportation() {
        return transportation;
    }

    public void setTransportation(String transportation) {
        this.transportation = transportation;
    }

    public String getBudget() {
        return budget;
    }

    public void setBudget(String budget) {
        this.budget = budget;
    }

    public List<String> getBookingLinks() {
        return bookingLinks;
    }

    public void setBookingLinks(List<String> bookingLinks) {
        this.bookingLinks = bookingLinks;
    }

    public String getRawText() {
        return rawText;
    }

    public void setRawText(String rawText) {
        this.rawText = rawText;
    }
}




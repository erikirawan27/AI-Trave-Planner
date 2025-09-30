package com.travel_ai.dto;

import java.util.List;

public class ItineraryDay {
    private int day;
    private String title;
    private List<Activity> activities;

    public ItineraryDay(int day, String title, List<Activity> activities) {
        this.day = day;
        this.title = title;
        this.activities = activities;
    }

    public ItineraryDay() {
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        this.day = day;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<Activity> getActivities() {
        return activities;
    }

    public void setActivities(List<Activity> activities) {
        this.activities = activities;
    }
}
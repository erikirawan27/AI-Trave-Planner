package com.travel_ai.dto;

import java.util.List;

public class TripResponse {
    private String travelDate;
    private List<ItineraryDay> itinerary;

    public TripResponse(String travelDate, List<ItineraryDay> itinerary) {
        this.travelDate = travelDate;
        this.itinerary = itinerary;
    }

    public TripResponse() {
    }

    public String getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(String travelDate) {
        this.travelDate = travelDate;
    }

    public List<ItineraryDay> getItinerary() {
        return itinerary;
    }

    public void setItinerary(List<ItineraryDay> itinerary) {
        this.itinerary = itinerary;
    }
}


package com.travel_ai.controller;

import com.travel_ai.dto.TripResponse;
import com.travel_ai.service.OllamaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class PlanController {

    private final OllamaService ollamaService;

    public PlanController(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }

    @PostMapping("/mockplan")
    public Map<String, Object> mockGetPlan(@RequestBody Map<String,String> request) {
        String destination = request.getOrDefault("destination", "japan");
        int days = Integer.parseInt(request.getOrDefault("days", "3"));

        List<Map<String, String>> itinerary = new ArrayList<>();
        for(int i = 1; i <= days; i++) {
            itinerary.add(Map.of(
                   "day", String.valueOf(i),
                   "activity", "Explore " + destination + " - Day" + i));
        }
        return  Map.of(
                "destination", destination,
                "days", days,
                "itinerary", itinerary
        );
    }

    @GetMapping(path = "/itinerary", produces = MediaType.APPLICATION_JSON_VALUE)
    public TripResponse getItineraryNew(
            @RequestParam String city,
            @RequestParam String date,
            @RequestParam int days,
            @RequestParam String preferences
    ) {
        TripResponse response = ollamaService.generateItinerary(city, date, preferences, days);

        if (response == null) {
            throw new ResponseStatusException(HttpStatus.NO_CONTENT);
        }
        return response;
    }

}

package com.travel_ai.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.travel_ai.dto.TripResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class OllamaService {

    private final ChatClient chatClient;
    private final ObjectMapper objectMapper;

    public OllamaService(ChatClient chatClient, ObjectMapper objectMapper) {
        this.chatClient = chatClient;
        this.objectMapper = objectMapper;
    }

    public TripResponse generateItinerary(String city, String date, String preferences, int days) {
        String prompt = buildPrompt(city, date, preferences, days);

        String rawResponse = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        try {
            String jsonOnly = extractJson(rawResponse);
            System.out.println(jsonOnly);

            return objectMapper.readValue(jsonOnly, TripResponse.class);

        } catch (Exception e) {
            System.out.println("error : " + e.getMessage());
            return new TripResponse();
        }
    }

    private String buildPrompt(String city, String date, String preferences, int days) {
        return String.format("""
    You are a professional travel planner AI.

    Format the response strictly in JSON with the following schema:
    {
      "travelDate": "YYYY-MM-DD",
      "itinerary": [
        {
          "day": 1,
          "title": "Day title",
          "activities": [
            {
              "time": "Morning",
              "description": "Detailed description (no plain strings, always inside this field)",
              "transportation": "How to get there",
              "budget": "Estimated cost",
              "alternatives": ["Option 1", "Option 2"],
              "localTips": "Helpful advice",
              "bookingLinks": ["https://example.com", "https://example2.com"]
            },
            {
              "time": "Afternoon",
              "description": "Activity description",
              "transportation": "How to get there",
              "budget": "Estimated cost",
              "alternatives": ["Option 1", "Option 2"],
              "localTips": "Helpful advice",
              "bookingLinks": ["https://example.com"]
            },
            {
              "time": "Evening",
              "description": "Activity description",
              "transportation": "How to get there",
              "budget": "Estimated cost",
              "alternatives": ["Option 1", "Option 2"],
              "localTips": "Helpful advice",
              "bookingLinks": ["https://example.com"]
            }
          ]
        }
      ]
    }

    ⚠️ Rules:
    - DO NOT put activity details as raw strings. Every activity MUST be an object with the above fields.
    - If a field is unknown, return it as an empty string or [].
    - Do not add extra root-level fields not in the schema.
    - No explanations, no prose, JSON only.

    Travel Request:
    City: %s
    Date: %s
    Preferences: %s
    Days: %d
    """, city, date, preferences, days);
    }


    private String extractJson(String raw) {
        int start = raw.indexOf("{");
        int end = raw.lastIndexOf("}");
        if (start != -1 && end != -1) {
            return raw.substring(start, end + 1);
        }
        return raw; // fallback
    }


    public String testLLama() {
        return chatClient.prompt()
                .user("Give me a 1-sentence fun fact about Bali")
                .call()
                .content();
    }
}

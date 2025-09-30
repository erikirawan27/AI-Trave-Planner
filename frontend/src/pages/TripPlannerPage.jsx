import React, { useState } from "react";

export default function TripPlanner() {
  const [city, setCity] = useState("");
  const [date, setDate] = useState("");
  const [preferences, setPreferences] = useState("");
  const [result, setResult] = useState(null);
  const [loading, setLoading] = useState(false);

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    setResult(null);

    try {
      const response = await fetch(
  `http://localhost:8080/api/itinerary?city=${encodeURIComponent(city)}&date=${date}&preferences=${encodeURIComponent(preferences)}`,
  {
    headers: {
      Accept: "application/json"
    }
  }
);

      if (!response.ok) {
        throw new Error("Failed to fetch itinerary");
      }

      const data = await response.json();
      setResult(data);
    } catch (err) {
      console.error(err);
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="max-w-3xl mx-auto p-6">
      {/* Form */}
      <form onSubmit={handleSubmit} className="space-y-4">
        <input
          type="text"
          placeholder="Enter city (e.g. Tokyo)"
          value={city}
          onChange={(e) => setCity(e.target.value)}
          className="w-full p-2 border rounded"
          required
        />
        <input
          type="date"
          value={date}
          onChange={(e) => setDate(e.target.value)}
          className="w-full p-2 border rounded"
          required
        />
        <input
          type="text"
          placeholder="Preferences (e.g. Outdoor, Food, Nature)"
          value={preferences}
          onChange={(e) => setPreferences(e.target.value)}
          className="w-full p-2 border rounded"
        />
        <button
          type="submit"
          disabled={loading}
          className="px-4 py-2 bg-blue-600 text-white rounded hover:bg-blue-700"
        >
          {loading ? "Planning..." : "Generate Trip Plan"}
        </button>
      </form>

      {/* Results */}
      {result && (
        <div className="mt-8">
          <h2 className="text-xl font-bold mb-4">
            Trip Plan for {city} ({result.travelDate})
          </h2>

          <div className="space-y-6">
            {result.itinerary.map((day) => (
              <div key={day.day} className="p-4 border rounded-lg shadow bg-white">
                <h3 className="text-lg font-semibold mb-2">
                  Day {day.day}: {day.title}
                </h3>

                <ul className="space-y-2">
                  {day.activities.map((act, idx) => (
                    <li key={idx} className="p-3 border rounded bg-gray-50">
                      <p className="font-medium">{act.time}</p>
                      <p>{act.description}</p>
                      {act.transportation && (
                        <p className="text-sm text-gray-600">
                          🚍 Transport: {act.transportation}
                        </p>
                      )}
                      {act.budget && (
                        <p className="text-sm text-gray-600">
                          💰 Budget: {act.budget}
                        </p>
                      )}
                      {act.localTips && (
                        <p className="text-sm text-green-700">
                          💡 Tip: {act.localTips}
                        </p>
                      )}
                      {act.bookingLinks?.length > 0 && (
                        <div className="mt-1">
                          🔗{" "}
                          {act.bookingLinks.map((link, i) => (
                            <a
                              key={i}
                              href={link}
                              target="_blank"
                              rel="noopener noreferrer"
                              className="text-blue-600 hover:underline mr-2"
                            >
                              {link}
                            </a>
                          ))}
                        </div>
                      )}
                    </li>
                  ))}
                </ul>
              </div>
            ))}
          </div>
        </div>
      )}
    </div>
  );
}

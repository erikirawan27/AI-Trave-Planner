import { useState } from "react";

function DayCard({ day, title, activities }) {
  const [open, setOpen] = useState(false);

  return (
    <div className="border rounded-lg mb-4 overflow-hidden shadow-sm">
      {/* Day Header */}
      <button
        onClick={() => setOpen(!open)}
        className="w-full flex justify-between items-center px-4 py-3 bg-blue-50 hover:bg-blue-100 text-left font-semibold text-gray-800"
      >
        <span>
          Day {day}: {title}
        </span>
        <span className="text-lg">{open ? "−" : "+"}</span>
      </button>

      {/* Collapsible Activities */}
      {open && (
        <ul className="p-4 space-y-3 text-gray-700 bg-white">
          {activities.map((act, idx) => (
            <li key={idx} className="p-3 border rounded bg-gray-50">
              {/* description or raw text */}
              <p className="font-medium">
                {act.time ? `${act.time}: ` : ""}
                {act.description || act.rawText || act}
              </p>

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
      )}
    </div>
  );
}

export default function Planner() {
  const [destination, setDestination] = useState("");
  const [days, setDays] = useState(3);
  const [date, setDate] = useState("");
  const [plan, setPlan] = useState(null);
  const [preferences, setPreferences] = useState("");

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      const response = await fetch(
        `http://localhost:8080/api/itinerary?city=${encodeURIComponent(
          destination
        )}&date=${date}&days=${days}&preferences=${encodeURIComponent(
          preferences
        )}`,
        {
          headers: { Accept: "application/json" },
        }
      );

      if (!response.ok) {
        throw new Error("Failed to fetch itinerary");
      }

      const data = await response.json();
      setPlan(data);
    } catch (err) {
      console.error(err);
      alert("Error fetching itinerary. Check backend logs.");
    }
  };

  return (
    <div className="max-w-3xl mx-auto p-6">
      {/* Form Card */}
      <form
        onSubmit={handleSubmit}
        className="bg-white shadow-lg rounded-2xl p-6 mb-8"
      >
        <h2 className="text-2xl font-bold mb-4 text-blue-600">
          Plan Your Trip
        </h2>
        <div className="mb-4">
          <label className="block text-gray-700 font-medium mb-1">
            Destination
          </label>
          <input
            type="text"
            value={destination}
            onChange={(e) => setDestination(e.target.value)}
            className="w-full border rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-blue-400"
            placeholder="e.g., Tokyo, Japan"
          />
        </div>
        <div className="mb-4">
          <label className="block text-gray-700 font-medium mb-1">
            Number of Days
          </label>
          <input
            type="number"
            min="1"
            max="30"
            value={days}
            onChange={(e) => setDays(e.target.value)}
            className="w-full border rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-blue-400"
          />
        </div>
        <div className="mb-4">
          <label className="block text-gray-700 font-medium mb-1">Date</label>
          <input
            type="date"
            value={date}
            onChange={(e) => setDate(e.target.value)}
            className="w-full border rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-blue-400"
            required
          />
        </div>
        <div className="mb-4">
          <label className="block text-gray-700 font-medium mb-1">
            Preferences
          </label>
          <input
            type="text"
            value={preferences}
            onChange={(e) => setPreferences(e.target.value)}
            className="w-full border rounded-lg px-3 py-2 focus:outline-none focus:ring-2 focus:ring-blue-400"
            placeholder="e.g., Food, Culture, Outdoor"
          />
        </div>
        <button
          type="submit"
          className="bg-blue-600 text-white font-semibold px-4 py-2 rounded-lg hover:bg-blue-700 transition-colors"
        >
          Generate Itinerary
        </button>
      </form>

      {/* Itinerary Accordion */}
      {plan && (
        <div className="bg-white shadow-lg rounded-2xl p-6">
          <h3 className="text-xl font-bold mb-4 text-gray-800">
            {plan.itinerary.length}-Day Itinerary for {destination} (
            {plan.travelDate})
          </h3>
          {plan.itinerary.map((day) => (
            <DayCard
              key={day.day}
              day={day.day}
              title={day.title}
              activities={day.activities}
            />
          ))}
        </div>
      )}
    </div>
  );
}

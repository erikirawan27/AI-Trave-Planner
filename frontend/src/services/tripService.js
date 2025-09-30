// Mock API Service for trip planning
const TripService = {
  async planTrip(city) {
    if (!city) return "Please enter a city first!";
    return `Here’s a 3-day itinerary for ${city}: 
    Day 1: Explore city center
    Day 2: Visit landmarks & museums
    Day 3: Relax and enjoy local food.`;
  },
};

export default TripService;

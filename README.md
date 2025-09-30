# 🌍 AI Travel Planner

An AI-powered trip planning web application that generates personalized itineraries based on your **destination**, **number of days**, **travel date**, and **preferences**.  
Built with **React (frontend)** + **Spring Boot (backend)** + **Spring AI (Ollama)**.

---

## ✨ Features

- 📝 Enter city/country, number of days, travel date, and preferences (e.g., Food, Festival).
- 🤖 AI-generated itineraries using [Ollama](https://ollama.ai) with structured JSON output.
- 📅 Each day includes Morning, Afternoon, Evening activities with transport, budget, tips, and booking links.
- 📱 Modern UI with collapsible day cards.
- ⚡ Full-stack: React frontend + Spring Boot backend + AI integration.

---

## 🚀 Getting Started (Step by Step)

### 1. Prerequisites
Make sure you have installed:
- **Java 21**  
- **Maven**  
- **Node.js 18+**  
- **[Ollama](https://ollama.ai)** (must be running locally, with a model like `llama3` or `mistral` pulled)

Check versions:
```bash
java -version
mvn -v
node -v
ollama --version
```

### 2. Clone the Repository
```
git clone https://github.com/erikirawan27/AI-Trave-Planner.git
cd travel-ai-planner
```

### 3. Run the Backend (Spring Boot)
```
cd backend
./mvnw spring-boot:run
```
The backend runs at:
👉 http://localhost:8080

4. Run the Frontend (React)
Open a new terminal:
```
cd frontend
npm install
npm run dev
```
The frontend runs at:
👉 http://localhost:5173
### 5. Generate a Trip Plan

1. Open the app in your browser: http://localhost:5173
2. Click on the Planner tab in the navigation bar.
3. Fill out the form:
   - Destination (e.g., Tokyo, Japan)
   - Number of Days (e.g., 3)
   - Date (pick a start date)
   - Preferences (e.g., Food, Festival)
4. Click Generate Itinerary.
5. Wait a few seconds while the backend asks Ollama to create a trip plan.
6. The generated itinerary will appear below, day by day.

---

## ✨ Screenshots
Trip form :
<img width="1895" height="745" alt="trip" src="https://github.com/user-attachments/assets/a62c7936-321d-46dc-8046-4f2593593972" />
Itenary Result :
<img width="930" height="566" alt="trip-2" src="https://github.com/user-attachments/assets/2cc7dd30-f9c3-4d2a-857b-b4ea2c46fb2e" />
<img width="897" height="863" alt="trip-3" src="https://github.com/user-attachments/assets/21358604-1fc1-49b1-8a9f-39dc25d27299" />

---
## 🚧 Future Enhancements

- Export itinerary as **PDF**  
- User accounts to **save & share** itineraries  
- **Trip Comparison** (e.g., Tokyo vs Seoul, same duration)  
- Interactive **Map View** of activities

---


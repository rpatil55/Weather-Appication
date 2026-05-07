# Project Technical Explanation

This document provides a detailed breakdown of the internal architecture and logic of the Weather Forecast Application.

## 1. Architecture Overview
The application follows a standard **Spring Boot** architecture, utilizing the **Model-View-Controller (MVC)** pattern.

- **Controller**: Handles incoming HTTP requests, interacts with services, and returns the appropriate view (Thymeleaf template).
- **Service**: Contains the core business logic, such as fetching data from the OpenWeatherMap API and processing it.
- **Model**: Represents the data structures (DTOs) used to transfer weather information.
- **View**: Thymeleaf templates combined with modern CSS and JavaScript for a premium user experience.

## 2. Component Breakdown

### Backend (`src/main/java`)
- **WeatherController.java**: The main entry point for the web interface. It handles the `/` route and processes city search requests.
- **WeatherService.java**: Orchestrates the API calls to OpenWeatherMap. It handles error cases (e.g., city not found) and data transformation.
- **WeatherResponse.java (DTO)**: Maps the JSON response from OpenWeatherMap into Java objects using Jackson.

### Frontend (`src/main/resources`)
- **Templates**: `index.html` uses Thymeleaf to dynamically render weather data passed from the controller.
- **Styles**: `style.css` implements a modern **Glassmorphism** design. It uses CSS variables for easy theme management and includes smooth transitions for hover effects.
- **Scripts**: `script.js` handles client-side interactions, such as input validation and dynamic UI updates (like changing background gradients based on weather conditions).

### Database (MySQL)
- **Schema**: `weather_forecast_db` (Created automatically).
- **Credentials**: Root access (`root` / `Pass@123`).
- **ORM**: Spring Data JPA / Hibernate is used to manage data persistence and schema updates (`ddl-auto=update`).

## 3. Key Logic: API Integration
The application uses Spring's `RestTemplate` to perform synchronous HTTP GET requests to the OpenWeatherMap API.

**Endpoint Used:**
- Current Weather: `https://api.openweathermap.org/data/2.5/weather?q={city}&appid={key}&units=metric`
- 5-Day Forecast: `https://api.openweathermap.org/data/2.5/forecast?q={city}&appid={key}&units=metric`

## 4. UI/UX Design Rationale
- **Glassmorphism**: Chosen to give a "premium" and "modern" feel, using `backdrop-filter: blur()`.
- **Dynamic Icons**: The app maps weather condition codes (e.g., '01d' for clear sky) to high-quality SVG icons.
- **Responsiveness**: Uses CSS Flexbox and Grid to ensure the layout adapts to any screen size.

## 5. Setup Rationale
- **Spring Boot 3.2.5**: Selected for its robust feature set and compatibility with Java 17+.
- **Maven**: Used for dependency management and standardized build lifecycle.
- **Thymeleaf**: Chosen for server-side rendering, which is efficient for SEO and quick initial page loads.

---
*Developed by Paramjeetsingh11*

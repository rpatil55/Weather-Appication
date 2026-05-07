# Premium Weather Forecast Application

A modern, responsive, and aesthetically pleasing Weather Forecast Application built with Spring Boot 3.2.5, Java 17, and Thymeleaf. This application provides real-time weather updates and forecasts with a premium user interface.

## 🚀 Features
- **Real-time Weather**: Get current weather data for any city.
- **5-Day Forecast**: View upcoming weather trends.
- **Premium Design**: Dark mode support, glassmorphism UI, and smooth animations.
- **Responsive Layout**: Works seamlessly on mobile, tablet, and desktop.
- **Dynamic Icons**: Weather-specific icons based on current conditions.

## 🛠️ Tech Stack
- **Backend**: Spring Boot 3.2.5 (Java 17)
- **Frontend**: Thymeleaf, Vanilla CSS (Glassmorphism), JavaScript
- **API**: [OpenWeatherMap API](https://openweathermap.org/api)
- **Database**: MySQL (Default port 3306)
- **Build Tool**: Maven

## 📋 Prerequisites
Ensure you have the following installed on your system:
- **Java JDK 17 or higher**
- **Apache Maven 3.6.x or higher**
- **MySQL Server** (Running on port 3306)
- **An API Key** from [OpenWeatherMap](https://openweathermap.org/api)

## ⚙️ Setup & Installation

### 1. Database Setup
Ensure your MySQL server is running. The application will automatically create the database `weather_forecast_db` if it doesn't exist, using these credentials:
- **User**: `root`
- **Password**: `Pass@123`
- **Port**: `3306`

### 2. Configure API Key
Open `src/main/resources/application.properties` and add your OpenWeatherMap API key:
```properties
weather.api.key=YOUR_API_KEY_HERE
```

### 3. Build the Project
Run the following command to download dependencies and build the application:
```bash
mvn clean install
```

### 4. Run the Application
You can start the application using Maven:
```bash
mvn spring-boot:run
```
Alternatively, run the generated JAR file:
```bash
java -jar target/weather-forecast-0.0.1-SNAPSHOT.jar
```

### 5. Access the App
Open your browser and navigate to:
`http://localhost:8081`

## 📂 Project Structure & Folders

| Component | Location | Description |
| :--- | :--- | :--- |
| **Backend** | `src/main/java/` | Java source code (Controllers, Services, Models) |
| **Frontend (Templates)** | `src/main/resources/templates/` | HTML files using Thymeleaf |
| **Frontend (Assets)** | `src/main/resources/static/` | CSS, JavaScript, and Images |
| **Configuration** | `src/main/resources/application.properties` | DB and API settings |
| **Dependencies** | `pom.xml` | Maven project configuration |

## 🧪 Running Tests
To run the unit tests:
```bash
mvn test
```

## 📄 License
This project is licensed under the MIT License - see the LICENSE file for details.

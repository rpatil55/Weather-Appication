package com.weather.forecast;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {
    private static final Logger logger = LoggerFactory.getLogger(WeatherService.class);

    @Value("${weather.api.key:}")
    private String apiKey;

    private final String CURRENT_WEATHER_URL = "https://api.openweathermap.org/data/2.5/weather?q=%s&units=metric&appid=%s";
    private final String FORECAST_URL = "https://api.openweathermap.org/data/2.5/forecast?q=%s&units=metric&appid=%s";

    private final RestTemplate restTemplate = new RestTemplate();

    public WeatherData getCurrentWeather(String city) {
        logger.debug("Fetching current weather for city: {}, API Key loaded: {}", city, (apiKey != null && !apiKey.isEmpty()));
        if (apiKey == null || apiKey.isEmpty()) {
            logger.warn("API Key is missing, returning mock data");
            return getMockWeatherData(city);
        }
        try {
            String url = String.format(CURRENT_WEATHER_URL, city, apiKey);
            logger.debug("Request URL: {}", url);
            return restTemplate.getForObject(url, WeatherData.class);
        } catch (Exception e) {
            logger.error("Error fetching current weather: {}", e.getMessage(), e);
            return getMockWeatherData(city);
        }
    }

    public ForecastData getForecast(String city) {
        if (apiKey == null || apiKey.isEmpty()) {
            return getMockForecastData();
        }
        try {
            String url = String.format(FORECAST_URL, city, apiKey);
            return restTemplate.getForObject(url, ForecastData.class);
        } catch (Exception e) {
            logger.error("Error fetching forecast: {}", e.getMessage());
            return getMockForecastData();
        }
    }

    private WeatherData getMockWeatherData(String city) {
        WeatherData data = new WeatherData();
        data.setName(city + " (Mock)");
        WeatherData.Main main = new WeatherData.Main();
        main.setTemp(22.5);
        main.setHumidity(65);
        data.setMain(main);
        
        WeatherData.Weather weather = new WeatherData.Weather();
        weather.setMain("Clouds");
        weather.setDescription("partly cloudy");
        weather.setIcon("03d");
        data.setWeather(List.of(weather));
        return data;
    }

    private ForecastData getMockForecastData() {
        ForecastData data = new ForecastData();
        List<ForecastData.ForecastItem> items = new ArrayList<>();
        
        String[] dates = {"2026-04-27 12:00:00", "2026-04-28 12:00:00", "2026-04-29 12:00:00", "2026-04-30 12:00:00", "2026-05-01 12:00:00"};
        double[] temps = {24.0, 21.5, 19.0, 23.5, 25.0};
        
        for (int i = 0; i < 5; i++) {
            ForecastData.ForecastItem item = new ForecastData.ForecastItem();
            item.setDt_txt(dates[i]);
            WeatherData.Main main = new WeatherData.Main();
            main.setTemp(temps[i]);
            item.setMain(main);
            
            WeatherData.Weather weather = new WeatherData.Weather();
            weather.setMain("Clear");
            weather.setDescription("clear sky");
            weather.setIcon("01d");
            item.setWeather(List.of(weather));
            items.add(item);
        }
        
        data.setList(items);
        return data;
    }
}

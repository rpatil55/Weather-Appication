package com.weather.forecast;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    @GetMapping("/")
    public String index(@RequestParam(name = "city", required = false, defaultValue = "London") String city, Model model) {
        WeatherData weather = weatherService.getCurrentWeather(city);
        ForecastData forecast = weatherService.getForecast(city);
        
        model.addAttribute("weather", weather);
        model.addAttribute("forecast", forecast);
        model.addAttribute("city", city);
        
        return "index";
    }
}

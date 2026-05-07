package com.weather.forecast;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class ForecastData {
    private List<ForecastItem> list;

    public List<ForecastItem> getList() { return list; }
    public void setList(List<ForecastItem> list) { this.list = list; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ForecastItem {
        private String dt_txt;
        private WeatherData.Main main;
        private List<WeatherData.Weather> weather;

        public String getDt_txt() { return dt_txt; }
        public void setDt_txt(String dt_txt) { this.dt_txt = dt_txt; }
        public WeatherData.Main getMain() { return main; }
        public void setMain(WeatherData.Main main) { this.main = main; }
        public List<WeatherData.Weather> getWeather() { return weather; }
        public void setWeather(List<WeatherData.Weather> weather) { this.weather = weather; }
    }
}
